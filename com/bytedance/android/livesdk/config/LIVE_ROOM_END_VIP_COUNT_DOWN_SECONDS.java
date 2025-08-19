package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes23.dex */
public final class LIVE_ROOM_END_VIP_COUNT_DOWN_SECONDS extends SettingKey<Long> {
    public static final LIVE_ROOM_END_VIP_COUNT_DOWN_SECONDS INSTANCE = new LIVE_ROOM_END_VIP_COUNT_DOWN_SECONDS();

    public LIVE_ROOM_END_VIP_COUNT_DOWN_SECONDS() {
        super("live_room_end_vip_count_down_seconds", "直播间结束后会员跳转新直播间倒计时", 5L, 5L, false);
    }
}
