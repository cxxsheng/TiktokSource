package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes45.dex */
public final class LIVE_ENTER_EFFECT_USE_LYNX extends SettingKey<Boolean> {
    public static final LIVE_ENTER_EFFECT_USE_LYNX INSTANCE = new LIVE_ENTER_EFFECT_USE_LYNX();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ENTER_EFFECT_USE_LYNX() {
        Boolean bool = Boolean.TRUE;
        super("live_enter_effect_use_lynx_player", "是否启用Lynx的进场特效", bool, bool);
    }
}
