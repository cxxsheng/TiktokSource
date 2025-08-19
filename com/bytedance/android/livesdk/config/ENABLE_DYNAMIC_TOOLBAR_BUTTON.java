package com.bytedance.android.livesdk.config;

/* loaded from: classes34.dex */
public final class ENABLE_DYNAMIC_TOOLBAR_BUTTON extends SSettingKey<Boolean> {
    public static final ENABLE_DYNAMIC_TOOLBAR_BUTTON INSTANCE = new ENABLE_DYNAMIC_TOOLBAR_BUTTON();

    /* JADX WARN: Illegal instructions before constructor call */
    public ENABLE_DYNAMIC_TOOLBAR_BUTTON() {
        Boolean bool = Boolean.TRUE;
        super("live_enable_dynamic_toolbar_button", "支持动态工具栏按钮（风险控制用，待删除）", bool, bool);
    }
}
