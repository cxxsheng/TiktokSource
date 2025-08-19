package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_MULTI_REVENUE_GIFT_MONITOR_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_MULTI_REVENUE_GIFT_MONITOR_ENABLE INSTANCE = new LIVE_MULTI_REVENUE_GIFT_MONITOR_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_MULTI_REVENUE_GIFT_MONITOR_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_multi_revenue_gift_monitor_enable", "多人营收礼物指标埋点上报开关", bool, bool);
    }
}
