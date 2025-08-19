package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LIVE_VIDEO_KTV_PERFORMANCE_LIMIT extends SSettingKey<Float> {
    public static final LIVE_VIDEO_KTV_PERFORMANCE_LIMIT INSTANCE = new LIVE_VIDEO_KTV_PERFORMANCE_LIMIT();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_VIDEO_KTV_PERFORMANCE_LIMIT() {
        Float fValueOf = Float.valueOf(7.09f);
        super("live_video_ktv_performance_limit", "视频聊天室开启ktv最低机型打分要求", fValueOf, fValueOf);
    }
}
