package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LIVE_MULTI_AUDIO_PUB_STREAM_FALL_BACK_PROTECT extends SSettingKey<Boolean> {
    public static final LIVE_MULTI_AUDIO_PUB_STREAM_FALL_BACK_PROTECT INSTANCE = new LIVE_MULTI_AUDIO_PUB_STREAM_FALL_BACK_PROTECT();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_MULTI_AUDIO_PUB_STREAM_FALL_BACK_PROTECT() {
        Boolean bool = Boolean.TRUE;
        super("live_multi_audio_pub_stream_fall_back_protect", "【语音】跨房厅战公共流回退到跨房流后，首帧回调到来不再mute跨房流", bool, bool);
    }
}
