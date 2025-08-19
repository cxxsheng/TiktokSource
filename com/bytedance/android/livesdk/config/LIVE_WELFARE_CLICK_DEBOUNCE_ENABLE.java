package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_WELFARE_CLICK_DEBOUNCE_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_WELFARE_CLICK_DEBOUNCE_ENABLE INSTANCE = new LIVE_WELFARE_CLICK_DEBOUNCE_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_WELFARE_CLICK_DEBOUNCE_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_welfare_click_debounce_enable", "公益卡片点击debounce优化", bool, bool);
    }
}
