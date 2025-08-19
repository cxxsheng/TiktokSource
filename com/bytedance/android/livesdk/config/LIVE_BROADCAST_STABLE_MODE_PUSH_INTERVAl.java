package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_BROADCAST_STABLE_MODE_PUSH_INTERVAl extends SSettingKey<Long> {
    public static final LIVE_BROADCAST_STABLE_MODE_PUSH_INTERVAl INSTANCE = new LIVE_BROADCAST_STABLE_MODE_PUSH_INTERVAl();

    public LIVE_BROADCAST_STABLE_MODE_PUSH_INTERVAl() {
        super("live_broadcast_stable_mode_push_interval", "开播稳定模式push弹窗出现的最短开播时间(S)", 120L, 120L);
    }
}
