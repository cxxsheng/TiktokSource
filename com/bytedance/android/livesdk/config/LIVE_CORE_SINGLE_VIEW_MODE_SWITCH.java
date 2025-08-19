package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_CORE_SINGLE_VIEW_MODE_SWITCH extends SSettingKey<Boolean> {
    public static final LIVE_CORE_SINGLE_VIEW_MODE_SWITCH INSTANCE = new LIVE_CORE_SINGLE_VIEW_MODE_SWITCH();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_CORE_SINGLE_VIEW_MODE_SWITCH() {
        Boolean bool = Boolean.TRUE;
        super("live_core_single_view_mode_switch", "RTC是否开启单View模式", bool, bool);
    }
}
