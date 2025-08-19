package com.bytedance.android.livesdk.config;

/* loaded from: classes23.dex */
public final class LIVE_ENABLE_VS_PLAYER_SCALE extends SSettingKey<Boolean> {
    public static final LIVE_ENABLE_VS_PLAYER_SCALE INSTANCE = new LIVE_ENABLE_VS_PLAYER_SCALE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ENABLE_VS_PLAYER_SCALE() {
        Boolean bool = Boolean.TRUE;
        super("live_enable_vs_player_scale", "节目横屏体验框架优化二级面板缩流配置", bool, bool);
    }
}
