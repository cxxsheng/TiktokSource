package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes23.dex */
public final class LIVE_READ_PREVIEW_LOTTERY_PARAMS_ENABLE extends SettingKey<Boolean> {
    public static final LIVE_READ_PREVIEW_LOTTERY_PARAMS_ENABLE INSTANCE = new LIVE_READ_PREVIEW_LOTTERY_PARAMS_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_READ_PREVIEW_LOTTERY_PARAMS_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_read_preview_params_enable", "直播间内通过bundle读取进房preview字段的端上兜底开关", bool, bool);
    }
}
