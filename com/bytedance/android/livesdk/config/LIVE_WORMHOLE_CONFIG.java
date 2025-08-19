package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;
import com.bytedance.android.livesdkapi.model.WormholeConfig;

/* loaded from: classes16.dex */
public final class LIVE_WORMHOLE_CONFIG extends SSettingKey<WormholeConfig> {
    public static final LIVE_WORMHOLE_CONFIG INSTANCE;

    static {
        LIVE_WORMHOLE_CONFIG live_wormhole_config = new LIVE_WORMHOLE_CONFIG();
        INSTANCE = live_wormhole_config;
        live_wormhole_config.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    public LIVE_WORMHOLE_CONFIG() {
        super("live_wormhole_config", "直播wormhole配置", new WormholeConfig(), new WormholeConfig());
    }
}
