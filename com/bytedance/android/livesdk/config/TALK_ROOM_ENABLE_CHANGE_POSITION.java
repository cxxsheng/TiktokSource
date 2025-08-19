package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class TALK_ROOM_ENABLE_CHANGE_POSITION extends SSettingKey<Boolean> {
    public static final TALK_ROOM_ENABLE_CHANGE_POSITION INSTANCE = new TALK_ROOM_ENABLE_CHANGE_POSITION();

    /* JADX WARN: Illegal instructions before constructor call */
    public TALK_ROOM_ENABLE_CHANGE_POSITION() {
        Boolean bool = Boolean.FALSE;
        super("chat_room_enable_change_position", "聊天室是否开启自由切换麦位", bool, bool);
    }
}
