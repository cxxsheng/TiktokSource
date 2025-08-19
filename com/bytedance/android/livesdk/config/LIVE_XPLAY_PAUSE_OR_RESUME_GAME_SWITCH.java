package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_XPLAY_PAUSE_OR_RESUME_GAME_SWITCH extends SSettingKey<Boolean> {
    public static final LIVE_XPLAY_PAUSE_OR_RESUME_GAME_SWITCH INSTANCE = new LIVE_XPLAY_PAUSE_OR_RESUME_GAME_SWITCH();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_XPLAY_PAUSE_OR_RESUME_GAME_SWITCH() {
        Boolean bool = Boolean.TRUE;
        super("live_xplay_pause_or_resume_game_switch", "主播退后台是否调用 pauseGame 开关", bool, bool);
    }
}
