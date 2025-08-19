package com.bytedance.android.livesdk;

import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes8.dex */
public final class LIVE_CHANNEL_LINK_AUDIO_PROCESS_DELAY_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_CHANNEL_LINK_AUDIO_PROCESS_DELAY_ENABLE INSTANCE = new LIVE_CHANNEL_LINK_AUDIO_PROCESS_DELAY_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_CHANNEL_LINK_AUDIO_PROCESS_DELAY_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_chat_channel_link_audio_process_delay_enable", "频道房边看边聊音频托管是否延后", bool, bool);
    }
}
