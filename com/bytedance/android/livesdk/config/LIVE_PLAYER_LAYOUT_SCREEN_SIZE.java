package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes45.dex */
public final class LIVE_PLAYER_LAYOUT_SCREEN_SIZE extends SettingKey<Boolean> {
    public static final LIVE_PLAYER_LAYOUT_SCREEN_SIZE INSTANCE = new LIVE_PLAYER_LAYOUT_SCREEN_SIZE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_PLAYER_LAYOUT_SCREEN_SIZE() {
        Boolean bool = Boolean.FALSE;
        super("live_player_layout_screen_size", "播放器布局优化_传入宽高", bool, bool);
    }
}
