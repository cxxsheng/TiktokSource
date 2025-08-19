package com.bytedance.android.livesdk.config;

/* loaded from: classes23.dex */
public final class LIVE_UNIFY_HOST_WS_MESSAGE_PUSH_ENABLE extends SSettingKey<Integer> {
    public static final LIVE_UNIFY_HOST_WS_MESSAGE_PUSH_ENABLE INSTANCE = new LIVE_UNIFY_HOST_WS_MESSAGE_PUSH_ENABLE();

    public LIVE_UNIFY_HOST_WS_MESSAGE_PUSH_ENABLE() {
        super("live_unify_host_ws_message_push_enable", "统一通道是否支持宿主长连接", 1, 1);
    }
}
