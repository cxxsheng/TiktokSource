package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_VOICE_CHAT_ROOM_BACKGROUND_RECOVER_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_VOICE_CHAT_ROOM_BACKGROUND_RECOVER_ENABLE INSTANCE = new LIVE_VOICE_CHAT_ROOM_BACKGROUND_RECOVER_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_VOICE_CHAT_ROOM_BACKGROUND_RECOVER_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_voice_chat_room_background_recover_enable", "语音聊天室是否允许兜底恢复背景可见", bool, bool);
    }
}
