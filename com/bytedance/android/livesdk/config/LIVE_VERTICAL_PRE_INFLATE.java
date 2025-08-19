package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.model.PreInflateConfig;

/* loaded from: classes23.dex */
public final class LIVE_VERTICAL_PRE_INFLATE extends SSettingKey<PreInflateConfig> {
    public static final LIVE_VERTICAL_PRE_INFLATE INSTANCE = new LIVE_VERTICAL_PRE_INFLATE();

    public LIVE_VERTICAL_PRE_INFLATE() {
        super("live_vertical_pre_inflate", "垂直场景xml预加载是否开启", new PreInflateConfig(), new PreInflateConfig());
    }
}
