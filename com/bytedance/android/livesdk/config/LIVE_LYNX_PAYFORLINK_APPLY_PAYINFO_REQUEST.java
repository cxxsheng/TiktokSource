package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_LYNX_PAYFORLINK_APPLY_PAYINFO_REQUEST extends SSettingKey<Boolean> {
    public static final LIVE_LYNX_PAYFORLINK_APPLY_PAYINFO_REQUEST INSTANCE = new LIVE_LYNX_PAYFORLINK_APPLY_PAYINFO_REQUEST();

    public LIVE_LYNX_PAYFORLINK_APPLY_PAYINFO_REQUEST() {
        super("live_lynx_payforlink_apply_payinfo_request", "付费连线申请面板端上不拉取payinfo的接口", Boolean.FALSE, Boolean.TRUE);
    }
}
