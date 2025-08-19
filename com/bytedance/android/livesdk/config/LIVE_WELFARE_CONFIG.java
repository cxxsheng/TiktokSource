package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;

/* loaded from: classes27.dex */
public final class LIVE_WELFARE_CONFIG extends SSettingKey<WelfareConfig> {
    public static final LIVE_WELFARE_CONFIG INSTANCE;

    static {
        LIVE_WELFARE_CONFIG live_welfare_config = new LIVE_WELFARE_CONFIG();
        INSTANCE = live_welfare_config;
        live_welfare_config.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    public LIVE_WELFARE_CONFIG() {
        super("live_welfare_opt_config", "公益组件配置", new WelfareConfig(), new WelfareConfig());
    }
}
