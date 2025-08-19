package com.bytedance.android.livesdk.config;

/* loaded from: classes27.dex */
public final class LIVE_DIGG_SCORE_DEGRADE_CONFIG extends SSettingKey<DiggScoreDegradeConfig> {
    public static final LIVE_DIGG_SCORE_DEGRADE_CONFIG INSTANCE = new LIVE_DIGG_SCORE_DEGRADE_CONFIG();

    public LIVE_DIGG_SCORE_DEGRADE_CONFIG() {
        super("live_digg_score_degrade_config", "中低端机点赞降级配置", new DiggScoreDegradeConfig(), new DiggScoreDegradeConfig());
    }
}
