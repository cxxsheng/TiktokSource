package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_VOICE_CHAT_ENTER_BACKGROUND_MUTE_FIX extends SettingKey<Boolean> {
    public static final LIVE_VOICE_CHAT_ENTER_BACKGROUND_MUTE_FIX INSTANCE = new LIVE_VOICE_CHAT_ENTER_BACKGROUND_MUTE_FIX();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_VOICE_CHAT_ENTER_BACKGROUND_MUTE_FIX() {
        Boolean bool = Boolean.TRUE;
        super("live_voice_chat_enter_background_mute_fix", "语音聊天室嘉宾被主播静音后打开私信等全屏页面，主播取消静音，不应开始采集音频", bool, bool);
    }
}
