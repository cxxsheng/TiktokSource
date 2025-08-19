package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LIVE_MINIAPP_TALENT_MOUNT_MODULE_SHOW extends SSettingKey<Boolean> {
    public static final LIVE_MINIAPP_TALENT_MOUNT_MODULE_SHOW INSTANCE = new LIVE_MINIAPP_TALENT_MOUNT_MODULE_SHOW();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_MINIAPP_TALENT_MOUNT_MODULE_SHOW() {
        Boolean bool = Boolean.TRUE;
        super("live_miniapp_talent_mount_module_show", "小程序直播达人挂载功能-任务推广模块", bool, bool, "true:展示", "false:隐藏");
    }
}
