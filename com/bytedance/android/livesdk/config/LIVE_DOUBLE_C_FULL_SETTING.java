package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_DOUBLE_C_FULL_SETTING extends SettingKey<Boolean> {
    public static final LIVE_DOUBLE_C_FULL_SETTING INSTANCE = new LIVE_DOUBLE_C_FULL_SETTING();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_DOUBLE_C_FULL_SETTING() {
        Boolean bool = Boolean.FALSE;
        super("video_equal_1v8fix_switch", "双C全屏开关", bool, bool);
    }
}
