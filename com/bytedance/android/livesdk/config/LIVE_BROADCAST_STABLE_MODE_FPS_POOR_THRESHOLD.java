package com.bytedance.android.livesdk.config;

/* loaded from: classes.dex */
public final class LIVE_BROADCAST_STABLE_MODE_FPS_POOR_THRESHOLD extends SSettingKey<Float> {
    public static final LIVE_BROADCAST_STABLE_MODE_FPS_POOR_THRESHOLD INSTANCE = new LIVE_BROADCAST_STABLE_MODE_FPS_POOR_THRESHOLD();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_BROADCAST_STABLE_MODE_FPS_POOR_THRESHOLD() {
        Float fValueOf = Float.valueOf(12.0f);
        super("live_broadcast_stable_mode_poor_fps_threshold", "开播稳定模式性能存在风险阈值", fValueOf, fValueOf);
    }
}
