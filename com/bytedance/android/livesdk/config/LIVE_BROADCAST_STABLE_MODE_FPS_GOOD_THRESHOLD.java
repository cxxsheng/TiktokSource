package com.bytedance.android.livesdk.config;

/* loaded from: classes.dex */
public final class LIVE_BROADCAST_STABLE_MODE_FPS_GOOD_THRESHOLD extends SSettingKey<Float> {
    public static final LIVE_BROADCAST_STABLE_MODE_FPS_GOOD_THRESHOLD INSTANCE = new LIVE_BROADCAST_STABLE_MODE_FPS_GOOD_THRESHOLD();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_BROADCAST_STABLE_MODE_FPS_GOOD_THRESHOLD() {
        Float fValueOf = Float.valueOf(15.0f);
        super("live_broadcast_stable_mode_good_fps_threshold", "开播稳定模式性能良好阈值", fValueOf, fValueOf);
    }
}
