package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_OPEN_PLATFORM_FIXED_HEIGHT_WINDOW extends SSettingKey<Boolean> {
    public static final LIVE_OPEN_PLATFORM_FIXED_HEIGHT_WINDOW INSTANCE = new LIVE_OPEN_PLATFORM_FIXED_HEIGHT_WINDOW();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_OPEN_PLATFORM_FIXED_HEIGHT_WINDOW() {
        Boolean bool = Boolean.TRUE;
        super("live_open_platform_fixed_height_window", "是否固定写死游戏面板的window高度", bool, bool);
    }
}
