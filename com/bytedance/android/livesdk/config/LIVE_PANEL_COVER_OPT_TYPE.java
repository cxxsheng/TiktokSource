package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes23.dex */
public final class LIVE_PANEL_COVER_OPT_TYPE extends SettingKey<Integer> {
    public static final LIVE_PANEL_COVER_OPT_TYPE INSTANCE = new LIVE_PANEL_COVER_OPT_TYPE();

    public LIVE_PANEL_COVER_OPT_TYPE() {
        super("live_panel_cover_opt_type", "面板遮盖降级优化开关.0 - 无优化, 1 - 取消动画, 2 - alpha动画硬件加速", 0, 0);
    }
}
