package com.bytedance.android.livesdk.config;

/* loaded from: classes23.dex */
public final class VS_DIGG_TAP_MAX_INTERVAL extends SSettingKey<Long> {
    public static final VS_DIGG_TAP_MAX_INTERVAL INSTANCE = new VS_DIGG_TAP_MAX_INTERVAL();

    public VS_DIGG_TAP_MAX_INTERVAL() {
        super("vs_digg_tap_max_interval", "VS点赞触发间隔 (ms)", 300L, 300L);
    }
}
