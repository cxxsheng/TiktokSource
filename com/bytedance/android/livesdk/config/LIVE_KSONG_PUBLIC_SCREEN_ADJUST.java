package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes34.dex */
public final class LIVE_KSONG_PUBLIC_SCREEN_ADJUST extends SettingKey<Boolean> {
    public static final LIVE_KSONG_PUBLIC_SCREEN_ADJUST INSTANCE = new LIVE_KSONG_PUBLIC_SCREEN_ADJUST();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_KSONG_PUBLIC_SCREEN_ADJUST() {
        Boolean bool = Boolean.FALSE;
        super("live_ksong_public_screen_adjust", "ksong 公屏调整逻辑短路", bool, bool);
    }
}
