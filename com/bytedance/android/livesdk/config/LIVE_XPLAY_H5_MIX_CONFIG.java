package com.bytedance.android.livesdk.config;

import X.C671530QFo;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;
import com.google.gson.reflect.TypeToken;
import java.util.Map;

/* loaded from: classes2.dex */
public final class LIVE_XPLAY_H5_MIX_CONFIG extends SSettingKey<Map<Integer, ? extends XplayH5MixConfig>> {
    public static final LIVE_XPLAY_H5_MIX_CONFIG INSTANCE;

    static {
        LIVE_XPLAY_H5_MIX_CONFIG live_xplay_h5_mix_config = new LIVE_XPLAY_H5_MIX_CONFIG();
        INSTANCE = live_xplay_h5_mix_config;
        live_xplay_h5_mix_config.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    public LIVE_XPLAY_H5_MIX_CONFIG() {
        super("live_interact_xplay_mix_config", new TypeToken<Map<Integer, ? extends XplayH5MixConfig>>() { // from class: X.0Flb
        }.getType(), C671530QFo.LIZ());
    }
}
