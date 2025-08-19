package com.bytedance.android.livesdk;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes14.dex */
public final class LiveConfigSettingKeysCollection$LIVE_PUBLIC_SCREEN_INTERCEPTOR_VIEW extends SettingKey<Boolean> {
    public static final LiveConfigSettingKeysCollection$LIVE_PUBLIC_SCREEN_INTERCEPTOR_VIEW INSTANCE = new LiveConfigSettingKeysCollection$LIVE_PUBLIC_SCREEN_INTERCEPTOR_VIEW();

    /* JADX WARN: Illegal instructions before constructor call */
    public LiveConfigSettingKeysCollection$LIVE_PUBLIC_SCREEN_INTERCEPTOR_VIEW() {
        Boolean bool = Boolean.TRUE;
        super("live_public_screen_interceptor_view", "公屏容器事件拦截组件控制开关", bool, bool);
    }
}
