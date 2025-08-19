package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class TALK_ROOM_RTC_SEI_ENABLE extends SSettingKey<Boolean> {
    public static final TALK_ROOM_RTC_SEI_ENABLE INSTANCE = new TALK_ROOM_RTC_SEI_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public TALK_ROOM_RTC_SEI_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("talk_room_rtc_sei_enable", "聊天室开启非关键帧SEI", bool, bool);
    }
}
