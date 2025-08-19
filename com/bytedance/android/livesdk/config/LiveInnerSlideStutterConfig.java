package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes34.dex */
public final class LiveInnerSlideStutterConfig {

    @SerializedName("opt_enable")
    public final boolean LIZ;

    @SerializedName("delay_time_strategy")
    public final int LIZIZ = 1;

    @SerializedName("enable_pull_stream_post")
    public final boolean LIZJ;

    @SerializedName("enable_a_log_post")
    public final boolean LIZLLL;

    @SerializedName("enable_rxjava_async")
    public final boolean LJ;

    @SerializedName("enable_tea_log_post")
    public final boolean LJFF;

    @SerializedName("enable_do_change_page_split")
    public final boolean LJI;

    @SerializedName("enable_populate_delay")
    public final boolean LJII;

    public final int getDelayTimeStrategy() {
        return this.LIZIZ;
    }

    public final boolean getEnableDoChangePageSplit() {
        return this.LJI;
    }

    public final boolean getEnablePopulateDelay() {
        return this.LJII;
    }

    public final boolean getEnablePullStreamPost() {
        return this.LIZJ;
    }

    public final boolean getEnableRxJavaAsync() {
        return this.LJ;
    }

    public final boolean getOptEnable() {
        return this.LIZ;
    }
}
