package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LIVE_TURN_ON_OPT_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_TURN_ON_OPT_ENABLE INSTANCE = new LIVE_TURN_ON_OPT_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_TURN_ON_OPT_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_turn_on_opt_enable", "开启RTC超时leave channel", bool, bool);
    }
}
