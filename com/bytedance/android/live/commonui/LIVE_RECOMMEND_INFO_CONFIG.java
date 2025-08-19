package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveRecommendInfoConfig;

/* loaded from: classes16.dex */
public final class LIVE_RECOMMEND_INFO_CONFIG extends SettingKey<LiveRecommendInfoConfig> {
    public static final LIVE_RECOMMEND_INFO_CONFIG INSTANCE = new LIVE_RECOMMEND_INFO_CONFIG();

    public LIVE_RECOMMEND_INFO_CONFIG() {
        super("live_recommend_info_config", "推荐下发字段配置", new LiveRecommendInfoConfig(), new LiveRecommendInfoConfig());
    }
}
