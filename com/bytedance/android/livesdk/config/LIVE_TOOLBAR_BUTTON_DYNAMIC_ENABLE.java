package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes34.dex */
public final class LIVE_TOOLBAR_BUTTON_DYNAMIC_ENABLE extends SettingKey<Boolean> {
    public static final LIVE_TOOLBAR_BUTTON_DYNAMIC_ENABLE INSTANCE = new LIVE_TOOLBAR_BUTTON_DYNAMIC_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_TOOLBAR_BUTTON_DYNAMIC_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_toolbar_button_dynamic_enable", "toolBar button 入口PK、连线使用 Room 信息", bool, bool, true);
    }
}
