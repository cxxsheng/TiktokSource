package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_CHAT_CHANNEL_STOP_AUDIO_CAPTURE_AFTER_MUTE extends SettingKey<Boolean> {
    public static final LIVE_CHAT_CHANNEL_STOP_AUDIO_CAPTURE_AFTER_MUTE INSTANCE = new LIVE_CHAT_CHANNEL_STOP_AUDIO_CAPTURE_AFTER_MUTE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_CHAT_CHANNEL_STOP_AUDIO_CAPTURE_AFTER_MUTE() {
        Boolean bool = Boolean.FALSE;
        super("live_chat_channel_stop_audio_capture_after_mute", "频道房语音音频采集与发布是否同步", bool, bool);
    }
}
