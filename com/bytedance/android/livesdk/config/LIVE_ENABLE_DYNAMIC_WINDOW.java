package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_ENABLE_DYNAMIC_WINDOW extends SSettingKey<Boolean> {
    public static final LIVE_ENABLE_DYNAMIC_WINDOW INSTANCE = new LIVE_ENABLE_DYNAMIC_WINDOW();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ENABLE_DYNAMIC_WINDOW() {
        Boolean bool = Boolean.TRUE;
        super("live_enable_dynamic_window", "宫格模式是否显示动态麦位变化开关", bool, bool);
    }
}
