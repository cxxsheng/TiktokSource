package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes34.dex */
public final class LIVE_VS_BANNER_HANDLE_SCHEMA extends SettingKey<Boolean> {
    public static final LIVE_VS_BANNER_HANDLE_SCHEMA INSTANCE = new LIVE_VS_BANNER_HANDLE_SCHEMA();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_VS_BANNER_HANDLE_SCHEMA() {
        Boolean bool = Boolean.TRUE;
        super("live_vs_enable_banner_handle_schema", "活动指示器是否启用节目直播间贴缩流处理", bool, bool);
    }
}
