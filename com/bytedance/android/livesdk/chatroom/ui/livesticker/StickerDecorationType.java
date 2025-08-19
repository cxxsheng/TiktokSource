package com.bytedance.android.livesdk.chatroom.ui.livesticker;

/* loaded from: classes52.dex */
public enum StickerDecorationType {
    TEXT_STICKER(0),
    IMAGE_STICKER(1);

    public final int type;

    public final int getType() {
        return this.type;
    }

    StickerDecorationType(int i) {
        this.type = i;
    }
}
