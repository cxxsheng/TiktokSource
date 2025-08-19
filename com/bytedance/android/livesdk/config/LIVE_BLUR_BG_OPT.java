package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_BLUR_BG_OPT extends SSettingKey<LiveBlurBgConfig> {
    public static final LIVE_BLUR_BG_OPT INSTANCE = new LIVE_BLUR_BG_OPT();

    public LIVE_BLUR_BG_OPT() {
        super("live_blur_bg_opt", "高斯模糊背景优化", new LiveBlurBgConfig(), new LiveBlurBgConfig());
    }
}
