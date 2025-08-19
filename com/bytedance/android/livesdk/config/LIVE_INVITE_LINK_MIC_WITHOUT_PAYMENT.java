package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_INVITE_LINK_MIC_WITHOUT_PAYMENT extends SSettingKey<Boolean> {
    public static final LIVE_INVITE_LINK_MIC_WITHOUT_PAYMENT INSTANCE = new LIVE_INVITE_LINK_MIC_WITHOUT_PAYMENT();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_INVITE_LINK_MIC_WITHOUT_PAYMENT() {
        Boolean bool = Boolean.TRUE;
        super("live_invite_link_mic_without_payment", "主播开启付费时，邀请观众上麦不需要付费", bool, bool);
    }
}
