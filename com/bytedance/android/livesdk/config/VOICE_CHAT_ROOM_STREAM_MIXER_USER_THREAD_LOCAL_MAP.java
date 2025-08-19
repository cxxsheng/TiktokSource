package com.bytedance.android.livesdk.config;

/* loaded from: classes.dex */
public final class VOICE_CHAT_ROOM_STREAM_MIXER_USER_THREAD_LOCAL_MAP extends SSettingKey<Integer[]> {
    public static final VOICE_CHAT_ROOM_STREAM_MIXER_USER_THREAD_LOCAL_MAP INSTANCE = new VOICE_CHAT_ROOM_STREAM_MIXER_USER_THREAD_LOCAL_MAP();

    public VOICE_CHAT_ROOM_STREAM_MIXER_USER_THREAD_LOCAL_MAP() {
        super("voice_chat_room_stream_mixer_user_thread_local_map", "语音聊天室主播合流时，使用线程本地的map去计算sei的场景", new Integer[]{16}, new Integer[]{16});
    }
}
