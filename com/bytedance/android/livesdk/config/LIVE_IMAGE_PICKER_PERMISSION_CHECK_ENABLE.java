package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_IMAGE_PICKER_PERMISSION_CHECK_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_IMAGE_PICKER_PERMISSION_CHECK_ENABLE INSTANCE = new LIVE_IMAGE_PICKER_PERMISSION_CHECK_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_IMAGE_PICKER_PERMISSION_CHECK_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_image_picker_permission_check_enable", "系统图片资源权限申请配置", bool, bool);
    }
}
