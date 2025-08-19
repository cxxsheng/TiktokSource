package com.bytedance.android.livesdk.config;

/* loaded from: classes16.dex */
public final class LIVE_SESSION_LOG2 extends SSettingKey<Boolean> {
    public static final LIVE_SESSION_LOG2 INSTANCE = new LIVE_SESSION_LOG2();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_SESSION_LOG2() {
        Boolean bool = Boolean.TRUE;
        super("live_session_log2", "行为分析埋点二期", bool, bool);
    }
}
