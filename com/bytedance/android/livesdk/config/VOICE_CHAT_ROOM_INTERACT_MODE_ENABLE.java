package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class VOICE_CHAT_ROOM_INTERACT_MODE_ENABLE extends SSettingKey<Boolean> {
    public static final VOICE_CHAT_ROOM_INTERACT_MODE_ENABLE INSTANCE = new VOICE_CHAT_ROOM_INTERACT_MODE_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public VOICE_CHAT_ROOM_INTERACT_MODE_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("voice_chat_room_interact_mode_enable", "语音聊天室interactMode更新", bool, bool);
    }
}
