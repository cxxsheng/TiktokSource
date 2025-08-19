package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LIVE_ENABLE_APPLY_PERMISSION_DIALOG extends SSettingKey<Boolean> {
    public static final LIVE_ENABLE_APPLY_PERMISSION_DIALOG INSTANCE = new LIVE_ENABLE_APPLY_PERMISSION_DIALOG();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ENABLE_APPLY_PERMISSION_DIALOG() {
        Boolean bool = Boolean.TRUE;
        super("live_enable_apply_permission_dialog", "是否收敛连麦申请权限开关到独立dialog", bool, bool);
    }
}
