package com.bytedance.android.livesdk.config;

/* loaded from: classes.dex */
public final class LIVE_ANIMATION_SCRIPT_FRAME_RATE extends SSettingKey<Integer> {
    public static final LIVE_ANIMATION_SCRIPT_FRAME_RATE INSTANCE = new LIVE_ANIMATION_SCRIPT_FRAME_RATE();

    public LIVE_ANIMATION_SCRIPT_FRAME_RATE() {
        super("live_animation_script_frame_rate", "多人动效升级动画帧率", 60, 60);
    }
}
