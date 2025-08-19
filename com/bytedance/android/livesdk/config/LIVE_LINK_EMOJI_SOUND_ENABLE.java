package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_LINK_EMOJI_SOUND_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_LINK_EMOJI_SOUND_ENABLE INSTANCE = new LIVE_LINK_EMOJI_SOUND_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_LINK_EMOJI_SOUND_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_enable_emoji_sound", "观众连麦表情声音", bool, bool);
    }
}
