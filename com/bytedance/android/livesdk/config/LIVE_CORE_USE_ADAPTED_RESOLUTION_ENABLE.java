package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_CORE_USE_ADAPTED_RESOLUTION_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_CORE_USE_ADAPTED_RESOLUTION_ENABLE INSTANCE = new LIVE_CORE_USE_ADAPTED_RESOLUTION_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_CORE_USE_ADAPTED_RESOLUTION_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_core_opt_use_adapted_resolution", "LiveCore是否设置setBgPushWithAdaptedResolution", bool, bool);
    }
}
