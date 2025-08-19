package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.config.interact.InteractRevenueMvpConfig;

/* loaded from: classes38.dex */
public final class LIVE_INTERACT_REVENUE_MVP extends SSettingKey<InteractRevenueMvpConfig> {
    public static final LIVE_INTERACT_REVENUE_MVP INSTANCE = new LIVE_INTERACT_REVENUE_MVP();

    public LIVE_INTERACT_REVENUE_MVP() {
        super("linkroom_revenue_mvp", "多人营收玩法MVP配置开关", new InteractRevenueMvpConfig(), new InteractRevenueMvpConfig());
    }
}
