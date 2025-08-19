package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_RADIO_DARK_MASK_OPT extends SettingKey<Boolean> {
    public static final LIVE_RADIO_DARK_MASK_OPT INSTANCE = new LIVE_RADIO_DARK_MASK_OPT();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_RADIO_DARK_MASK_OPT() {
        Boolean bool = Boolean.FALSE;
        super("radio_dark_mask_opt", "语音电台蒙层优化", bool, bool);
    }
}
