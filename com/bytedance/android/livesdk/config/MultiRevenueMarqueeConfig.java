package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;

/* loaded from: classes8.dex */
public final class MultiRevenueMarqueeConfig {

    @SerializedName("scroll_delay")
    public int LIZ = 1000;

    @SerializedName("switch_interval")
    public int LIZIZ = ReportExperiment.REPORT_RANDOM_MAX;

    @SerializedName("scroll_speed")
    public int LIZJ = 26;

    public final int getScrollDelay() {
        return this.LIZ;
    }

    public final int getScrollSpeed() {
        return this.LIZJ;
    }

    public final int getSwitchInterval() {
        return this.LIZIZ;
    }
}
