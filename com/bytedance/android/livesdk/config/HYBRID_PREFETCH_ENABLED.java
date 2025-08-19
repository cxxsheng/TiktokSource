package com.bytedance.android.livesdk.config;

/* loaded from: classes.dex */
public final class HYBRID_PREFETCH_ENABLED extends SSettingKey<Boolean> {
    public static final HYBRID_PREFETCH_ENABLED INSTANCE = new HYBRID_PREFETCH_ENABLED();

    /* JADX WARN: Illegal instructions before constructor call */
    public HYBRID_PREFETCH_ENABLED() {
        Boolean bool = Boolean.TRUE;
        super("hybrid_prefetch_enabled", "Prefetch 开关", bool, bool);
    }
}
