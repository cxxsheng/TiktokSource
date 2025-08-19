package com.bytedance.android.livesdk.config;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* loaded from: classes23.dex */
public final class LIVE_CHAT_CHANNEL_CONFIG_MESSAGE_MAX_SIZE extends SSettingKey<Integer> {
    public static final LIVE_CHAT_CHANNEL_CONFIG_MESSAGE_MAX_SIZE INSTANCE = new LIVE_CHAT_CHANNEL_CONFIG_MESSAGE_MAX_SIZE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_CHAT_CHANNEL_CONFIG_MESSAGE_MAX_SIZE() {
        Integer numValueOf = Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT);
        super("live_chat_channel_config_message_max_size", "好友频道配置-消息展示最大值", numValueOf, numValueOf);
    }
}
