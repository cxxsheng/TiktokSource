package com.bytedance.android.livesdk.config;

/* loaded from: classes23.dex */
public final class LIVE_HOT_RESET_TIME_INTERVAL extends SSettingKey<Integer> {
    public static final LIVE_HOT_RESET_TIME_INTERVAL INSTANCE = new LIVE_HOT_RESET_TIME_INTERVAL();

    public LIVE_HOT_RESET_TIME_INTERVAL() {
        super("live_hot_reset_time_interval", "高热直播间失效时间间隔", 60, 60);
    }
}
