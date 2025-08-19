package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class TALK_ROOM_FULLLINK_GUEST_FALL_BACK_TO_ALOGGER extends SettingKey<Boolean> {
    public static final TALK_ROOM_FULLLINK_GUEST_FALL_BACK_TO_ALOGGER INSTANCE = new TALK_ROOM_FULLLINK_GUEST_FALL_BACK_TO_ALOGGER();

    /* JADX WARN: Illegal instructions before constructor call */
    public TALK_ROOM_FULLLINK_GUEST_FALL_BACK_TO_ALOGGER() {
        Boolean bool = Boolean.TRUE;
        super("talk_room_fulllink_guest_fall_back_to_alogger", "多人场景全链路上报观众侧打印ALog", bool, bool);
    }
}
