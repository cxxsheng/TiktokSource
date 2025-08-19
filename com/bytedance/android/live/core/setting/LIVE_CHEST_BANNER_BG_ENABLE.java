package com.bytedance.android.live.core.setting;

import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes.dex */
public final class LIVE_CHEST_BANNER_BG_ENABLE extends SSettingKey<Integer> {
    public static final LIVE_CHEST_BANNER_BG_ENABLE INSTANCE = new LIVE_CHEST_BANNER_BG_ENABLE();

    public LIVE_CHEST_BANNER_BG_ENABLE() {
        super("live_chest_banner_bg_enable", "chest 宝箱开关底色、banner显示开关", 0, 0);
    }
}
