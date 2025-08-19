package com.bytedance.android.livesdk.config;

/* loaded from: classes.dex */
public final class LIVE_GUEST_BATTLE_SCORE_BIGGER extends SSettingKey<Boolean> {
    public static final LIVE_GUEST_BATTLE_SCORE_BIGGER INSTANCE = new LIVE_GUEST_BATTLE_SCORE_BIGGER();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_GUEST_BATTLE_SCORE_BIGGER() {
        Boolean bool = Boolean.TRUE;
        super("live_guestbattle_score_bigger", "嘉宾作战score过滤开关", bool, bool);
    }
}
