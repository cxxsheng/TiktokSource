package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes45.dex */
public final class LIVE_INTERACT_XPLAY_FIRST_PRIORITY_GUEST_UPDATE_GAP_TIME extends SettingKey<Long> {
    public static final LIVE_INTERACT_XPLAY_FIRST_PRIORITY_GUEST_UPDATE_GAP_TIME INSTANCE = new LIVE_INTERACT_XPLAY_FIRST_PRIORITY_GUEST_UPDATE_GAP_TIME();

    public LIVE_INTERACT_XPLAY_FIRST_PRIORITY_GUEST_UPDATE_GAP_TIME() {
        super("live_interact_xplay_first_priority_guest_update_gap_time", "多人场景弹幕玩法布局麦位缩起状态下的麦位优先级更新冷却时间", 2000L, 2000L);
    }
}
