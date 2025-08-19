package com.bytedance.android.livesdk.config;

/* loaded from: classes34.dex */
public final class LIVE_REAL_TIME_PLAYBACK_CONFIG extends SSettingKey<RealTimePlaybackConfig> {
    public static final LIVE_REAL_TIME_PLAYBACK_CONFIG INSTANCE = new LIVE_REAL_TIME_PLAYBACK_CONFIG();

    public LIVE_REAL_TIME_PLAYBACK_CONFIG() {
        super("live_real_time_playback_config", "普通直播间实时回放功能配置", new RealTimePlaybackConfig(), new RealTimePlaybackConfig());
    }
}
