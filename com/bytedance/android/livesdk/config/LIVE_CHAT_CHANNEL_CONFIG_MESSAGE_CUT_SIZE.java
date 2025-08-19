package com.bytedance.android.livesdk.config;

/* loaded from: classes23.dex */
public final class LIVE_CHAT_CHANNEL_CONFIG_MESSAGE_CUT_SIZE extends SSettingKey<Integer> {
    public static final LIVE_CHAT_CHANNEL_CONFIG_MESSAGE_CUT_SIZE INSTANCE = new LIVE_CHAT_CHANNEL_CONFIG_MESSAGE_CUT_SIZE();

    public LIVE_CHAT_CHANNEL_CONFIG_MESSAGE_CUT_SIZE() {
        super("live_chat_channel_config_message_cut_size", "好友频道配置-消息展示删减量", 70, 70);
    }
}
