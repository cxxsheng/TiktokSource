package com.bytedance.android.livesdk.config;

/* loaded from: classes16.dex */
public final class LIVE_SESSION_LOG extends SSettingKey<Boolean> {
    public static final LIVE_SESSION_LOG INSTANCE = new LIVE_SESSION_LOG();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_SESSION_LOG() {
        Boolean bool = Boolean.TRUE;
        super("live_session_log", "行为分析埋点", bool, bool);
    }
}
