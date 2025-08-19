package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdkapi.model.PlayerInnerDrawerConfig;

/* loaded from: classes23.dex */
public final class PLAYER_INNER_DRAW_CONFIG extends SSettingKey<PlayerInnerDrawerConfig> {
    public static final PLAYER_INNER_DRAW_CONFIG INSTANCE = new PLAYER_INNER_DRAW_CONFIG();

    public PLAYER_INNER_DRAW_CONFIG() {
        super("live_inner_draw_player_config", "内流播放器配置", new PlayerInnerDrawerConfig(true, true, 300L, true, true, true, true, false, true, true, true, true, true, true, true, true, -1, false, false, true, false, true, true), new PlayerInnerDrawerConfig(true, true, 300L, true, true, true, true, false, true, true, true, true, true, true, true, true, -1, false, false, true, false, true, true));
    }
}
