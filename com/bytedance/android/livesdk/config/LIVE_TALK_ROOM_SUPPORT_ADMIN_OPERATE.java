package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_TALK_ROOM_SUPPORT_ADMIN_OPERATE extends SettingKey<Boolean> {
    public static final LIVE_TALK_ROOM_SUPPORT_ADMIN_OPERATE INSTANCE = new LIVE_TALK_ROOM_SUPPORT_ADMIN_OPERATE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_TALK_ROOM_SUPPORT_ADMIN_OPERATE() {
        Boolean bool = Boolean.TRUE;
        super("live_talk_room_support_admin_operate", "聊天室是否允许管理员操作连麦用户", bool, bool);
    }
}
