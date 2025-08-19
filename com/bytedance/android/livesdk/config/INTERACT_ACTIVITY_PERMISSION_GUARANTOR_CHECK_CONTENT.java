package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class INTERACT_ACTIVITY_PERMISSION_GUARANTOR_CHECK_CONTENT extends SSettingKey<String[]> {
    public static final INTERACT_ACTIVITY_PERMISSION_GUARANTOR_CHECK_CONTENT INSTANCE = new INTERACT_ACTIVITY_PERMISSION_GUARANTOR_CHECK_CONTENT();

    public INTERACT_ACTIVITY_PERMISSION_GUARANTOR_CHECK_CONTENT() {
        super("interact_permission_guarantor_check_content", "跳转目标activity，释放音频权限的名单", new String[]{"MainActivity", "DeepLinkHandlerActivity", "VideoRecordNewActivity"}, new String[]{"MainActivity", "DeepLinkHandlerActivity"});
    }
}
