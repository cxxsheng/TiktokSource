package com.bytedance.android.livesdk.config;

/* loaded from: classes23.dex */
public final class LIVE_CHAT_CHANNEL_CONFIG_MESSAGE_UPDATE_INTERVAL extends SSettingKey<Long> {
    public static final LIVE_CHAT_CHANNEL_CONFIG_MESSAGE_UPDATE_INTERVAL INSTANCE = new LIVE_CHAT_CHANNEL_CONFIG_MESSAGE_UPDATE_INTERVAL();

    public LIVE_CHAT_CHANNEL_CONFIG_MESSAGE_UPDATE_INTERVAL() {
        super("live_chat_channel_config_message_update_interval", "好友频道配置-消息刷新间隔", 500L, 500L);
    }
}
