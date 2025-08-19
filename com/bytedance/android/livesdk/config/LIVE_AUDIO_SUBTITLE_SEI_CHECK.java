package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_AUDIO_SUBTITLE_SEI_CHECK extends SSettingKey<Boolean> {
    public static final LIVE_AUDIO_SUBTITLE_SEI_CHECK INSTANCE = new LIVE_AUDIO_SUBTITLE_SEI_CHECK();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_AUDIO_SUBTITLE_SEI_CHECK() {
        Boolean bool = Boolean.TRUE;
        super("live_audio_subtitle_sei_check", "检查字幕sei是否符合json格式", bool, bool);
    }
}
