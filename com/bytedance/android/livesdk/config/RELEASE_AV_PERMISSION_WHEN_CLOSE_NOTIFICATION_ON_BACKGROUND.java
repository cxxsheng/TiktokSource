package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class RELEASE_AV_PERMISSION_WHEN_CLOSE_NOTIFICATION_ON_BACKGROUND extends SSettingKey<Boolean> {
    public static final RELEASE_AV_PERMISSION_WHEN_CLOSE_NOTIFICATION_ON_BACKGROUND INSTANCE = new RELEASE_AV_PERMISSION_WHEN_CLOSE_NOTIFICATION_ON_BACKGROUND();

    /* JADX WARN: Illegal instructions before constructor call */
    public RELEASE_AV_PERMISSION_WHEN_CLOSE_NOTIFICATION_ON_BACKGROUND() {
        Boolean bool = Boolean.TRUE;
        super("release_av_permission_when_close_notification_on_background", "手动在后台关闭通知栏权限，释放音视频采集权限", bool, bool);
    }
}
