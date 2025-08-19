package com.bytedance.android.live.core.setting;

import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes52.dex */
public final class LIVE_OFF_WEBCAST_TAB_API extends SSettingKey<Boolean> {
    public static final LIVE_OFF_WEBCAST_TAB_API INSTANCE = new LIVE_OFF_WEBCAST_TAB_API();

    public LIVE_OFF_WEBCAST_TAB_API() {
        super("live_off_webcast_tab_api", "下线webcast/tab接口", Boolean.FALSE, Boolean.TRUE);
    }
}
