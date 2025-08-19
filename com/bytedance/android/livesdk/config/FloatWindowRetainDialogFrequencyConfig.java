package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class FloatWindowRetainDialogFrequencyConfig {

    @SerializedName("max_showable_days")
    public int LIZ = 4320;

    @SerializedName("max_refuse_times")
    public int LIZIZ = 3;

    public final int getMaxRefuseTimes() {
        return this.LIZIZ;
    }

    public final int getMaxShowableInterval() {
        return this.LIZ;
    }
}
