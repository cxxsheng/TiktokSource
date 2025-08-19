package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdkapi.model.LiveRoomAPMConfig;

/* loaded from: classes16.dex */
public final class LIVE_ROOM_APM_SETTING_CONFIG extends SSettingKey<LiveRoomAPMConfig> {
    public static final LIVE_ROOM_APM_SETTING_CONFIG INSTANCE = new LIVE_ROOM_APM_SETTING_CONFIG();

    public LIVE_ROOM_APM_SETTING_CONFIG() {
        super("live_room_apm_setting_config", "直播间诊断APM", new LiveRoomAPMConfig(), new LiveRoomAPMConfig());
    }
}
