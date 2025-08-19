package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.config.interact.EcomInteractDegradeConfig;

/* loaded from: classes27.dex */
public final class LIVE_DOUYIN_ECOM_INTERACT_DEGRADE_CONFIG extends SSettingKey<EcomInteractDegradeConfig> {
    public static final LIVE_DOUYIN_ECOM_INTERACT_DEGRADE_CONFIG INSTANCE = new LIVE_DOUYIN_ECOM_INTERACT_DEGRADE_CONFIG();

    public LIVE_DOUYIN_ECOM_INTERACT_DEGRADE_CONFIG() {
        super("live_douyin_ecom_interact_degrade_config", "Dylite电商直播间中低机型动效降级配置", new EcomInteractDegradeConfig(), new EcomInteractDegradeConfig());
    }
}
