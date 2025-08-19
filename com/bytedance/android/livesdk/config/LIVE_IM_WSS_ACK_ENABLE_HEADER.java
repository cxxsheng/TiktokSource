package com.bytedance.android.livesdk.config;

/* loaded from: classes39.dex */
public final class LIVE_IM_WSS_ACK_ENABLE_HEADER extends SSettingKey<Integer> {
    public static final LIVE_IM_WSS_ACK_ENABLE_HEADER INSTANCE = new LIVE_IM_WSS_ACK_ENABLE_HEADER();

    public LIVE_IM_WSS_ACK_ENABLE_HEADER() {
        super("live_im_wss_ack_enable_header", "im长连ack的header信息", 1, 1);
    }
}
