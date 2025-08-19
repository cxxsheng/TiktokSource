package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_IMAGE_PICKER_PERMISSION_FIX extends SSettingKey<Boolean> {
    public static final LIVE_IMAGE_PICKER_PERMISSION_FIX INSTANCE = new LIVE_IMAGE_PICKER_PERMISSION_FIX();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_IMAGE_PICKER_PERMISSION_FIX() {
        Boolean bool = Boolean.TRUE;
        super("live_image_picker_permission_fix", "图片选择权限问题处理", bool, bool);
    }
}
