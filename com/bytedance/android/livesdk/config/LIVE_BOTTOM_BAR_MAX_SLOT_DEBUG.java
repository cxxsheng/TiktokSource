package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes23.dex */
public final class LIVE_BOTTOM_BAR_MAX_SLOT_DEBUG extends SettingKey<Integer> {
    public static final LIVE_BOTTOM_BAR_MAX_SLOT_DEBUG INSTANCE = new LIVE_BOTTOM_BAR_MAX_SLOT_DEBUG();

    public LIVE_BOTTOM_BAR_MAX_SLOT_DEBUG() {
        super("live_bottom_bar_max_slot_debug", -1, "底bar按钮数量本地修改开关");
    }
}
