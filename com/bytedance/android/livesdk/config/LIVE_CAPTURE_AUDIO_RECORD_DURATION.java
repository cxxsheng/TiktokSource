package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_CAPTURE_AUDIO_RECORD_DURATION extends SSettingKey<Float> {
    public static final LIVE_CAPTURE_AUDIO_RECORD_DURATION INSTANCE = new LIVE_CAPTURE_AUDIO_RECORD_DURATION();

    public LIVE_CAPTURE_AUDIO_RECORD_DURATION() {
        super("live_capture_audio_record_duration", Float.valueOf(0.0f), "全链路音频采集时长，单位秒");
    }
}
