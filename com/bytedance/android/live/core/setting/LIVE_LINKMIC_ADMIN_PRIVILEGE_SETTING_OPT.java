package com.bytedance.android.live.core.setting;

import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes8.dex */
public final class LIVE_LINKMIC_ADMIN_PRIVILEGE_SETTING_OPT extends SSettingKey<Boolean> {
    public static final LIVE_LINKMIC_ADMIN_PRIVILEGE_SETTING_OPT INSTANCE = new LIVE_LINKMIC_ADMIN_PRIVILEGE_SETTING_OPT();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_LINKMIC_ADMIN_PRIVILEGE_SETTING_OPT() {
        Boolean bool = Boolean.FALSE;
        super("live_linkmic_admin_privilege_setting_opt", "聊天室管理员权限设置面板迁移到前端面板", bool, bool);
    }
}
