package com.bytedance.android.live.feature.config;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class LiveSkipSequenceReportConfig {

    @SerializedName("enable")
    public boolean LIZ = true;

    @SerializedName("feats_count")
    public int LIZIZ = 50;

    @SerializedName("skip_time_threshold")
    public long LIZJ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    @SerializedName("log_enable")
    public boolean LIZLLL = true;

    public final boolean getEnable() {
        return this.LIZ;
    }

    public final boolean getLogEnable() {
        return this.LIZLLL;
    }

    public final int getSize() {
        return this.LIZIZ;
    }

    public final long getSkipTimeThreshold() {
        return this.LIZJ;
    }
}
