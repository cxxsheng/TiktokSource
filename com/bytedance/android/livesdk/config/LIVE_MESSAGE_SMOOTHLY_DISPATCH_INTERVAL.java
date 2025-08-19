package com.bytedance.android.livesdk.config;

/* loaded from: classes27.dex */
public final class LIVE_MESSAGE_SMOOTHLY_DISPATCH_INTERVAL extends SSettingKey<Long> {
    public static final LIVE_MESSAGE_SMOOTHLY_DISPATCH_INTERVAL INSTANCE = new LIVE_MESSAGE_SMOOTHLY_DISPATCH_INTERVAL();

    public LIVE_MESSAGE_SMOOTHLY_DISPATCH_INTERVAL() {
        super("live_message_smoothly_dispatch_interval", "消息分发时延", 200L, 200L);
    }
}
