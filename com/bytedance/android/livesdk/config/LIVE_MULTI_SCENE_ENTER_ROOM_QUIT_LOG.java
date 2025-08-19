package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes.dex */
public final class LIVE_MULTI_SCENE_ENTER_ROOM_QUIT_LOG extends SettingKey<Boolean> {
    public static final LIVE_MULTI_SCENE_ENTER_ROOM_QUIT_LOG INSTANCE = new LIVE_MULTI_SCENE_ENTER_ROOM_QUIT_LOG();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_MULTI_SCENE_ENTER_ROOM_QUIT_LOG() {
        Boolean bool = Boolean.TRUE;
        super("live_multi_scene_enter_room_quit_log", "多人场景进房中途退房上报埋点", bool, bool);
    }
}
