package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class MULTI_LINK_BLUETOOTH_PERMISSION extends SettingKey<Boolean> {
    public static final MULTI_LINK_BLUETOOTH_PERMISSION INSTANCE = new MULTI_LINK_BLUETOOTH_PERMISSION();

    /* JADX WARN: Illegal instructions before constructor call */
    public MULTI_LINK_BLUETOOTH_PERMISSION() {
        Boolean bool = Boolean.TRUE;
        super("multi_link_bluetooth_permission", "多人场景蓝牙权限", bool, bool);
    }
}
