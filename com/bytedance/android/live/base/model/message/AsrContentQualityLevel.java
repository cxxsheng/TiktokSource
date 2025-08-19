package com.bytedance.android.live.base.model.message;

/* loaded from: classes51.dex */
public enum AsrContentQualityLevel {
    AsrContentQualityLevelUnDefined(0),
    AsrContentQualityLevelLow(1),
    AsrContentQualityLevelHigh(2);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    AsrContentQualityLevel(int i) {
        this.value = i;
    }
}
