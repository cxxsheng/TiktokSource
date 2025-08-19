package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LIVE_QUICK_INTERACT_MAX_QUEUE extends SSettingKey<Integer> {
    public static final LIVE_QUICK_INTERACT_MAX_QUEUE INSTANCE = new LIVE_QUICK_INTERACT_MAX_QUEUE();

    public LIVE_QUICK_INTERACT_MAX_QUEUE() {
        super("live_quick_interact_max_queue", "快捷互动队列最大值", 150, 150);
    }
}
