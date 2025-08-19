package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_MEMORY_LEAK_FIX_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_MEMORY_LEAK_FIX_ENABLE INSTANCE = new LIVE_MEMORY_LEAK_FIX_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_MEMORY_LEAK_FIX_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_memory_leak_fix_enable", "多人场景内存泄漏开关", bool, bool);
    }
}
