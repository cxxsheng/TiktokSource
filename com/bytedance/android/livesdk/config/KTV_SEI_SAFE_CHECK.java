package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes16.dex */
public final class KTV_SEI_SAFE_CHECK extends SettingKey<Boolean> {
    public static final KTV_SEI_SAFE_CHECK INSTANCE = new KTV_SEI_SAFE_CHECK();

    /* JADX WARN: Illegal instructions before constructor call */
    public KTV_SEI_SAFE_CHECK() {
        Boolean bool = Boolean.FALSE;
        super("ktv_sei_safe_check", "ktv sei校验能力", bool, bool, "true:开启", "false:关闭");
    }
}
