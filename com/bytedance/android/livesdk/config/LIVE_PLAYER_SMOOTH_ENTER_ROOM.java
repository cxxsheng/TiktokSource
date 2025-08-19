package com.bytedance.android.livesdk.config;

import X.C666240Pxz;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;

/* loaded from: classes8.dex */
public final class LIVE_PLAYER_SMOOTH_ENTER_ROOM extends SSettingKey<C666240Pxz> {
    public static final LIVE_PLAYER_SMOOTH_ENTER_ROOM INSTANCE;

    static {
        LIVE_PLAYER_SMOOTH_ENTER_ROOM live_player_smooth_enter_room = new LIVE_PLAYER_SMOOTH_ENTER_ROOM();
        INSTANCE = live_player_smooth_enter_room;
        live_player_smooth_enter_room.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    public LIVE_PLAYER_SMOOTH_ENTER_ROOM() {
        super("live_player_smooth_enter_room", "多人场景预览流播放器平滑进房优化", new C666240Pxz(), new C666240Pxz());
    }
}
