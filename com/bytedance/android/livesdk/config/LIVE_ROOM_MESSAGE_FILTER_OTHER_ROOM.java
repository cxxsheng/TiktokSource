package com.bytedance.android.livesdk.config;

/* loaded from: classes27.dex */
public final class LIVE_ROOM_MESSAGE_FILTER_OTHER_ROOM extends SSettingKey<Boolean> {
    public static final LIVE_ROOM_MESSAGE_FILTER_OTHER_ROOM INSTANCE = new LIVE_ROOM_MESSAGE_FILTER_OTHER_ROOM();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ROOM_MESSAGE_FILTER_OTHER_ROOM() {
        Boolean bool = Boolean.TRUE;
        super("live_room_message_filter_other_room", "直播间消息过滤其他房间消息", bool, bool);
    }
}
