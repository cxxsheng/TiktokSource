package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes23.dex */
public final class LIVE_VS_ENABLE_UGC_INTERACTIVE extends SettingKey<Boolean> {
    public static final LIVE_VS_ENABLE_UGC_INTERACTIVE INSTANCE = new LIVE_VS_ENABLE_UGC_INTERACTIVE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_VS_ENABLE_UGC_INTERACTIVE() {
        Boolean bool = Boolean.TRUE;
        super("live_vs_enable_ugc_interactive", "", bool, bool);
    }
}
