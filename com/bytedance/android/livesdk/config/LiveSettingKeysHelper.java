package com.bytedance.android.livesdk.config;

/* loaded from: classes16.dex */
public class LiveSettingKeysHelper {
    public static boolean get_LIVE_ENABLE_HOST_REFLECT_OPT() {
        return new SSettingKey<Boolean>() { // from class: X.0aPF
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue();
    }
}
