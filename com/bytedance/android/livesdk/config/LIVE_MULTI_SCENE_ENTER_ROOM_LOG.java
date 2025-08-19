package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_MULTI_SCENE_ENTER_ROOM_LOG extends SettingKey<Boolean> {
    public static final LIVE_MULTI_SCENE_ENTER_ROOM_LOG INSTANCE = new LIVE_MULTI_SCENE_ENTER_ROOM_LOG();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_MULTI_SCENE_ENTER_ROOM_LOG() {
        Boolean bool = Boolean.TRUE;
        super("live_multi_scene_enter_room_log", "多人场景进房上报埋点", bool, bool);
    }
}
