package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class GUEST_BATTLE_UPGRADE_SWITCH extends SSettingKey<Boolean> {
    public static final GUEST_BATTLE_UPGRADE_SWITCH INSTANCE = new GUEST_BATTLE_UPGRADE_SWITCH();

    /* JADX WARN: Illegal instructions before constructor call */
    public GUEST_BATTLE_UPGRADE_SWITCH() {
        Boolean bool = Boolean.FALSE;
        super("live_guest_battle_upgrade_switch", "大作战争前三全量开关", bool, bool);
    }
}
