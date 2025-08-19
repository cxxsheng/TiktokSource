package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_ALLOW_ADMIN_OPERATE_AUDIENCE_FOR_ANCHOR extends SSettingKey<Boolean> {
    public static final LIVE_ALLOW_ADMIN_OPERATE_AUDIENCE_FOR_ANCHOR INSTANCE = new LIVE_ALLOW_ADMIN_OPERATE_AUDIENCE_FOR_ANCHOR();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ALLOW_ADMIN_OPERATE_AUDIENCE_FOR_ANCHOR() {
        Boolean bool = Boolean.TRUE;
        super("live_allow_admin_operate_audience", "聊天室主播侧是否显示管理员权限设置入口", bool, bool);
    }
}
