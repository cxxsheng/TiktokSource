package com.bytedance.android.livesdk.config;

/* loaded from: classes27.dex */
public final class LIVE_MESSAGE_START_BEFORE_ROOM_ENTER extends SSettingKey<Boolean> {
    public static final LIVE_MESSAGE_START_BEFORE_ROOM_ENTER INSTANCE = new LIVE_MESSAGE_START_BEFORE_ROOM_ENTER();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_MESSAGE_START_BEFORE_ROOM_ENTER() {
        Boolean bool = Boolean.FALSE;
        super("live_message_start_before_room_enter", "直播消息建连在进房之前", bool, bool);
    }
}
