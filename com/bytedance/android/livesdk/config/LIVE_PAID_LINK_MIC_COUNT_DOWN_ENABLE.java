package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_PAID_LINK_MIC_COUNT_DOWN_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_PAID_LINK_MIC_COUNT_DOWN_ENABLE INSTANCE = new LIVE_PAID_LINK_MIC_COUNT_DOWN_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_PAID_LINK_MIC_COUNT_DOWN_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_paid_link_mic_count_down_enable", "付费连麦倒计时兜底开关", bool, bool);
    }
}
