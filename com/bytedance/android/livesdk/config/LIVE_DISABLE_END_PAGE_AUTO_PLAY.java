package com.bytedance.android.livesdk.config;

/* loaded from: classes16.dex */
public final class LIVE_DISABLE_END_PAGE_AUTO_PLAY extends SSettingKey<Boolean> {
    public static final LIVE_DISABLE_END_PAGE_AUTO_PLAY INSTANCE = new LIVE_DISABLE_END_PAGE_AUTO_PLAY();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_DISABLE_END_PAGE_AUTO_PLAY() {
        Boolean bool = Boolean.FALSE;
        super("live_disable_end_page_auto_play", "火山直播结束页不再倒计时跳转下一个直播间", bool, bool);
    }
}
