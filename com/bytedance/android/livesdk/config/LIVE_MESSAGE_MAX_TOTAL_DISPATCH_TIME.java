package com.bytedance.android.livesdk.config;

/* loaded from: classes27.dex */
public final class LIVE_MESSAGE_MAX_TOTAL_DISPATCH_TIME extends SSettingKey<Long> {
    public static final LIVE_MESSAGE_MAX_TOTAL_DISPATCH_TIME INSTANCE = new LIVE_MESSAGE_MAX_TOTAL_DISPATCH_TIME();

    public LIVE_MESSAGE_MAX_TOTAL_DISPATCH_TIME() {
        super("live_message_max_total_dispatch_time", "消息分发最大可用时间", 1200L, 1200L);
    }
}
