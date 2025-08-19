package com.byted.cast.sdk;

/* loaded from: classes3.dex */
public enum RTCAudioDevice {
    SPEAKER(0),
    EARPIECE(1),
    WIRED_HEADSET(2),
    BLUETOOTH(3),
    NONE(-1);

    public final int value;

    public int value() {
        return this.value;
    }

    RTCAudioDevice(int i) {
        this.value = i;
    }
}
