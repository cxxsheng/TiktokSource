package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_ROOM_CHANNEL_WS_MESSAGE_PUSH_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_ROOM_CHANNEL_WS_MESSAGE_PUSH_ENABLE INSTANCE = new LIVE_ROOM_CHANNEL_WS_MESSAGE_PUSH_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ROOM_CHANNEL_WS_MESSAGE_PUSH_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_room_channel_ws_message_push_enable", "房间频道消息是否支持长连接", bool, bool);
    }
}
