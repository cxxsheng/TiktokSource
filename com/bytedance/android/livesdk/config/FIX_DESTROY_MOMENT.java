package com.bytedance.android.livesdk.config;

/* loaded from: classes23.dex */
public final class FIX_DESTROY_MOMENT extends SSettingKey<Boolean> {
    public static final FIX_DESTROY_MOMENT INSTANCE = new FIX_DESTROY_MOMENT();

    /* JADX WARN: Illegal instructions before constructor call */
    public FIX_DESTROY_MOMENT() {
        Boolean bool = Boolean.TRUE;
        super("fix_destroy_moment", "调整destroy时机", bool, bool, true);
    }
}
