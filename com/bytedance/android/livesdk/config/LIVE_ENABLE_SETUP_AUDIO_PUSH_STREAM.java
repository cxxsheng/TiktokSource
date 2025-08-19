package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_ENABLE_SETUP_AUDIO_PUSH_STREAM extends SSettingKey<Boolean> {
    public static final LIVE_ENABLE_SETUP_AUDIO_PUSH_STREAM INSTANCE = new LIVE_ENABLE_SETUP_AUDIO_PUSH_STREAM();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ENABLE_SETUP_AUDIO_PUSH_STREAM() {
        Boolean bool = Boolean.TRUE;
        super("live_enable_setup_audio_push_stream", "音频链路合流优化开关", bool, bool);
    }
}
