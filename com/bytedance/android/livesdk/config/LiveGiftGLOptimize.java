package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LiveGiftGLOptimize extends SSettingKey<Boolean> {
    public static final LiveGiftGLOptimize INSTANCE = new LiveGiftGLOptimize();

    public LiveGiftGLOptimize() {
        super("live_gift_gl_optimize", "GL优化飞麦礼物性能及覆盖率", Boolean.FALSE, Boolean.TRUE);
    }
}
