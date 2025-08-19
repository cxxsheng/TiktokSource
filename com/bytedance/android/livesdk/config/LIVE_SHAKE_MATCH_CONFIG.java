package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LIVE_SHAKE_MATCH_CONFIG extends SSettingKey<ShakeMatchTestConfig> {
    public static final LIVE_SHAKE_MATCH_CONFIG INSTANCE = new LIVE_SHAKE_MATCH_CONFIG();

    public LIVE_SHAKE_MATCH_CONFIG() {
        super("live_shake_match_config", "快速匹配优化二期中摇一摇的配置", new ShakeMatchTestConfig(), new ShakeMatchTestConfig());
    }
}
