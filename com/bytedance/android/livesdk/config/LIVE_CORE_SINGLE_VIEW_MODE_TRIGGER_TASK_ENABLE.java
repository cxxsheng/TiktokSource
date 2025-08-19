package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_CORE_SINGLE_VIEW_MODE_TRIGGER_TASK_ENABLE extends SettingKey<Boolean> {
    public static final LIVE_CORE_SINGLE_VIEW_MODE_TRIGGER_TASK_ENABLE INSTANCE = new LIVE_CORE_SINGLE_VIEW_MODE_TRIGGER_TASK_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_CORE_SINGLE_VIEW_MODE_TRIGGER_TASK_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_core_single_view_mode_trigger_task_enable", "单View模式是否开启triggerTask", bool, bool);
    }
}
