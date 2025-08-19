package com.bytedance.android.livesdk.clearscreen;

/* loaded from: classes34.dex */
public enum ZoomType {
    NORMAL(0),
    LOCK(1);

    public final int type;

    public final int getType() {
        return this.type;
    }

    ZoomType(int i) {
        this.type = i;
    }
}
