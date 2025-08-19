package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes13.dex */
public final class LIVE_ENABLE_PERFORM_ACCESSIBILITY_LOG extends SettingKey<Boolean> {
    public static final LIVE_ENABLE_PERFORM_ACCESSIBILITY_LOG INSTANCE = new LIVE_ENABLE_PERFORM_ACCESSIBILITY_LOG();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ENABLE_PERFORM_ACCESSIBILITY_LOG() {
        Boolean bool = Boolean.FALSE;
        super("live_enable_perform_accessibility", "在非无障碍模式下，关注按钮被点击了的日志上报兜底开关", bool, bool, true);
    }
}
