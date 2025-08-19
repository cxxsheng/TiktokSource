package com.bytedance.android.live.core.setting;

import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes.dex */
public final class LIVE_COMMON_ENABLE_LOW_VERSION_TOAST extends SSettingKey<Boolean> {
    public static final LIVE_COMMON_ENABLE_LOW_VERSION_TOAST INSTANCE = new LIVE_COMMON_ENABLE_LOW_VERSION_TOAST();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_COMMON_ENABLE_LOW_VERSION_TOAST() {
        Boolean bool = Boolean.TRUE;
        super("live_bigparty_enable_low_version_toast", "是否开启玩法低版本提示", bool, bool);
    }
}
