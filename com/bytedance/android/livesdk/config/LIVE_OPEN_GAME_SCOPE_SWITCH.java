package com.bytedance.android.livesdk.config;

/* loaded from: classes.dex */
public final class LIVE_OPEN_GAME_SCOPE_SWITCH extends SSettingKey<Boolean> {
    public static final LIVE_OPEN_GAME_SCOPE_SWITCH INSTANCE = new LIVE_OPEN_GAME_SCOPE_SWITCH();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_OPEN_GAME_SCOPE_SWITCH() {
        Boolean bool = Boolean.TRUE;
        super("live_open_game_scope_switch", "是否打开客户单 scope 校验", bool, bool);
    }
}
