package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_RADIO_ANCHOR_INFO_VISIBILITY_OPT extends SettingKey<Boolean> {
    public static final LIVE_RADIO_ANCHOR_INFO_VISIBILITY_OPT INSTANCE = new LIVE_RADIO_ANCHOR_INFO_VISIBILITY_OPT();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_RADIO_ANCHOR_INFO_VISIBILITY_OPT() {
        Boolean bool = Boolean.TRUE;
        super("live_radio_anchor_info_visibility_opt", "语音电台头像显隐优化", bool, bool);
    }
}
