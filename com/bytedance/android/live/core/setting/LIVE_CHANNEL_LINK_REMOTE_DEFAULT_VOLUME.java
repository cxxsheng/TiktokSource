package com.bytedance.android.live.core.setting;

import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes8.dex */
public final class LIVE_CHANNEL_LINK_REMOTE_DEFAULT_VOLUME extends SSettingKey<Integer> {
    public static final LIVE_CHANNEL_LINK_REMOTE_DEFAULT_VOLUME INSTANCE = new LIVE_CHANNEL_LINK_REMOTE_DEFAULT_VOLUME();

    public LIVE_CHANNEL_LINK_REMOTE_DEFAULT_VOLUME() {
        super("live_chat_channel_audio_playback_default_volume", "频道房边看边聊聊天默认音量", 25, 25);
    }
}
