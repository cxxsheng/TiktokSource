package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class MULTI_LINK_ENTER_ROOM_LOG_EXTRA_PARAMS extends SettingKey<Boolean> {
    public static final MULTI_LINK_ENTER_ROOM_LOG_EXTRA_PARAMS INSTANCE = new MULTI_LINK_ENTER_ROOM_LOG_EXTRA_PARAMS();

    /* JADX WARN: Illegal instructions before constructor call */
    public MULTI_LINK_ENTER_ROOM_LOG_EXTRA_PARAMS() {
        Boolean bool = Boolean.TRUE;
        super("multi_link_enter_room_log_extra_params", "多人场景进房埋点上报链路细节耗时", bool, bool);
    }
}
