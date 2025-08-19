package com.bytedance.android.live.core.setting;

import com.bytedance.android.livesdk.config.LiveDescriptorLoadConfig;
import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes34.dex */
public final class LIVE_DESCRIPTOR_LOAD_CONFIG extends SSettingKey<LiveDescriptorLoadConfig> {
    public static final LIVE_DESCRIPTOR_LOAD_CONFIG INSTANCE = new LIVE_DESCRIPTOR_LOAD_CONFIG();

    public LIVE_DESCRIPTOR_LOAD_CONFIG() {
        super("live_descriptor_load_config", "组件加载策略配置", new LiveDescriptorLoadConfig(), new LiveDescriptorLoadConfig(), true);
    }
}
