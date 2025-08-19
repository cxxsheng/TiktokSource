package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes52.dex */
public final class LIVE_FEED_DRAWER_INTER_KEY extends SSettingKey<List<? extends String>> {
    public static final LIVE_FEED_DRAWER_INTER_KEY INSTANCE;

    static {
        LIVE_FEED_DRAWER_INTER_KEY live_feed_drawer_inter_key = new LIVE_FEED_DRAWER_INTER_KEY();
        INSTANCE = live_feed_drawer_inter_key;
        live_feed_drawer_inter_key.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    public LIVE_FEED_DRAWER_INTER_KEY() {
        super("live_feed_drawer_unified_config", "feed支持上下滑入口统一配置", Arrays.asList("homepage_hot_video_head", "homepage_hot_live_cell", "homepage_follow_video_head", "homepage_follow_live_cell", "homepage_fresh_live_cell", "homepage_fresh_video_head"), Arrays.asList("homepage_hot_video_head", "homepage_hot_live_cell", "homepage_follow_video_head", "homepage_follow_live_cell", "homepage_fresh_live_cell", "homepage_fresh_video_head"));
    }
}
