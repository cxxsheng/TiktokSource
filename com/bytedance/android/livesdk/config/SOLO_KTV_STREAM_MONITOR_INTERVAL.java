package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class SOLO_KTV_STREAM_MONITOR_INTERVAL extends SSettingKey<Long> {
    public static final SOLO_KTV_STREAM_MONITOR_INTERVAL INSTANCE = new SOLO_KTV_STREAM_MONITOR_INTERVAL();

    public SOLO_KTV_STREAM_MONITOR_INTERVAL() {
        super("solo_ktv_stream_monitor_interval", "录唱流监控interaval", 5000L, 5000L);
    }
}
