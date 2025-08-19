package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_MULTI_SCENE_PREVIEW_UI_LOG extends SettingKey<Boolean> {
    public static final LIVE_MULTI_SCENE_PREVIEW_UI_LOG INSTANCE = new LIVE_MULTI_SCENE_PREVIEW_UI_LOG();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_MULTI_SCENE_PREVIEW_UI_LOG() {
        Boolean bool = Boolean.TRUE;
        super("live_multi_scene_preview_ui_log", "多人场景预览流UI首帧上报埋点", bool, bool);
    }
}
