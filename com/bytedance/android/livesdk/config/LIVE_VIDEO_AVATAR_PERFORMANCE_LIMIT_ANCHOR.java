package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_VIDEO_AVATAR_PERFORMANCE_LIMIT_ANCHOR extends SSettingKey<Float> {
    public static final LIVE_VIDEO_AVATAR_PERFORMANCE_LIMIT_ANCHOR INSTANCE = new LIVE_VIDEO_AVATAR_PERFORMANCE_LIMIT_ANCHOR();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_VIDEO_AVATAR_PERFORMANCE_LIMIT_ANCHOR() {
        Float fValueOf = Float.valueOf(7.49f);
        super("live_video_avatar_performance_limit_anchor", "视频聊天室使用avatar最低机型打分要求-for主播", fValueOf, fValueOf);
    }
}
