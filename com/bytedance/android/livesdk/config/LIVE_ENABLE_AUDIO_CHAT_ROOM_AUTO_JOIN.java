package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_ENABLE_AUDIO_CHAT_ROOM_AUTO_JOIN extends SSettingKey<Boolean> {
    public static final LIVE_ENABLE_AUDIO_CHAT_ROOM_AUTO_JOIN INSTANCE = new LIVE_ENABLE_AUDIO_CHAT_ROOM_AUTO_JOIN();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ENABLE_AUDIO_CHAT_ROOM_AUTO_JOIN() {
        Boolean bool = Boolean.FALSE;
        super("live_enable_audio_chat_room_auto_join", "语音聊天室是否开播自动joinChannel", bool, bool);
    }
}
