package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_END_PAGE_SECURITY_LOG_FIX extends SSettingKey<Boolean> {
    public static final LIVE_END_PAGE_SECURITY_LOG_FIX INSTANCE = new LIVE_END_PAGE_SECURITY_LOG_FIX();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_END_PAGE_SECURITY_LOG_FIX() {
        Boolean bool = Boolean.TRUE;
        super("live_end_page_security_log_fix", "关播页曝光埋点修正", bool, bool, false);
    }
}
