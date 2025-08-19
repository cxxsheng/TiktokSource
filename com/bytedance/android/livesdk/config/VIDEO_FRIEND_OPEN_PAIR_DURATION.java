package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class VIDEO_FRIEND_OPEN_PAIR_DURATION extends SSettingKey<Long> {
    public static final VIDEO_FRIEND_OPEN_PAIR_DURATION INSTANCE = new VIDEO_FRIEND_OPEN_PAIR_DURATION();

    public VIDEO_FRIEND_OPEN_PAIR_DURATION() {
        super("video_friend_open_pair_duration", "视频交友触发配对的冷却时间", 900000L, 900000L);
    }
}
