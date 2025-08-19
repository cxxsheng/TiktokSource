package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class VOICE_CHAT_FASTMATCH_ENABLE extends SSettingKey<Boolean> {
    public static final VOICE_CHAT_FASTMATCH_ENABLE INSTANCE = new VOICE_CHAT_FASTMATCH_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public VOICE_CHAT_FASTMATCH_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("audience_interact_enable_fast_match", "语音聊天室快速匹配开关", bool, bool);
    }
}
