package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_SAAS_INTERCEPT_ORDER_SONG extends SettingKey<Boolean> {
    public static final LIVE_SAAS_INTERCEPT_ORDER_SONG INSTANCE = new LIVE_SAAS_INTERCEPT_ORDER_SONG();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_SAAS_INTERCEPT_ORDER_SONG() {
        Boolean bool = Boolean.TRUE;
        super("live_saas_intercept_order_song", "Saas拦截你点我玩法开关", bool, bool);
    }
}
