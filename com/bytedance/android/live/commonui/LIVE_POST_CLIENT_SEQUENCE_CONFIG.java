package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.feature.config.LivePostClientSequenceConfig;

/* loaded from: classes16.dex */
public final class LIVE_POST_CLIENT_SEQUENCE_CONFIG extends SettingKey<LivePostClientSequenceConfig> {
    public static final LIVE_POST_CLIENT_SEQUENCE_CONFIG INSTANCE = new LIVE_POST_CLIENT_SEQUENCE_CONFIG();

    public LIVE_POST_CLIENT_SEQUENCE_CONFIG() {
        super("live_post_client_sequence_config", "客户端实时特征序列上报配置", new LivePostClientSequenceConfig(), new LivePostClientSequenceConfig());
    }
}
