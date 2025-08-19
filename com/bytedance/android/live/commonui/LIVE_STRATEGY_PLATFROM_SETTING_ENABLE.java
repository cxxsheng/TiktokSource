package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes45.dex */
public final class LIVE_STRATEGY_PLATFROM_SETTING_ENABLE extends SettingKey<Boolean> {
    public static final LIVE_STRATEGY_PLATFROM_SETTING_ENABLE INSTANCE = new LIVE_STRATEGY_PLATFROM_SETTING_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_STRATEGY_PLATFROM_SETTING_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_strategy_platform_setting_enable", "配置从策略平台下发", bool, bool);
    }
}
