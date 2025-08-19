package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes23.dex */
public final class LIVE_PRIVACY_ROOM_UID_LOG_PREFIX extends SettingKey<String> {
    public static final LIVE_PRIVACY_ROOM_UID_LOG_PREFIX INSTANCE = new LIVE_PRIVACY_ROOM_UID_LOG_PREFIX();

    public LIVE_PRIVACY_ROOM_UID_LOG_PREFIX() {
        super("live_privacy_room_uid_log_prefix", "隐私直播间上报uid埋点前缀", "webcast_");
    }
}
