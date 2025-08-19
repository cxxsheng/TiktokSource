package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_CORE_SINGLE_VIEW_MODE_TRIGGER_FPS extends SettingKey<Long> {
    public static final LIVE_CORE_SINGLE_VIEW_MODE_TRIGGER_FPS INSTANCE = new LIVE_CORE_SINGLE_VIEW_MODE_TRIGGER_FPS();

    public LIVE_CORE_SINGLE_VIEW_MODE_TRIGGER_FPS() {
        super("live_core_single_view_mode_trigger_fps", "单View模式开启triggerTask下的帧率", 15L, 15L);
    }
}
