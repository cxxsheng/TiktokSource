package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_FORCE_UNMUTE_WHEN_VIDEO_TALK_FINISH extends SSettingKey<Boolean> {
    public static final LIVE_FORCE_UNMUTE_WHEN_VIDEO_TALK_FINISH INSTANCE = new LIVE_FORCE_UNMUTE_WHEN_VIDEO_TALK_FINISH();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_FORCE_UNMUTE_WHEN_VIDEO_TALK_FINISH() {
        Boolean bool = Boolean.TRUE;
        super("live_force_unmute_when_video_talk_finish", "视频聊天室结束时强制打开主播mic", bool, bool);
    }
}
