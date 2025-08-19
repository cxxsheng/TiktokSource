package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes16.dex */
public final class LIVE_SHUFFLE_SEQUENCE_REPORT_CONFIG extends SettingKey<Integer> {
    public static final LIVE_SHUFFLE_SEQUENCE_REPORT_CONFIG INSTANCE = new LIVE_SHUFFLE_SEQUENCE_REPORT_CONFIG();

    public LIVE_SHUFFLE_SEQUENCE_REPORT_CONFIG() {
        super("live_shuffle_sequence_report_config", "混排实时特征序列总开关配置", 1, 1);
    }
}
