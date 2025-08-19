package com.bytedance.android.livesdk.config;

/* loaded from: classes34.dex */
public final class USER_INFO_SECRET_CALLBACK_ASSIGN_REDRESS_ENABLE extends SSettingKey<Boolean> {
    public static final USER_INFO_SECRET_CALLBACK_ASSIGN_REDRESS_ENABLE INSTANCE = new USER_INFO_SECRET_CALLBACK_ASSIGN_REDRESS_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public USER_INFO_SECRET_CALLBACK_ASSIGN_REDRESS_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("user_info_secret_callback_assign_redress_enable", "UserInfoSecretCallback绑定时机纠正开关", bool, bool);
    }
}
