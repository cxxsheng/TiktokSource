package com.bytedance.android.livesdk.config;

/* loaded from: classes23.dex */
public final class LIVE_CAPTURE_AUDIO_DELAY_DURATION extends SSettingKey<Long> {
    public static final LIVE_CAPTURE_AUDIO_DELAY_DURATION INSTANCE = new LIVE_CAPTURE_AUDIO_DELAY_DURATION();

    public LIVE_CAPTURE_AUDIO_DELAY_DURATION() {
        super("live_capture_audio_delay_duration", 0L, "全链路音频采集delay时长，单位秒");
    }
}
