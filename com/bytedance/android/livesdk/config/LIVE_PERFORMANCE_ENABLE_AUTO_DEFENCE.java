package com.bytedance.android.livesdk.config;

/* loaded from: classes25.dex */
public final class LIVE_PERFORMANCE_ENABLE_AUTO_DEFENCE extends SSettingKey<Boolean> {
    public static final LIVE_PERFORMANCE_ENABLE_AUTO_DEFENCE INSTANCE = new LIVE_PERFORMANCE_ENABLE_AUTO_DEFENCE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_PERFORMANCE_ENABLE_AUTO_DEFENCE() {
        Boolean bool = Boolean.FALSE;
        super("live_performance_enable_auto_defence", "开启自动防劣化开关", bool, bool);
    }
}
