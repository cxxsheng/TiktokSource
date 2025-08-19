package com.bytedance.android.livesdk.config;

/* loaded from: classes25.dex */
public final class LIVE_SUBSCRIBE_VIP_SHOW extends SSettingKey<Boolean> {
    public static final LIVE_SUBSCRIBE_VIP_SHOW INSTANCE = new LIVE_SUBSCRIBE_VIP_SHOW();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_SUBSCRIBE_VIP_SHOW() {
        Boolean bool = Boolean.TRUE;
        super("live_subscribe_vip_show", "订阅表情展示", bool, bool);
    }
}
