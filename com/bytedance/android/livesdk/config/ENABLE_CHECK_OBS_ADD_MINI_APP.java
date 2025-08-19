package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class ENABLE_CHECK_OBS_ADD_MINI_APP extends SSettingKey<Boolean> {
    public static final ENABLE_CHECK_OBS_ADD_MINI_APP INSTANCE = new ENABLE_CHECK_OBS_ADD_MINI_APP();

    /* JADX WARN: Illegal instructions before constructor call */
    public ENABLE_CHECK_OBS_ADD_MINI_APP() {
        Boolean bool = Boolean.TRUE;
        super("enable_check_obs_add_app", "添加obs挂载小程序检测判断（风险开关）", bool, bool);
    }
}
