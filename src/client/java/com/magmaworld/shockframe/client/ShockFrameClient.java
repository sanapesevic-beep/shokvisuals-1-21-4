package com.magmaworld.shockframe.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;

public class ShockFrameClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        HudRenderCallback.EVENT.register(this::onHudRender);
    }

    private void onHudRender(DrawContext context, RenderTickCounter tickCounter) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.options.hudHidden) return;

        renderWatermark(context, client);
        renderKeystrokes(context, client);
    }

    private void renderWatermark(DrawContext context, MinecraftClient client) {
        int x = 10, y = 10;
        String text = "SHOCKFRAME // 1.21.4";
        int width = client.textRenderer.getWidth(text) + 16;

        context.fill(x, y, x + width, y + 20, 0xAA12121E);
        context.fill(x, y, x + width, y + 2, 0xFF00E5FF);
        context.drawText(client.textRenderer, text, x + 8, y + 6, 0xFFFFFFFF, true);
    }

    private void renderKeystrokes(DrawContext context, MinecraftClient client) {
        int screenW = client.getWindow().getScaledWidth();
        int screenH = client.getWindow().getScaledHeight();
        int size = 20;
        int gap = 2;

        int baseX = screenW - (size * 3 + gap * 2) - 10;
        int baseY = screenH - (size * 2 + gap) - 10;

        drawKey(context, client, "W", baseX + size + gap, baseY, size, client.options.forwardKey.isPressed());
        drawKey(context, client, "A", baseX, baseY + size + gap, size, client.options.leftKey.isPressed());
        drawKey(context, client, "S", baseX + size + gap, baseY + size + gap, size, client.options.backKey.isPressed());
        drawKey(context, client, "D", baseX + (size + gap) * 2, baseY + size + gap, size, client.options.rightKey.isPressed());
    }

    private void drawKey(DrawContext context, MinecraftClient client, String label, int x, int y, int size, boolean pressed) {
        int bgColor = pressed ? 0xAA00E5FF : 0xAA12121E;
        int textColor = pressed ? 0xFF000000 : 0xFFFFFFFF;

        context.fill(x, y, x + size, y + size, bgColor);
        context.drawBorder(x, y, size, size, 0xFF8A2BE2);

        int textW = client.textRenderer.getWidth(label);
        context.drawText(client.textRenderer, label, x + (size - textW) / 2, y + (size - 8) / 2, textColor, false);
    }
}
