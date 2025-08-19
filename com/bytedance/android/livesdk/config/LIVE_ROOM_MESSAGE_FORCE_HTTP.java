package com.bytedance.android.livesdk.config;

/* loaded from: classes27.dex */
public final class LIVE_ROOM_MESSAGE_FORCE_HTTP extends SSettingKey<Boolean> {
    public static final LIVE_ROOM_MESSAGE_FORCE_HTTP INSTANCE = new LIVE_ROOM_MESSAGE_FORCE_HTTP();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ROOM_MESSAGE_FORCE_HTTP() {
        Boolean bool = Boolean.FALSE;
        super("live_room_message_force_http", "直播消息强制使用http", bool, bool);
    }
}
