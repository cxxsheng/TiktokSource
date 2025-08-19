package com.bytedance.android.livesdk.config;

/* loaded from: classes16.dex */
public final class LIVE_BACKEND_FIX extends SSettingKey<Boolean> {
    public static final LIVE_BACKEND_FIX INSTANCE = new LIVE_BACKEND_FIX();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_BACKEND_FIX() {
        Boolean bool = Boolean.TRUE;
        super("live_backend_fix", "backend数据错位修复", bool, bool);
    }
}
