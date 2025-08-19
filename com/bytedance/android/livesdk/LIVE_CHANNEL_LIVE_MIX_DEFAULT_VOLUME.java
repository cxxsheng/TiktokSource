package com.bytedance.android.livesdk;

import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes8.dex */
public final class LIVE_CHANNEL_LIVE_MIX_DEFAULT_VOLUME extends SSettingKey<Integer> {
    public static final LIVE_CHANNEL_LIVE_MIX_DEFAULT_VOLUME INSTANCE = new LIVE_CHANNEL_LIVE_MIX_DEFAULT_VOLUME();

    public LIVE_CHANNEL_LIVE_MIX_DEFAULT_VOLUME() {
        super("live_chat_channel_audio_mix_default_volume", "频道房边看边聊直播音频托管默认音量", 100, 100);
    }
}
