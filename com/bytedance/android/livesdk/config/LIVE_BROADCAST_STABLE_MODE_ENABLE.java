package com.bytedance.android.livesdk.config;

/* loaded from: classes25.dex */
public final class LIVE_BROADCAST_STABLE_MODE_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_BROADCAST_STABLE_MODE_ENABLE INSTANCE = new LIVE_BROADCAST_STABLE_MODE_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_BROADCAST_STABLE_MODE_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_broadcast_stable_mode_enable", "开播稳定模式", bool, bool);
    }
}
