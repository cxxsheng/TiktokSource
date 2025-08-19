package com.bytedance.android.live.core.setting;

import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes.dex */
public final class LIVE_CHEST_GUIDE_PANEL_SHOW_VERSION extends SSettingKey<String> {
    public static final LIVE_CHEST_GUIDE_PANEL_SHOW_VERSION INSTANCE = new LIVE_CHEST_GUIDE_PANEL_SHOW_VERSION();

    public LIVE_CHEST_GUIDE_PANEL_SHOW_VERSION() {
        super("live_chest_guide_page_show_cur_version", "chest宝箱引导页二次触达版本号", "", "", false);
    }
}
