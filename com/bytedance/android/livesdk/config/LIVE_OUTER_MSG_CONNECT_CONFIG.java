package com.bytedance.android.livesdk.config;

/* loaded from: classes25.dex */
public final class LIVE_OUTER_MSG_CONNECT_CONFIG extends SSettingKey<LiveOuterMsgConnectConfig> {
    public static final LIVE_OUTER_MSG_CONNECT_CONFIG INSTANCE = new LIVE_OUTER_MSG_CONNECT_CONFIG();

    public LIVE_OUTER_MSG_CONNECT_CONFIG() {
        super("live_outer_msg_connect_config", "直播间外预览场景是否支持消息通道", new LiveOuterMsgConnectConfig(), new LiveOuterMsgConnectConfig());
    }
}
