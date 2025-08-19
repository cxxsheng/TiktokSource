package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.config.setting.LiveWRDSConfig;

/* loaded from: classes25.dex */
public final class LIVE_WRDS_CONFIG extends SSettingKey<LiveWRDSConfig> {
    public static final LIVE_WRDS_CONFIG INSTANCE = new LIVE_WRDS_CONFIG();

    public LIVE_WRDS_CONFIG() {
        super("live_wrds_config", "wrds配置", new LiveWRDSConfig(), new LiveWRDSConfig());
    }
}
