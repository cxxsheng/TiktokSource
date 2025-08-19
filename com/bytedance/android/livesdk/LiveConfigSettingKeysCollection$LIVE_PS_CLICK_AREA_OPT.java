package com.bytedance.android.livesdk;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes.dex */
public final class LiveConfigSettingKeysCollection$LIVE_PS_CLICK_AREA_OPT extends SettingKey<Boolean> {
    public static final LiveConfigSettingKeysCollection$LIVE_PS_CLICK_AREA_OPT INSTANCE = new LiveConfigSettingKeysCollection$LIVE_PS_CLICK_AREA_OPT();

    /* JADX WARN: Illegal instructions before constructor call */
    public LiveConfigSettingKeysCollection$LIVE_PS_CLICK_AREA_OPT() {
        Boolean bool = Boolean.TRUE;
        super("live_public_screen_click_area_opt", "公屏点击事件响应优化", bool, bool);
    }
}
