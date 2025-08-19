package com.bytedance.android.livesdk.config;

/* loaded from: classes23.dex */
public final class LIVE_BROADCAST_STABLE_MODE_FPS_THRESHOLD_COUNT extends SSettingKey<Integer> {
    public static final LIVE_BROADCAST_STABLE_MODE_FPS_THRESHOLD_COUNT INSTANCE = new LIVE_BROADCAST_STABLE_MODE_FPS_THRESHOLD_COUNT();

    public LIVE_BROADCAST_STABLE_MODE_FPS_THRESHOLD_COUNT() {
        super("live_broadcast_stable_mode_fps_count", "开播稳定模式低于阈值次数", 4, 4);
    }
}
