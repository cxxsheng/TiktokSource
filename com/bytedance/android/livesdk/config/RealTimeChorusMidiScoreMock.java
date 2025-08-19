package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes8.dex */
public final class RealTimeChorusMidiScoreMock {

    @SerializedName("mock_enable")
    public boolean LIZ;

    @SerializedName("mock_score")
    public float LIZIZ;

    @SerializedName("mock_rtt")
    public int LIZJ = 100;

    @SerializedName("mock_fraction_lost")
    public double LIZLLL;

    @SerializedName("mock_device_loop_delay")
    public double LJ;

    @SerializedName("mock_volume")
    public double LJFF;

    @SerializedName("mock_device_cap_frame_rate")
    public double LJI;

    public final boolean getEnable() {
        return this.LIZ;
    }

    public final float getScore() {
        return this.LIZIZ;
    }
}
