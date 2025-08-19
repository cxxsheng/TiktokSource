package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.feature.config.LiveFeatureEventFilterConfig;

/* loaded from: classes16.dex */
public final class LIVE_FEATURE_EVENT_FILTER_CONFIG extends SettingKey<LiveFeatureEventFilterConfig> {
    public static final LIVE_FEATURE_EVENT_FILTER_CONFIG INSTANCE = new LIVE_FEATURE_EVENT_FILTER_CONFIG();

    public LIVE_FEATURE_EVENT_FILTER_CONFIG() {
        super("live_feature_event_filter_config", "直播特征包埋点过滤配置", new LiveFeatureEventFilterConfig(), new LiveFeatureEventFilterConfig());
    }
}
