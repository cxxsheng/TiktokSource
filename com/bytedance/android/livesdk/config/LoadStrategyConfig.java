package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes34.dex */
public final class LoadStrategyConfig {

    @SerializedName("load_strategy")
    public String LIZ;

    @SerializedName("load_p0_delay_time")
    public long LIZIZ;

    @SerializedName("p0_inner_delay_time")
    public Map<Double, Long> LIZJ;

    @SerializedName("load_p1_delay_time")
    public long LIZLLL;

    @SerializedName("p1_inner_delay_time")
    public Map<Double, Long> LJ;

    @SerializedName("load_p2_delay_time")
    public long LJFF;

    @SerializedName("p2_inner_delay_time")
    public Map<Double, Long> LJI;

    @SerializedName("load_other_delay_time")
    public long LJII;

    @SerializedName("other_inner_delay_time")
    public Map<Double, Long> LJIIIIZZ;

    public final long getLoadOtherDelayTime() {
        return this.LJII;
    }

    public final long getLoadP0DelayTime() {
        return this.LIZIZ;
    }

    public final long getLoadP1DelayTime() {
        return this.LIZLLL;
    }

    public final long getLoadP2DelayTime() {
        return this.LJFF;
    }

    public final String getLoadStrategy() {
        return this.LIZ;
    }

    public final Map<Double, Long> getOtherInnerDelayTime() {
        return this.LJIIIIZZ;
    }

    public final Map<Double, Long> getP0InnerDelayTime() {
        return this.LIZJ;
    }

    public final Map<Double, Long> getP1InnerDelayTime() {
        return this.LJ;
    }

    public final Map<Double, Long> getP2InnerDelayTime() {
        return this.LJI;
    }
}
