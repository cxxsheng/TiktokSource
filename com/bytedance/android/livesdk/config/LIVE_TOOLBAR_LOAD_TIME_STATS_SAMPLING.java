package com.bytedance.android.livesdk.config;

/* loaded from: classes23.dex */
public final class LIVE_TOOLBAR_LOAD_TIME_STATS_SAMPLING extends SSettingKey<Integer> {
    public static final LIVE_TOOLBAR_LOAD_TIME_STATS_SAMPLING INSTANCE = new LIVE_TOOLBAR_LOAD_TIME_STATS_SAMPLING();

    public LIVE_TOOLBAR_LOAD_TIME_STATS_SAMPLING() {
        super("live_toolbar_load_time_stats_sampling", "toolbar加载耗时统计采样率0-100000", 10, 10);
    }
}
