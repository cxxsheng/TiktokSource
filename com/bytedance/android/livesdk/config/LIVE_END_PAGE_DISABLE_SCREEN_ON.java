package com.bytedance.android.livesdk.config;

/* loaded from: classes23.dex */
public final class LIVE_END_PAGE_DISABLE_SCREEN_ON extends SSettingKey<Boolean> {
    public static final LIVE_END_PAGE_DISABLE_SCREEN_ON INSTANCE = new LIVE_END_PAGE_DISABLE_SCREEN_ON();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_END_PAGE_DISABLE_SCREEN_ON() {
        Boolean bool = Boolean.TRUE;
        super("live_end_page_disable_screen_on", "结束页取消屏幕常亮", bool, bool);
    }
}
