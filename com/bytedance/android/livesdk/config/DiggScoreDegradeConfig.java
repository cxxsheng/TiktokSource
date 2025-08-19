package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes27.dex */
public final class DiggScoreDegradeConfig {

    @SerializedName("enable_high_score_limit")
    public double LIZ = 6.5d;

    @SerializedName("enable_low_score_limit")
    public double LIZIZ;

    @SerializedName("hide_other_digg_animation")
    public boolean LIZJ;

    public final double getEnableHighScoreLimit() {
        return this.LIZ;
    }

    public final double getEnableLowScoreLimit() {
        return this.LIZIZ;
    }

    public final boolean getHideOtherDiggAnimation() {
        return this.LIZJ;
    }
}
