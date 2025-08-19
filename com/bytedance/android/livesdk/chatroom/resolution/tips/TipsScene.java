package com.bytedance.android.livesdk.chatroom.resolution.tips;

/* loaded from: classes34.dex */
public enum TipsScene {
    NONE(0, "none"),
    VS(1, "vs"),
    GAME(2, "game");

    public final String des;
    public final int type;

    public final String getDes() {
        return this.des;
    }

    public final int getType() {
        return this.type;
    }

    TipsScene(int i, String str) {
        this.type = i;
        this.des = str;
    }
}
