package com.bytedance.android.live.core.setting;

import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes8.dex */
public final class LIVE_ROOM_FIGHT_SETTTING_UPDATE_TO_ADMIN extends SSettingKey<Boolean> {
    public static final LIVE_ROOM_FIGHT_SETTTING_UPDATE_TO_ADMIN INSTANCE = new LIVE_ROOM_FIGHT_SETTTING_UPDATE_TO_ADMIN();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ROOM_FIGHT_SETTTING_UPDATE_TO_ADMIN() {
        Boolean bool = Boolean.TRUE;
        super("live_room_fight_settting_update_to_admin", "厅战配置更新后，同步给管理员和主播", bool, bool);
    }
}
