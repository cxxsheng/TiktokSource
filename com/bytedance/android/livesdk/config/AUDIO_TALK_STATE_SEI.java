package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class AUDIO_TALK_STATE_SEI extends SSettingKey<Boolean> {
    public static final AUDIO_TALK_STATE_SEI INSTANCE = new AUDIO_TALK_STATE_SEI();

    /* JADX WARN: Illegal instructions before constructor call */
    public AUDIO_TALK_STATE_SEI() {
        Boolean bool = Boolean.TRUE;
        super("live_interact_multi_speaking_type_sei", "sei中是否携带说话音量状态", bool, bool);
    }
}
