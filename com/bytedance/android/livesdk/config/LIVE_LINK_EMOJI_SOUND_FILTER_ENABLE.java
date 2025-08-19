package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_LINK_EMOJI_SOUND_FILTER_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_LINK_EMOJI_SOUND_FILTER_ENABLE INSTANCE = new LIVE_LINK_EMOJI_SOUND_FILTER_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_LINK_EMOJI_SOUND_FILTER_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_link_emoji_sound_filter_enable", "观众连麦表情声音filter逻辑", bool, bool);
    }
}
