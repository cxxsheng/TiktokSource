package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_VOICE_CHAT_PRE_ONLINE_SWITCH_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_VOICE_CHAT_PRE_ONLINE_SWITCH_ENABLE INSTANCE = new LIVE_VOICE_CHAT_PRE_ONLINE_SWITCH_ENABLE();

    public LIVE_VOICE_CHAT_PRE_ONLINE_SWITCH_ENABLE() {
        super("live_multi_audio_anchor_show_audience_onSeat", "聊天室主播设置是否有观众预上麦选项", Boolean.FALSE, Boolean.TRUE);
    }
}
