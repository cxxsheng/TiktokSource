package com.bytedance.android.livesdk.config;

/* loaded from: classes23.dex */
public final class LIVE_BROADCAST_SILENT_INTERVAL extends SSettingKey<Integer> {
    public static final LIVE_BROADCAST_SILENT_INTERVAL INSTANCE = new LIVE_BROADCAST_SILENT_INTERVAL();

    public LIVE_BROADCAST_SILENT_INTERVAL() {
        super("live_broadcast_silent_interval", "推流无声多久被视为异常", 10000, 10000);
    }
}
