package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes45.dex */
public final class LIVE_TALK_ROOM_SUPPORT_ROOM_DATA_SYNC_TIMEOUT_MS extends SettingKey<Long> {
    public static final LIVE_TALK_ROOM_SUPPORT_ROOM_DATA_SYNC_TIMEOUT_MS INSTANCE = new LIVE_TALK_ROOM_SUPPORT_ROOM_DATA_SYNC_TIMEOUT_MS();

    public LIVE_TALK_ROOM_SUPPORT_ROOM_DATA_SYNC_TIMEOUT_MS() {
        super("live_talk_room_support_room_data_sync_timeout_ms", "聊天室使用本地数据同步麦位列表等待超时时间(毫秒)", 1000L, 1000L);
    }
}
