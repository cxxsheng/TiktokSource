package com.bytedance.android.livesdk.config;

/* loaded from: classes.dex */
public final class LIVE_KTV_LEAK_FIX extends SSettingKey<Boolean> {
    public static final LIVE_KTV_LEAK_FIX INSTANCE = new LIVE_KTV_LEAK_FIX();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_KTV_LEAK_FIX() {
        Boolean bool = Boolean.TRUE;
        super("live_ktv_leak_fix", "内存泄露修复", bool, bool);
    }
}
