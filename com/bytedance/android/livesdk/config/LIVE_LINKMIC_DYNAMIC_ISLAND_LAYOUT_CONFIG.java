package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;

/* loaded from: classes8.dex */
public final class LIVE_LINKMIC_DYNAMIC_ISLAND_LAYOUT_CONFIG extends SSettingKey<LiveLinkmicDynamicIslandLayoutConfig> {
    public static final LIVE_LINKMIC_DYNAMIC_ISLAND_LAYOUT_CONFIG INSTANCE;

    static {
        LIVE_LINKMIC_DYNAMIC_ISLAND_LAYOUT_CONFIG live_linkmic_dynamic_island_layout_config = new LIVE_LINKMIC_DYNAMIC_ISLAND_LAYOUT_CONFIG();
        INSTANCE = live_linkmic_dynamic_island_layout_config;
        live_linkmic_dynamic_island_layout_config.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    public LIVE_LINKMIC_DYNAMIC_ISLAND_LAYOUT_CONFIG() {
        super("live_linkmic_dynamic_island_layout_config", (Class<LiveLinkmicDynamicIslandLayoutConfig>) LiveLinkmicDynamicIslandLayoutConfig.class, "灵活布局兜底配置", new LiveLinkmicDynamicIslandLayoutConfig(), new LiveLinkmicDynamicIslandLayoutConfig());
    }
}
