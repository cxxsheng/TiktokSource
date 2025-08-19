package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_KTV_SING_FPS extends SettingKey<Integer> {
    public static final LIVE_KTV_SING_FPS INSTANCE = new LIVE_KTV_SING_FPS();

    public LIVE_KTV_SING_FPS() {
        super("live_ktv_sing_fps", "ktv演唱频率", 55, 55);
    }
}
