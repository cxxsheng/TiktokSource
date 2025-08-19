package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes45.dex */
public final class LIVE_STRATEGY_SDK_ENABLE extends SettingKey<Boolean> {
    public static final LIVE_STRATEGY_SDK_ENABLE INSTANCE = new LIVE_STRATEGY_SDK_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_STRATEGY_SDK_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_strategy_sdk_enable", "策略SDK是否可用", bool, bool);
    }
}
