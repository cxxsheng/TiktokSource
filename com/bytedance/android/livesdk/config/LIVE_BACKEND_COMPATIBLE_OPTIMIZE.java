package com.bytedance.android.livesdk.config;

/* loaded from: classes16.dex */
public final class LIVE_BACKEND_COMPATIBLE_OPTIMIZE extends SSettingKey<Boolean> {
    public static final LIVE_BACKEND_COMPATIBLE_OPTIMIZE INSTANCE = new LIVE_BACKEND_COMPATIBLE_OPTIMIZE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_BACKEND_COMPATIBLE_OPTIMIZE() {
        Boolean bool = Boolean.FALSE;
        super("live_backend_compatible_optimize", "backend所有业务兼容接入+分段优化", bool, bool, true);
    }
}
