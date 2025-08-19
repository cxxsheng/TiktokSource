package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_BIG_EVENT_ENABLE_LOCAl extends SSettingKey<Boolean> {
    public static final LIVE_BIG_EVENT_ENABLE_LOCAl INSTANCE = new LIVE_BIG_EVENT_ENABLE_LOCAl();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_BIG_EVENT_ENABLE_LOCAl() {
        Boolean bool = Boolean.TRUE;
        super("live_big_event_enable_local", "重保事件本地开关", bool, bool);
    }
}
