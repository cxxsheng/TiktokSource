package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class INTERACT_ACTIVITY_PERMISSION_GUARANTOR_CHECK_CONTENT_COMMON extends SSettingKey<String[]> {
    public static final INTERACT_ACTIVITY_PERMISSION_GUARANTOR_CHECK_CONTENT_COMMON INSTANCE = new INTERACT_ACTIVITY_PERMISSION_GUARANTOR_CHECK_CONTENT_COMMON();

    public INTERACT_ACTIVITY_PERMISSION_GUARANTOR_CHECK_CONTENT_COMMON() {
        super("interact_permission_guarantor_check_content_common", "跳转目标activity，释放音频权限的名单[common]", new String[]{"VideoRecordNewActivity"}, new String[]{"VideoRecordNewActivity"});
    }
}
