package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LINK_VOICE_SELF_PREVIEW_ENABLE extends SSettingKey<Boolean> {
    public static final LINK_VOICE_SELF_PREVIEW_ENABLE INSTANCE = new LINK_VOICE_SELF_PREVIEW_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LINK_VOICE_SELF_PREVIEW_ENABLE() {
        Boolean bool = Boolean.FALSE;
        super("live_interact_self_guide_enable", "语音聊天室麦位自见开关", bool, bool);
    }
}
