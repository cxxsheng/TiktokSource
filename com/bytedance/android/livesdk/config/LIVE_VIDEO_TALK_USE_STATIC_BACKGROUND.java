package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_VIDEO_TALK_USE_STATIC_BACKGROUND extends SSettingKey<Boolean> {
    public static final LIVE_VIDEO_TALK_USE_STATIC_BACKGROUND INSTANCE = new LIVE_VIDEO_TALK_USE_STATIC_BACKGROUND();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_VIDEO_TALK_USE_STATIC_BACKGROUND() {
        Boolean bool = Boolean.TRUE;
        super("live_video_talk_use_static_background", "视频聊天室直播低端机型是否使用静态背景", bool, bool);
    }
}
