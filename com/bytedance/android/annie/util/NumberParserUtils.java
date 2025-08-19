package com.bytedance.android.annie.util;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes16.dex */
public final class NumberParserUtils {
    public static long LIZJ(String str) {
        try {
            return Long.parseLong(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.uti.num", "palon", "java/lang/Throwable", ProfileManager.VERSION);
            return 0L;
        }
    }

    public static float LIZIZ(float f, String str) {
        try {
            return Float.parseFloat(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.uti.num", "pafl", "java/lang/Throwable", ProfileManager.VERSION);
            return f;
        }
    }

    public static int parseInt(String str, int i) {
        if (str == null) {
            return i;
        }
        try {
            return Integer.parseInt(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.uti.num", "paint3", "java/lang/Throwable", ProfileManager.VERSION);
            return i;
        }
    }

    public static Boolean LIZ(String str, boolean z) {
        if (str == null) {
            return Boolean.valueOf(z);
        }
        try {
            return Boolean.valueOf(Boolean.parseBoolean(str));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.uti.num", "paboo", "java/lang/Throwable", ProfileManager.VERSION);
            return Boolean.valueOf(z);
        }
    }
}
