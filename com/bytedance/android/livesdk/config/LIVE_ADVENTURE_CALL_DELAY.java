package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LIVE_ADVENTURE_CALL_DELAY extends SSettingKey<Long> {
    public static final LIVE_ADVENTURE_CALL_DELAY INSTANCE = new LIVE_ADVENTURE_CALL_DELAY();

    public LIVE_ADVENTURE_CALL_DELAY() {
        super("live_adventure_call_delay", "奇遇通话延迟进房时间", 1000L, 1000L);
    }
}
