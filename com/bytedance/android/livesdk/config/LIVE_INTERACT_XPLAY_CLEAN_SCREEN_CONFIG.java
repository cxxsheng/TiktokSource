package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.config.interact.BarrageGameCleanScreenConfig;

/* loaded from: classes52.dex */
public final class LIVE_INTERACT_XPLAY_CLEAN_SCREEN_CONFIG extends SSettingKey<BarrageGameCleanScreenConfig> {
    public static final LIVE_INTERACT_XPLAY_CLEAN_SCREEN_CONFIG INSTANCE = new LIVE_INTERACT_XPLAY_CLEAN_SCREEN_CONFIG();

    public LIVE_INTERACT_XPLAY_CLEAN_SCREEN_CONFIG() {
        super("live_interact_xplay_clean_screen_config", "云游戏弹幕玩法清屏配置", new BarrageGameCleanScreenConfig(), new BarrageGameCleanScreenConfig());
    }
}
