package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes.dex */
public final class INTERACT_STORAGE_CONTROL_ENABLE extends SettingKey<Boolean> {
    public static final INTERACT_STORAGE_CONTROL_ENABLE INSTANCE = new INTERACT_STORAGE_CONTROL_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public INTERACT_STORAGE_CONTROL_ENABLE() {
        Boolean bool = Boolean.FALSE;
        super("interact_storage_control_enable", "是否申请外置存储权限", bool, bool);
    }
}
