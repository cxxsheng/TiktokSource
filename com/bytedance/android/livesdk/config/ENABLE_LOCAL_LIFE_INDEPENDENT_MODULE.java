package com.bytedance.android.livesdk.config;

/* loaded from: classes34.dex */
public final class ENABLE_LOCAL_LIFE_INDEPENDENT_MODULE extends SSettingKey<Boolean> {
    public static final ENABLE_LOCAL_LIFE_INDEPENDENT_MODULE INSTANCE = new ENABLE_LOCAL_LIFE_INDEPENDENT_MODULE();

    /* JADX WARN: Illegal instructions before constructor call */
    public ENABLE_LOCAL_LIFE_INDEPENDENT_MODULE() {
        Boolean bool = Boolean.TRUE;
        super("enable_local_life_independent_module", "开启独立组件能力", bool, bool);
    }
}
