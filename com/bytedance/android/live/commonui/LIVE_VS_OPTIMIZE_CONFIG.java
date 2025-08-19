package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdkapi.model.VSOptimizeConfig;

/* loaded from: classes34.dex */
public final class LIVE_VS_OPTIMIZE_CONFIG extends SettingKey<VSOptimizeConfig> {
    public static final LIVE_VS_OPTIMIZE_CONFIG INSTANCE = new LIVE_VS_OPTIMIZE_CONFIG();

    public LIVE_VS_OPTIMIZE_CONFIG() {
        super("live_vs_optimize_config", "节目直播体验优化", new VSOptimizeConfig(), new VSOptimizeConfig());
    }
}
