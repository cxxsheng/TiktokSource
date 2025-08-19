package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes34.dex */
public final class LIVE_AUDIENCE_MINI_APP_COMMERCE_BOTH_EXISTED extends SettingKey<Boolean> {
    public static final LIVE_AUDIENCE_MINI_APP_COMMERCE_BOTH_EXISTED INSTANCE = new LIVE_AUDIENCE_MINI_APP_COMMERCE_BOTH_EXISTED();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_AUDIENCE_MINI_APP_COMMERCE_BOTH_EXISTED() {
        Boolean bool = Boolean.TRUE;
        super("live_audience_mini_app_commerce_both_existed", "小程序和购物车共存观众侧开关", bool, bool);
    }
}
