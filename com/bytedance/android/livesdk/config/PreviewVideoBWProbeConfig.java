package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes34.dex */
public final class PreviewVideoBWProbeConfig {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("speed_test_time")
    public long LIZIZ = 4;

    @SerializedName("limit_count")
    public int LIZJ = 5;

    public final boolean getEnable() {
        return this.LIZ;
    }

    public final int getProbeMaxTimes() {
        return this.LIZJ;
    }
}
