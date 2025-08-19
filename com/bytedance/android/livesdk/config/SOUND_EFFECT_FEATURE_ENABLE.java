package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.uikit.base.LiveFlavorUtils;

/* loaded from: classes34.dex */
public final class SOUND_EFFECT_FEATURE_ENABLE extends SSettingKey<Boolean> {
    public static final SOUND_EFFECT_FEATURE_ENABLE INSTANCE = new SOUND_EFFECT_FEATURE_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public SOUND_EFFECT_FEATURE_ENABLE() {
        boolean z = LiveFlavorUtils.isDouyin;
        super("sound_effect_feature_enable", "是否展示声效面板入口", Boolean.valueOf(z), Boolean.valueOf(z));
    }
}
