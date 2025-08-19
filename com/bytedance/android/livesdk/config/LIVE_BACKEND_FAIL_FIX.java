package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_BACKEND_FAIL_FIX extends SSettingKey<Boolean> {
    public static final LIVE_BACKEND_FAIL_FIX INSTANCE = new LIVE_BACKEND_FAIL_FIX();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_BACKEND_FAIL_FIX() {
        Boolean bool = Boolean.TRUE;
        super("live_backend_fail_fix", "backend数据异常处理", bool, bool);
    }
}
