package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LIVE_VIDEO_AVATAR_PERFORMANCE_LIMIT_GUEST extends SSettingKey<Float> {
    public static final LIVE_VIDEO_AVATAR_PERFORMANCE_LIMIT_GUEST INSTANCE = new LIVE_VIDEO_AVATAR_PERFORMANCE_LIMIT_GUEST();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_VIDEO_AVATAR_PERFORMANCE_LIMIT_GUEST() {
        Float fValueOf = Float.valueOf(5.5f);
        super("live_video_avatar_performance_limit_guest", "视频聊天室使用avatar最低机型打分要求-for嘉宾", fValueOf, fValueOf);
    }
}
