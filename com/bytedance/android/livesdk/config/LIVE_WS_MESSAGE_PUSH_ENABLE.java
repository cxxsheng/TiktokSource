package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_WS_MESSAGE_PUSH_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_WS_MESSAGE_PUSH_ENABLE INSTANCE = new LIVE_WS_MESSAGE_PUSH_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_WS_MESSAGE_PUSH_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_ws_message_push_enable", "房间消息是否支持长连接", bool, bool);
    }
}
