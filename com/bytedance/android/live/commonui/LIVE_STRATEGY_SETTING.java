package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes16.dex */
public final class LIVE_STRATEGY_SETTING extends SettingKey<Boolean> {
    public static final LIVE_STRATEGY_SETTING INSTANCE = new LIVE_STRATEGY_SETTING();

    public LIVE_STRATEGY_SETTING() {
        super("live_strategy_setting", "开启 一种支持直播策略平台因子的SettingKey", Boolean.FALSE, Boolean.TRUE);
    }
}
