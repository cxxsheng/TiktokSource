package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class DIGG_TAP_MAX_INTERVAL extends SSettingKey<Long> {
    public static final DIGG_TAP_MAX_INTERVAL INSTANCE = new DIGG_TAP_MAX_INTERVAL();

    public DIGG_TAP_MAX_INTERVAL() {
        super("digg_tap_map_interval", "点赞触发间隔 (ms)", 700L, 500L);
    }
}
