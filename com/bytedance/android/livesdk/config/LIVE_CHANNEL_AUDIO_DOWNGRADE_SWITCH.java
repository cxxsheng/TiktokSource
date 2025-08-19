package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_CHANNEL_AUDIO_DOWNGRADE_SWITCH extends SettingKey<Integer> {
    public static final LIVE_CHANNEL_AUDIO_DOWNGRADE_SWITCH INSTANCE = new LIVE_CHANNEL_AUDIO_DOWNGRADE_SWITCH();

    public LIVE_CHANNEL_AUDIO_DOWNGRADE_SWITCH() {
        super("live_chat_channel_audio_downgrade_switch", "频道房边看边聊语音功能是否可用（端上降级）", 0, 0);
    }
}
