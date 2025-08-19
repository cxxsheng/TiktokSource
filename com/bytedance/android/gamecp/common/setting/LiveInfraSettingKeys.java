package com.bytedance.android.gamecp.common.setting;

import X.C319790CYs;
import X.C914830Zny;
import X.C914870Zo2;
import java.util.List;

/* loaded from: classes16.dex */
public interface LiveInfraSettingKeys {
    public static final SettingKey<List<C319790CYs>> KEVA_REMOTE_CONFIG_SETTING_KEY;
    public static final SettingKey<Boolean> LIVE_ENABLE_BY_CHECKER;
    public static final SettingKey<Boolean> LIVE_ENABLE_KEVA_OPT;
    public static final SettingKey<Boolean> LIVE_EZPERMISSION_QUERY;
    public static final SettingKey<Boolean> LIVE_EZPERMISSION_REQUEST;
    public static final SettingKey<C914830Zny> LIVE_SAFETY_GUARD_CONFIG;
    public static final SettingKey<Boolean> LIVE_SHOW_NEVER_ASK_DIALOG;

    static {
        Boolean bool = Boolean.FALSE;
        LIVE_EZPERMISSION_QUERY = new SettingKey<>("live_ezpermission_query", "使用ezpermission查询权限", bool, bool);
        LIVE_EZPERMISSION_REQUEST = new SettingKey<>("live_ezpermission_request", "使用ezpermission申请权限", bool, bool);
        LIVE_SAFETY_GUARD_CONFIG = new SettingKey<>("live_safety_guard_config", "SafetyGuard配置", new C914830Zny(), new C914830Zny());
        Boolean bool2 = Boolean.TRUE;
        LIVE_ENABLE_BY_CHECKER = new SettingKey<>("live_enable_by_checker", "是否开启checker校验", bool2, bool2);
        KEVA_REMOTE_CONFIG_SETTING_KEY = new SettingKey<>("keva_remote_config_setting_keys", "keva远程配置key参数信息", C914870Zo2.LIZ(), C914870Zo2.LIZ());
        LIVE_ENABLE_KEVA_OPT = new SettingKey<>("live_enable_keva_opt", "是否开启keva优化的总开关", bool2, bool2, true);
        LIVE_SHOW_NEVER_ASK_DIALOG = new SettingKey<>("live_show_never_ask_dialog", "在使用EzPermission的前提下是否还需要弹权限申请的弹窗", bool2, bool2);
    }
}
