package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LINK_PAYMENT_CONFIG extends SSettingKey<LinkPaymentConfig> {
    public static final LINK_PAYMENT_CONFIG INSTANCE = new LINK_PAYMENT_CONFIG();

    public LINK_PAYMENT_CONFIG() {
        super("live_linkmic_paid_config", "视频直播间支持付费连线配置", LinkPaymentConfig.LIZ(), LinkPaymentConfig.LIZ());
    }
}
