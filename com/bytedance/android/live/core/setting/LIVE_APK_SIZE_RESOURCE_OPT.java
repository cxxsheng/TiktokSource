package com.bytedance.android.live.core.setting;

/* loaded from: classes13.dex */
public final class LIVE_APK_SIZE_RESOURCE_OPT extends SettingKey<Boolean> {
    public static final LIVE_APK_SIZE_RESOURCE_OPT INSTANCE = new LIVE_APK_SIZE_RESOURCE_OPT();

    public LIVE_APK_SIZE_RESOURCE_OPT() {
        super("live_apk_size_resource_opt", "直播包体积优化-webp自动走Gecko", Boolean.FALSE, Boolean.TRUE);
    }
}
