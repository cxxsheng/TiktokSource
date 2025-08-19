package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;

/* loaded from: classes52.dex */
public final class LIVE_ENTER_ROOM_REQUEST_RETROFIT_OPT extends SSettingKey<Boolean> {
    public static final LIVE_ENTER_ROOM_REQUEST_RETROFIT_OPT INSTANCE;

    static {
        LIVE_ENTER_ROOM_REQUEST_RETROFIT_OPT live_enter_room_request_retrofit_opt = new LIVE_ENTER_ROOM_REQUEST_RETROFIT_OPT();
        INSTANCE = live_enter_room_request_retrofit_opt;
        live_enter_room_request_retrofit_opt.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ENTER_ROOM_REQUEST_RETROFIT_OPT() {
        Boolean bool = Boolean.FALSE;
        super("live_enter_room_request_retrofit_opt", "room/enter接口retrofit优化", bool, bool, true);
    }
}
