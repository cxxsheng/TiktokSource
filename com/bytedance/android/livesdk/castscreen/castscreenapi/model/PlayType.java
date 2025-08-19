package com.bytedance.android.livesdk.castscreen.castscreenapi.model;

/* loaded from: classes43.dex */
public enum PlayType {
    Unknown(0),
    PC(1),
    Pad(2),
    PCPad(3);

    public final long value;

    public final long getValue() {
        return this.value;
    }

    PlayType(long j) {
        this.value = j;
    }
}
