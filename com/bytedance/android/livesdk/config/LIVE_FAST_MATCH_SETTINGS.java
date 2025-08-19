package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LIVE_FAST_MATCH_SETTINGS extends SSettingKey<LiveFastMatchConfig> {
    public static final LIVE_FAST_MATCH_SETTINGS INSTANCE = new LIVE_FAST_MATCH_SETTINGS();

    public LIVE_FAST_MATCH_SETTINGS() {
        super("live_fast_match_settings", "视频聊天室快速匹配相关配置", new LiveFastMatchConfig(), new LiveFastMatchConfig());
    }
}
