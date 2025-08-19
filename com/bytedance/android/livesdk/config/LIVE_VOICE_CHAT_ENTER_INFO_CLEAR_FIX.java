package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_VOICE_CHAT_ENTER_INFO_CLEAR_FIX extends SettingKey<Boolean> {
    public static final LIVE_VOICE_CHAT_ENTER_INFO_CLEAR_FIX INSTANCE = new LIVE_VOICE_CHAT_ENTER_INFO_CLEAR_FIX();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_VOICE_CHAT_ENTER_INFO_CLEAR_FIX() {
        Boolean bool = Boolean.TRUE;
        super("live_voice_chat_enter_info_clear_fix", "语音聊天室关闭清除enter_info数据", bool, bool);
    }
}
