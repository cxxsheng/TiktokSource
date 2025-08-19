package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes13.dex */
public final class STRATEGY_INFO_DATA extends SettingKey<String> {
    public static final STRATEGY_INFO_DATA INSTANCE = new STRATEGY_INFO_DATA();

    public STRATEGY_INFO_DATA() {
        super("strategy_info_data", "策略平台配置数据", "", "", false);
    }
}
