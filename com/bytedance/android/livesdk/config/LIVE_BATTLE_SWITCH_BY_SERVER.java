package com.bytedance.android.livesdk.config;

/* loaded from: classes.dex */
public final class LIVE_BATTLE_SWITCH_BY_SERVER extends SSettingKey<Boolean> {
    public static final LIVE_BATTLE_SWITCH_BY_SERVER INSTANCE = new LIVE_BATTLE_SWITCH_BY_SERVER();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_BATTLE_SWITCH_BY_SERVER() {
        Boolean bool = Boolean.TRUE;
        super("live_guest_battle_switch_scene_byself", "挑战玩法是否要服务端来switch_scene", bool, bool);
    }
}
