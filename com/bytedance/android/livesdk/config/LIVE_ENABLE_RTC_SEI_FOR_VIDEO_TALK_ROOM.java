package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_ENABLE_RTC_SEI_FOR_VIDEO_TALK_ROOM extends SSettingKey<Boolean> {
    public static final LIVE_ENABLE_RTC_SEI_FOR_VIDEO_TALK_ROOM INSTANCE = new LIVE_ENABLE_RTC_SEI_FOR_VIDEO_TALK_ROOM();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ENABLE_RTC_SEI_FOR_VIDEO_TALK_ROOM() {
        Boolean bool = Boolean.TRUE;
        super("live_enable_rtc_sei_for_video_talk_room", "视频聊天室语音模式开启替换黑帧SEI优化", bool, bool);
    }
}
