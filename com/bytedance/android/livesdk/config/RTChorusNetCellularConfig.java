package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes8.dex */
public final class RTChorusNetCellularConfig {

    @SerializedName("cellular_enable")
    public boolean LIZ;

    @SerializedName("cellular_dialog_show_max_count")
    public int LIZIZ = 4;

    @SerializedName("cellular_dialog_duration_time")
    public int LIZJ = 5;

    @SerializedName("cellular_dialog_show_interval")
    public long LIZLLL = 86400000;

    @SerializedName("rtt_threshold")
    public int LJ = 4;

    @SerializedName("rtt_continue_count")
    public int LJFF = 5;

    public final int getCellularDialogDurationTime() {
        return this.LIZJ;
    }

    public final long getCellularDialogShowInterval() {
        return this.LIZLLL;
    }

    public final boolean getCellularEnable() {
        return this.LIZ;
    }

    public final int getCellularMaxCount() {
        return this.LIZIZ;
    }

    public final int getTxQualityCount() {
        return this.LJFF;
    }

    public final int getTxQualityLevel() {
        return this.LJ;
    }
}
