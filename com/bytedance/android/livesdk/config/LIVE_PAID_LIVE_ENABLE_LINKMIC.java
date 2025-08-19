package com.bytedance.android.livesdk.config;

/* loaded from: classes34.dex */
public final class LIVE_PAID_LIVE_ENABLE_LINKMIC extends SSettingKey<Boolean> {
    public static final LIVE_PAID_LIVE_ENABLE_LINKMIC INSTANCE = new LIVE_PAID_LIVE_ENABLE_LINKMIC();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_PAID_LIVE_ENABLE_LINKMIC() {
        Boolean bool = Boolean.TRUE;
        super("live_paid_live_enable_linkmic", "付费直播间支持用户连线能力", bool, bool);
    }
}
