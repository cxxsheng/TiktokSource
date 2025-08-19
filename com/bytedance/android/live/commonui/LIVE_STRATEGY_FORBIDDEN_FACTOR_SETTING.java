package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes45.dex */
public final class LIVE_STRATEGY_FORBIDDEN_FACTOR_SETTING extends SettingKey<String[]> {
    public static final LIVE_STRATEGY_FORBIDDEN_FACTOR_SETTING INSTANCE = new LIVE_STRATEGY_FORBIDDEN_FACTOR_SETTING();

    public LIVE_STRATEGY_FORBIDDEN_FACTOR_SETTING() {
        super("live_strategy_forbidden_factor_setting", "策略SDK禁止上报因子配置", new String[0], new String[0]);
    }
}
