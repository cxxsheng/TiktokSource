package com.bytedance.android.livesdk.config;

/* loaded from: classes27.dex */
public final class LIVE_MESSAGE_CUSTOM_DISPATCH_LIMIT_DURATION extends SSettingKey<Integer> {
    public static final LIVE_MESSAGE_CUSTOM_DISPATCH_LIMIT_DURATION INSTANCE = new LIVE_MESSAGE_CUSTOM_DISPATCH_LIMIT_DURATION();

    public LIVE_MESSAGE_CUSTOM_DISPATCH_LIMIT_DURATION() {
        super("live_message_custom_dispatch_limit_duration", "直播间消息分发限制执行时长(<=0视为不限制)", -1, 16);
    }
}
