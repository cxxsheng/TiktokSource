package com.bytedance.android.livesdk.config;

/* loaded from: classes16.dex */
public final class LIVE_PRE_ENTER_ROOM_LOGIC_OPT extends SSettingKey<Boolean> {
    public static final LIVE_PRE_ENTER_ROOM_LOGIC_OPT INSTANCE = new LIVE_PRE_ENTER_ROOM_LOGIC_OPT();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_PRE_ENTER_ROOM_LOGIC_OPT() {
        Boolean bool = Boolean.TRUE;
        super("live_pre_enter_room_logic_opt", "预进房逻辑优化", bool, bool, "true:支持逻辑优化", "false:不支持逻辑优化");
    }
}
