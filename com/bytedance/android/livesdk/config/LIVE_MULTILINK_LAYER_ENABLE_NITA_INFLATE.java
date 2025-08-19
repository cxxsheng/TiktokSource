package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_MULTILINK_LAYER_ENABLE_NITA_INFLATE extends SettingKey<Boolean> {
    public static final LIVE_MULTILINK_LAYER_ENABLE_NITA_INFLATE INSTANCE = new LIVE_MULTILINK_LAYER_ENABLE_NITA_INFLATE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_MULTILINK_LAYER_ENABLE_NITA_INFLATE() {
        Boolean bool = Boolean.TRUE;
        super("live_multilink_layer_enable_nita_inflate", "多人场景layer是否支持Nita优化", bool, bool);
    }
}
