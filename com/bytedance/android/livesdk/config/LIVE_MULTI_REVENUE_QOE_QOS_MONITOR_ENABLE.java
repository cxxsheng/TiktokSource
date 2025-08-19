package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_MULTI_REVENUE_QOE_QOS_MONITOR_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_MULTI_REVENUE_QOE_QOS_MONITOR_ENABLE INSTANCE = new LIVE_MULTI_REVENUE_QOE_QOS_MONITOR_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_MULTI_REVENUE_QOE_QOS_MONITOR_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_multi_revenue_qoe_qos_monitor_enable", "多人营收QoE/QoS指标埋点上报开关", bool, bool);
    }
}
