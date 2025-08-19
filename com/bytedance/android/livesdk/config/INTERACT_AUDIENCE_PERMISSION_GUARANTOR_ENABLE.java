package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class INTERACT_AUDIENCE_PERMISSION_GUARANTOR_ENABLE extends SSettingKey<Boolean> {
    public static final INTERACT_AUDIENCE_PERMISSION_GUARANTOR_ENABLE INSTANCE = new INTERACT_AUDIENCE_PERMISSION_GUARANTOR_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public INTERACT_AUDIENCE_PERMISSION_GUARANTOR_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("interact_audience_permission_guarantor_enable", "观众连线音视频权限释放白名单页面机制开关", bool, bool);
    }
}
