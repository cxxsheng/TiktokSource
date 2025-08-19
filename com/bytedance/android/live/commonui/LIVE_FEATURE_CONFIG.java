package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.feature.config.LiveFeatureConfig;

/* loaded from: classes16.dex */
public final class LIVE_FEATURE_CONFIG extends SettingKey<LiveFeatureConfig> {
    public static final LIVE_FEATURE_CONFIG INSTANCE = new LIVE_FEATURE_CONFIG();

    public LIVE_FEATURE_CONFIG() {
        super("live_feature_config", "直播特征包配置", new LiveFeatureConfig(), new LiveFeatureConfig());
    }
}
