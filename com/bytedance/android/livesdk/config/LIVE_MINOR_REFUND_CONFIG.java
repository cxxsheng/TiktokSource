package com.bytedance.android.livesdk.config;

/* loaded from: classes34.dex */
public final class LIVE_MINOR_REFUND_CONFIG extends SSettingKey<MinorRefundConfig> {
    public static final LIVE_MINOR_REFUND_CONFIG INSTANCE = new LIVE_MINOR_REFUND_CONFIG();

    public LIVE_MINOR_REFUND_CONFIG() {
        super("live_minor_refund_config", "未成年人退款通路相关配置", new MinorRefundConfig(), new MinorRefundConfig());
    }
}
