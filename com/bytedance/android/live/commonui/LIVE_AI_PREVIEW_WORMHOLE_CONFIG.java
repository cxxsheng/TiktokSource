package com.bytedance.android.live.commonui;

import X.C908550Zdq;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;

/* loaded from: classes16.dex */
public final class LIVE_AI_PREVIEW_WORMHOLE_CONFIG extends SettingKey<C908550Zdq> {
    public static final LIVE_AI_PREVIEW_WORMHOLE_CONFIG INSTANCE;

    static {
        LIVE_AI_PREVIEW_WORMHOLE_CONFIG live_ai_preview_wormhole_config = new LIVE_AI_PREVIEW_WORMHOLE_CONFIG();
        INSTANCE = live_ai_preview_wormhole_config;
        live_ai_preview_wormhole_config.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    public LIVE_AI_PREVIEW_WORMHOLE_CONFIG() {
        super("live_ai_preview_wormhole_config", "直播端智能外流预拉流配置", new C908550Zdq(), new C908550Zdq());
    }
}
