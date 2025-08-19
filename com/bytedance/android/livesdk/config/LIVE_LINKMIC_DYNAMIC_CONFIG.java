package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;

/* loaded from: classes8.dex */
public final class LIVE_LINKMIC_DYNAMIC_CONFIG extends SSettingKey<LiveLinkmicDynamicConfig> {
    public static final LIVE_LINKMIC_DYNAMIC_CONFIG INSTANCE;

    static {
        LIVE_LINKMIC_DYNAMIC_CONFIG live_linkmic_dynamic_config = new LIVE_LINKMIC_DYNAMIC_CONFIG();
        INSTANCE = live_linkmic_dynamic_config;
        live_linkmic_dynamic_config.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    public LIVE_LINKMIC_DYNAMIC_CONFIG() {
        super("live_linkmic_dynamic_config", (Class<LiveLinkmicDynamicConfig>) LiveLinkmicDynamicConfig.class, "直播多人场景动态化配置", new LiveLinkmicDynamicConfig(), new LiveLinkmicDynamicConfig());
    }
}
