package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_PAID_LINKMIC_INTEGRATION_ENABLE extends SettingKey<Boolean> {
    public static final LIVE_PAID_LINKMIC_INTEGRATION_ENABLE INSTANCE = new LIVE_PAID_LINKMIC_INTEGRATION_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_PAID_LINKMIC_INTEGRATION_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_paid_linkmic_integration_enable", "付费连麦整合开关", bool, bool);
    }
}
