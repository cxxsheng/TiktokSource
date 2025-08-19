package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class MultiLinkSeiOptConfig {

    @SerializedName("is_enable_log")
    public boolean LIZ = true;

    @SerializedName("timer_duration")
    public long LIZIZ = 6000;

    @SerializedName("is_enable_trace")
    public boolean LIZJ = true;

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final long getTimerDuration() {
        return this.LIZIZ;
    }

    public final boolean isEnableLog() {
        return this.LIZ;
    }
}
