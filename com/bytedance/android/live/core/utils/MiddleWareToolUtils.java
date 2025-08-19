package com.bytedance.android.live.core.utils;

import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes8.dex */
public class MiddleWareToolUtils {
    public static boolean isOnePlusDevice() {
        try {
            String str = Build.MODEL;
            if (StringUtils.isEmpty(str) || !str.toLowerCase().contains("oneplus")) {
                String str2 = Build.MANUFACTURER;
                if (StringUtils.isEmpty(str2)) {
                    return false;
                }
                if (!str2.toLowerCase().startsWith("oneplus")) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.ut.mid3", "isoneplu1dev", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean isOppoDevice() {
        try {
            String str = Build.BRAND;
            if (StringUtils.isEmpty(str) || !str.toLowerCase().startsWith("oppo")) {
                String str2 = Build.MANUFACTURER;
                if (StringUtils.isEmpty(str2)) {
                    return false;
                }
                if (!str2.toLowerCase().startsWith("oppo")) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.ut.mid3", "isoppdev", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean isRealMeDevice() {
        try {
            String str = Build.MODEL;
            if (StringUtils.isEmpty(str) || !str.toLowerCase().contains("realme")) {
                String str2 = Build.MANUFACTURER;
                if (StringUtils.isEmpty(str2)) {
                    return false;
                }
                if (!str2.toLowerCase().startsWith("realme")) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.ut.mid3", "isrea1medev", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }
}
