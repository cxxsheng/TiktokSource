package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes23.dex */
public final class LIVE_STRATEGY_INFO_SAMPLE extends SettingKey<Integer> {
    public static final LIVE_STRATEGY_INFO_SAMPLE INSTANCE = new LIVE_STRATEGY_INFO_SAMPLE();

    public LIVE_STRATEGY_INFO_SAMPLE() {
        super("live_strategy_info_sample", "策略配置采样率", 100, 100);
    }
}
