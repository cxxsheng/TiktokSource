package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class VOICE_CHAT_ANCHOR_MIC_SEAT_REFRESH extends SSettingKey<Boolean> {
    public static final VOICE_CHAT_ANCHOR_MIC_SEAT_REFRESH INSTANCE = new VOICE_CHAT_ANCHOR_MIC_SEAT_REFRESH();

    /* JADX WARN: Illegal instructions before constructor call */
    public VOICE_CHAT_ANCHOR_MIC_SEAT_REFRESH() {
        Boolean bool = Boolean.TRUE;
        super("voice_chat_anchor_mic_seat_refresh", "语音聊天室麦位Anchor View刷新开关", bool, bool, false);
    }
}
