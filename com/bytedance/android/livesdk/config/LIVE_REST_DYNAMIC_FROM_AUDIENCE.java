package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LIVE_REST_DYNAMIC_FROM_AUDIENCE extends SSettingKey<Boolean> {
    public static final LIVE_REST_DYNAMIC_FROM_AUDIENCE INSTANCE = new LIVE_REST_DYNAMIC_FROM_AUDIENCE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_REST_DYNAMIC_FROM_AUDIENCE() {
        Boolean bool = Boolean.TRUE;
        super("live_reset_dynamic_from_audience", "在LinkMultiControlWidget中重置dynamicFromAudience", bool, bool, true);
    }
}
