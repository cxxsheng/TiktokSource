package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes45.dex */
public final class DISABLE_ENTER_EFFECT_IN_PK_MODE extends SettingKey<Boolean> {
    public static final DISABLE_ENTER_EFFECT_IN_PK_MODE INSTANCE = new DISABLE_ENTER_EFFECT_IN_PK_MODE();

    /* JADX WARN: Illegal instructions before constructor call */
    public DISABLE_ENTER_EFFECT_IN_PK_MODE() {
        Boolean bool = Boolean.FALSE;
        super("disable_enter_effect_in_pk_mode", "PK场景下是否禁用进场特效", bool, bool);
    }
}
