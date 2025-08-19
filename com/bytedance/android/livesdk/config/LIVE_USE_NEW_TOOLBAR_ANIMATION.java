package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes34.dex */
public final class LIVE_USE_NEW_TOOLBAR_ANIMATION extends SettingKey<Integer> {
    public static final LIVE_USE_NEW_TOOLBAR_ANIMATION INSTANCE = new LIVE_USE_NEW_TOOLBAR_ANIMATION();

    public LIVE_USE_NEW_TOOLBAR_ANIMATION() {
        super("live_toolbar_animation_control_style", "是否使用toolbar动效收口", 0, 0);
    }
}
