package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_CORE_PLANAR_RENDER_MODE_SWITCH extends SSettingKey<Boolean> {
    public static final LIVE_CORE_PLANAR_RENDER_MODE_SWITCH INSTANCE = new LIVE_CORE_PLANAR_RENDER_MODE_SWITCH();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_CORE_PLANAR_RENDER_MODE_SWITCH() {
        Boolean bool = Boolean.FALSE;
        super("live_core_planar_render_mode_switch", "liveCore推流是否开启VideoMix平面模式", bool, bool);
    }
}
