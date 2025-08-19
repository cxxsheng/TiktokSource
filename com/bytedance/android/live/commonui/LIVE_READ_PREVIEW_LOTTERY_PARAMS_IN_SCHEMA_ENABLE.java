package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes45.dex */
public final class LIVE_READ_PREVIEW_LOTTERY_PARAMS_IN_SCHEMA_ENABLE extends SettingKey<Boolean> {
    public static final LIVE_READ_PREVIEW_LOTTERY_PARAMS_IN_SCHEMA_ENABLE INSTANCE = new LIVE_READ_PREVIEW_LOTTERY_PARAMS_IN_SCHEMA_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_READ_PREVIEW_LOTTERY_PARAMS_IN_SCHEMA_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_read_preview_params_in_schema_enable", "直播间内读取schema字段后再放置到bundle中的端上兜底开关", bool, bool);
    }
}
