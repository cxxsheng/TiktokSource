package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_AUDIO_RESOLUTION_OPT extends SSettingKey<AudioBlackFrameOptConfig> {
    public static final LIVE_AUDIO_RESOLUTION_OPT INSTANCE = new LIVE_AUDIO_RESOLUTION_OPT();

    public LIVE_AUDIO_RESOLUTION_OPT() {
        super("live_audio_resolution_opt", "语音聊天室黑帧分辨率优化", new AudioBlackFrameOptConfig(), new AudioBlackFrameOptConfig());
    }
}
