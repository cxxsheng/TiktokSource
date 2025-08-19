package com.bytedance.android.livesdk.config;

/* loaded from: classes.dex */
public final class LIVE_AUDIO_LINK_FIRST_FRAME_ADAPT extends SSettingKey<Boolean> {
    public static final LIVE_AUDIO_LINK_FIRST_FRAME_ADAPT INSTANCE = new LIVE_AUDIO_LINK_FIRST_FRAME_ADAPT();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_AUDIO_LINK_FIRST_FRAME_ADAPT() {
        Boolean bool = Boolean.TRUE;
        super("live_audio_link_first_frame_adapt", "视频聊天室IOS语音连线首帧为视频帧的适配开关", bool, bool);
    }
}
