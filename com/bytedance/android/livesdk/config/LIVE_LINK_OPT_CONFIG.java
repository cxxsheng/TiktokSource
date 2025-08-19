package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LIVE_LINK_OPT_CONFIG extends SSettingKey<LiveLinkOptConfig> {
    public static final LIVE_LINK_OPT_CONFIG INSTANCE = new LIVE_LINK_OPT_CONFIG();

    public LIVE_LINK_OPT_CONFIG() {
        super("live_link_opt_config", "开播与链路优化需求开关配置合集", new LiveLinkOptConfig(), new LiveLinkOptConfig());
    }
}
