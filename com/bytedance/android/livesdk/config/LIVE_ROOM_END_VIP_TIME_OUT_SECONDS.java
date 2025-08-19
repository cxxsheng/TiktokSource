package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes23.dex */
public final class LIVE_ROOM_END_VIP_TIME_OUT_SECONDS extends SettingKey<Long> {
    public static final LIVE_ROOM_END_VIP_TIME_OUT_SECONDS INSTANCE = new LIVE_ROOM_END_VIP_TIME_OUT_SECONDS();

    public LIVE_ROOM_END_VIP_TIME_OUT_SECONDS() {
        super("live_room_end_vip_time_out_seconds", "直播间结束后会员超时", 30L, 30L, false);
    }
}
