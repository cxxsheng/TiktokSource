package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_INTERACT_XPLAY_VIDEO_MIXER_PLANAR_RENDER_ENABLE extends SettingKey<Boolean> {
    public static final LIVE_INTERACT_XPLAY_VIDEO_MIXER_PLANAR_RENDER_ENABLE INSTANCE = new LIVE_INTERACT_XPLAY_VIDEO_MIXER_PLANAR_RENDER_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_INTERACT_XPLAY_VIDEO_MIXER_PLANAR_RENDER_ENABLE() {
        Boolean bool = Boolean.FALSE;
        super("live_interact_xplay_videomixer_planarrender_enable", "多人场景云游戏自定义合流的平面渲染模式开关", bool, bool);
    }
}
