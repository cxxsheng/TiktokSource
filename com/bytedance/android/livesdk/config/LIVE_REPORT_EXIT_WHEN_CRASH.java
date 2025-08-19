package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_REPORT_EXIT_WHEN_CRASH extends SSettingKey<Boolean> {
    public static final LIVE_REPORT_EXIT_WHEN_CRASH INSTANCE = new LIVE_REPORT_EXIT_WHEN_CRASH();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_REPORT_EXIT_WHEN_CRASH() {
        Boolean bool = Boolean.FALSE;
        super("live_report_crash_when_crash", "crash时上报退房信息", bool, bool, true);
    }
}
