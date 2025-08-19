package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_CORE_SET_LISTENER_OPT_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_CORE_SET_LISTENER_OPT_ENABLE INSTANCE = new LIVE_CORE_SET_LISTENER_OPT_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_CORE_SET_LISTENER_OPT_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_core_set_listener_opt_enable", "LiveCore设置listener优化开关", bool, bool);
    }
}
