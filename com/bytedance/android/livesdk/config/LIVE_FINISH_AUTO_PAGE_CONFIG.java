package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;

/* loaded from: classes52.dex */
public final class LIVE_FINISH_AUTO_PAGE_CONFIG extends SSettingKey<LiveFinishedAutoPageConfig> {
    public static final LIVE_FINISH_AUTO_PAGE_CONFIG INSTANCE;

    static {
        LIVE_FINISH_AUTO_PAGE_CONFIG live_finish_auto_page_config = new LIVE_FINISH_AUTO_PAGE_CONFIG();
        INSTANCE = live_finish_auto_page_config;
        live_finish_auto_page_config.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    public LIVE_FINISH_AUTO_PAGE_CONFIG() {
        super("live_finished_auto_page_config", "关播页自动切换", new LiveFinishedAutoPageConfig(), new LiveFinishedAutoPageConfig());
    }
}
