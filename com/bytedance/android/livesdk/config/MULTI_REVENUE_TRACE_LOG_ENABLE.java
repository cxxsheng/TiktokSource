package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class MULTI_REVENUE_TRACE_LOG_ENABLE extends SettingKey<Boolean> {
    public static final MULTI_REVENUE_TRACE_LOG_ENABLE INSTANCE = new MULTI_REVENUE_TRACE_LOG_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public MULTI_REVENUE_TRACE_LOG_ENABLE() {
        Boolean bool = Boolean.FALSE;
        super("multi_revenue_trace_log_enable", "多人营收端监控接入Trace", bool, bool);
    }
}
