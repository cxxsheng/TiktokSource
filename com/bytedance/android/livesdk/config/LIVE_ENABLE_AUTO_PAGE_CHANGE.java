package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_ENABLE_AUTO_PAGE_CHANGE extends SSettingKey<Boolean> {
    public static final LIVE_ENABLE_AUTO_PAGE_CHANGE INSTANCE = new LIVE_ENABLE_AUTO_PAGE_CHANGE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ENABLE_AUTO_PAGE_CHANGE() {
        Boolean bool = Boolean.FALSE;
        super("live_enable_auto_page_change", "进房失败后是否自动切换到下一页", bool, bool);
    }
}
