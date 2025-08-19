package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class HEART_BEAT_RATE extends SSettingKey<Long> {
    public static final HEART_BEAT_RATE INSTANCE = new HEART_BEAT_RATE();

    public HEART_BEAT_RATE() {
        super("live_heart_beat_package_rate", "主播心跳包发送频率ms", 1000L, 1000L);
    }
}
