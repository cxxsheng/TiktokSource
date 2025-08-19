package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.feature.config.LiveSkipSequenceReportConfig;

/* loaded from: classes52.dex */
public final class LIVE_SKIP_SEQUENCE_REPORT_CONFIG extends SettingKey<LiveSkipSequenceReportConfig> {
    public static final LIVE_SKIP_SEQUENCE_REPORT_CONFIG INSTANCE = new LIVE_SKIP_SEQUENCE_REPORT_CONFIG();

    public LIVE_SKIP_SEQUENCE_REPORT_CONFIG() {
        super("live_skip_sequence_report_config", "客户端skip实时特征序列上报配置", new LiveSkipSequenceReportConfig(), new LiveSkipSequenceReportConfig());
    }
}
