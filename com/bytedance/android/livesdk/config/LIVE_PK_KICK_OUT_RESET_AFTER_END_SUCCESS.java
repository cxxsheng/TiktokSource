package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LIVE_PK_KICK_OUT_RESET_AFTER_END_SUCCESS extends SSettingKey<Boolean> {
    public static final LIVE_PK_KICK_OUT_RESET_AFTER_END_SUCCESS INSTANCE = new LIVE_PK_KICK_OUT_RESET_AFTER_END_SUCCESS();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_PK_KICK_OUT_RESET_AFTER_END_SUCCESS() {
        Boolean bool = Boolean.TRUE;
        super("live_pk_kick_out_reset_after_end_success", "浮窗布局下Pk踢人在onEndSuccess中提前reset", bool, bool);
    }
}
