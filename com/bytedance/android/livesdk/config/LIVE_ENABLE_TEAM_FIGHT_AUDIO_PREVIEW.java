package com.bytedance.android.livesdk.config;

/* loaded from: classes.dex */
public final class LIVE_ENABLE_TEAM_FIGHT_AUDIO_PREVIEW extends SSettingKey<Boolean> {
    public static final LIVE_ENABLE_TEAM_FIGHT_AUDIO_PREVIEW INSTANCE = new LIVE_ENABLE_TEAM_FIGHT_AUDIO_PREVIEW();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ENABLE_TEAM_FIGHT_AUDIO_PREVIEW() {
        Boolean bool = Boolean.TRUE;
        super("live_enable_team_fight_audio_preview", "语音团战预览流开关支持", bool, bool);
    }
}
