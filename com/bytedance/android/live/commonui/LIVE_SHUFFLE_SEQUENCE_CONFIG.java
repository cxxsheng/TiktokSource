package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdkapi.model.LiveShuffleSequenceConfig;

/* loaded from: classes12.dex */
public final class LIVE_SHUFFLE_SEQUENCE_CONFIG extends SettingKey<LiveShuffleSequenceConfig> {
    public static final LIVE_SHUFFLE_SEQUENCE_CONFIG INSTANCE = new LIVE_SHUFFLE_SEQUENCE_CONFIG();

    public LIVE_SHUFFLE_SEQUENCE_CONFIG() {
        super("live_shuffle_sequence_config", "混排实时特征序列配置", new LiveShuffleSequenceConfig(), new LiveShuffleSequenceConfig());
    }
}
