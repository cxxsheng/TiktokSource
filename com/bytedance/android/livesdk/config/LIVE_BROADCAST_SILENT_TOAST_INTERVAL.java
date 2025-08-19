package com.bytedance.android.livesdk.config;

/* loaded from: classes23.dex */
public final class LIVE_BROADCAST_SILENT_TOAST_INTERVAL extends SSettingKey<Integer> {
    public static final LIVE_BROADCAST_SILENT_TOAST_INTERVAL INSTANCE = new LIVE_BROADCAST_SILENT_TOAST_INTERVAL();

    public LIVE_BROADCAST_SILENT_TOAST_INTERVAL() {
        super("live_broadcast_silent_toast_interval", "无声两次toast的间隔", 300000, 300000);
    }
}
