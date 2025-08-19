package com.bytedance.android.livesdk.config;

/* loaded from: classes34.dex */
public final class LIVE_ANCHOR_APM_MONITOR_V2 extends SSettingKey<Boolean> {
    public static final LIVE_ANCHOR_APM_MONITOR_V2 INSTANCE = new LIVE_ANCHOR_APM_MONITOR_V2();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ANCHOR_APM_MONITOR_V2() {
        Boolean bool = Boolean.TRUE;
        super("enable_anchor_perf_remind", "主播侧新版性能组件", bool, bool);
    }
}
