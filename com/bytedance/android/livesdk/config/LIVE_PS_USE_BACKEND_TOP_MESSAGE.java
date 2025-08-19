package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes16.dex */
public final class LIVE_PS_USE_BACKEND_TOP_MESSAGE extends SettingKey<Boolean> {
    public static final LIVE_PS_USE_BACKEND_TOP_MESSAGE INSTANCE = new LIVE_PS_USE_BACKEND_TOP_MESSAGE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_PS_USE_BACKEND_TOP_MESSAGE() {
        Boolean bool = Boolean.FALSE;
        super("live_ps_use_backend_top_message", "公屏使用backend下发置顶消息", bool, bool);
    }
}
