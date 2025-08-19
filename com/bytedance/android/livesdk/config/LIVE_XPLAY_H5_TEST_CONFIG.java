package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;

/* loaded from: classes8.dex */
public final class LIVE_XPLAY_H5_TEST_CONFIG extends SSettingKey<XplayH5TestConfig> {
    public static final LIVE_XPLAY_H5_TEST_CONFIG INSTANCE;

    static {
        LIVE_XPLAY_H5_TEST_CONFIG live_xplay_h5_test_config = new LIVE_XPLAY_H5_TEST_CONFIG();
        INSTANCE = live_xplay_h5_test_config;
        live_xplay_h5_test_config.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    public LIVE_XPLAY_H5_TEST_CONFIG() {
        super("live_xplay_h5_test_config", (Class<XplayH5TestConfig>) XplayH5TestConfig.class, "直播多人场景云游戏H5测试配置", new XplayH5TestConfig(), new XplayH5TestConfig());
    }
}
