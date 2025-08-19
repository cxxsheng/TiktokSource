package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_MULTI_SCENE_ENTER_ROOM_SYNC_TO_FULL_LINK extends SettingKey<Boolean> {
    public static final LIVE_MULTI_SCENE_ENTER_ROOM_SYNC_TO_FULL_LINK INSTANCE = new LIVE_MULTI_SCENE_ENTER_ROOM_SYNC_TO_FULL_LINK();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_MULTI_SCENE_ENTER_ROOM_SYNC_TO_FULL_LINK() {
        Boolean bool = Boolean.TRUE;
        super("live_multi_scene_enter_room_sync_to_full_link", "多人场景进房上报埋点到全链路", bool, bool);
    }
}
