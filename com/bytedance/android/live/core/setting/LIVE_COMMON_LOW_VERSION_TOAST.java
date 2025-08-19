package com.bytedance.android.live.core.setting;

import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes.dex */
public final class LIVE_COMMON_LOW_VERSION_TOAST extends SSettingKey<String> {
    public static final LIVE_COMMON_LOW_VERSION_TOAST INSTANCE = new LIVE_COMMON_LOW_VERSION_TOAST();

    public LIVE_COMMON_LOW_VERSION_TOAST() {
        super("live_common_low_version_toast", "玩法低版本提示文本内容", "您目前的版本暂不支持该功能，请升级", "您目前的版本暂不支持该功能，请升级", false);
    }
}
