package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes.dex */
public final class LIVE_ENTER_EFFECT_USE_DRESS_ASSET_ID extends SettingKey<Boolean> {
    public static final LIVE_ENTER_EFFECT_USE_DRESS_ASSET_ID INSTANCE = new LIVE_ENTER_EFFECT_USE_DRESS_ASSET_ID();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ENTER_EFFECT_USE_DRESS_ASSET_ID() {
        Boolean bool = Boolean.TRUE;
        super("live_enter_effect_use_dress_asset_id", "装扮进场加载是否使用dress里面的资源ID", bool, bool);
    }
}
