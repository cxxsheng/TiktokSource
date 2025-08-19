package com.bytedance.android.livesdk.config;

/* loaded from: classes.dex */
public final class VIDEO_TALK_ROOM_STREAM_MIXER_USER_THREAD_LOCAL_MAP extends SSettingKey<Integer[]> {
    public static final VIDEO_TALK_ROOM_STREAM_MIXER_USER_THREAD_LOCAL_MAP INSTANCE = new VIDEO_TALK_ROOM_STREAM_MIXER_USER_THREAD_LOCAL_MAP();

    public VIDEO_TALK_ROOM_STREAM_MIXER_USER_THREAD_LOCAL_MAP() {
        super("video_talk_room_stream_mixer_user_thread_local_map", "视频聊天室主播合流时，使用线程本地的map去计算sei的场景", new Integer[]{16}, new Integer[]{16});
    }
}
