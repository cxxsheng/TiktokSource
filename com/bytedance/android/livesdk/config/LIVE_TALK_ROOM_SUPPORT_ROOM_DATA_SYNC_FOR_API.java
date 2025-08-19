package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_TALK_ROOM_SUPPORT_ROOM_DATA_SYNC_FOR_API extends SettingKey<Boolean> {
    public static final LIVE_TALK_ROOM_SUPPORT_ROOM_DATA_SYNC_FOR_API INSTANCE = new LIVE_TALK_ROOM_SUPPORT_ROOM_DATA_SYNC_FOR_API();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_TALK_ROOM_SUPPORT_ROOM_DATA_SYNC_FOR_API() {
        Boolean bool = Boolean.FALSE;
        super("live_talk_room_support_room_data_sync_for_api", "聊天室api是否使用本地数据同步麦位列表", bool, bool);
    }
}
