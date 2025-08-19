package com.bytedance.android.livesdk.config;

/* loaded from: classes.dex */
public final class LIVE_CHAT_ROOM_STRONG_REMINDER_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_CHAT_ROOM_STRONG_REMINDER_ENABLE INSTANCE = new LIVE_CHAT_ROOM_STRONG_REMINDER_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_CHAT_ROOM_STRONG_REMINDER_ENABLE() {
        Boolean bool = Boolean.FALSE;
        super("live_chat_room_strong_reminder_enable", "聊天室是否开启连麦强提醒", bool, bool);
    }
}
