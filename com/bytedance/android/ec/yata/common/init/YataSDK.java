package com.bytedance.android.ec.yata.common.init;

/* loaded from: classes53.dex */
public final class YataSDK {
    public static final YataSDK INSTANCE = new YataSDK();
    public static IYataSdkConfig LIZ;

    public static IYataSdkConfig LIZ() {
        IYataSdkConfig iYataSdkConfig = LIZ;
        if (iYataSdkConfig == null) {
            return null;
        }
        return iYataSdkConfig;
    }

    public static boolean LIZIZ() {
        IYataSdkConfig iYataSdkConfigLIZ = LIZ();
        if (iYataSdkConfigLIZ != null && iYataSdkConfigLIZ.isDebugOrLocalTest()) {
            return true;
        }
        return false;
    }

    public final void initConfig(IYataSdkConfig iYataSdkConfig) {
        LIZ = iYataSdkConfig;
    }
}
