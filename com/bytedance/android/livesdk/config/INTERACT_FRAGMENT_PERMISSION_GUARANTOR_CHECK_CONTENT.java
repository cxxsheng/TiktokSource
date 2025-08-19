package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class INTERACT_FRAGMENT_PERMISSION_GUARANTOR_CHECK_CONTENT extends SSettingKey<String[]> {
    public static final INTERACT_FRAGMENT_PERMISSION_GUARANTOR_CHECK_CONTENT INSTANCE = new INTERACT_FRAGMENT_PERMISSION_GUARANTOR_CHECK_CONTENT();

    public INTERACT_FRAGMENT_PERMISSION_GUARANTOR_CHECK_CONTENT() {
        super("interact_fragment_permission_guarantor_check_content", "跳转目标fragment，释放音频权限的名单", new String[]{"HalfChatDialogFragment", "half_chat_dialog_fragment", "CropFragment", "GuestLinkMainPageDialogForAudience"}, new String[]{"HalfChatDialogFragment", "half_chat_dialog_fragment", "CropFragment", "GuestLinkMainPageDialogForAudience"});
    }
}
