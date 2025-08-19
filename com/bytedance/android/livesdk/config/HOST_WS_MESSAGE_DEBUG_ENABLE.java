package com.bytedance.android.livesdk.config;

/* loaded from: classes25.dex */
public final class HOST_WS_MESSAGE_DEBUG_ENABLE extends SSettingKey<Boolean> {
    public static final HOST_WS_MESSAGE_DEBUG_ENABLE INSTANCE = new HOST_WS_MESSAGE_DEBUG_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public HOST_WS_MESSAGE_DEBUG_ENABLE() {
        Boolean bool = Boolean.FALSE;
        super("host_ws_message_debug_enable", "消息宿主长连调试开关", bool, bool);
    }
}
