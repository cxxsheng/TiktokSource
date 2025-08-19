package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Zts, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C918490Zts {
    public static double LIZIZ(String str) {
        try {
            return Double.parseDouble(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ut.num", "padou1", "java/lang/Throwable", ProfileManager.VERSION);
            return 0.0d;
        }
    }

    public static int LIZLLL(String str) {
        if (str == null) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ut.num", "paint3", "java/lang/Throwable", ProfileManager.VERSION);
            return 0;
        }
    }

    public static long LJFF(String str) {
        try {
            return Long.parseLong(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ut.num", "palon", "java/lang/Throwable", ProfileManager.VERSION);
            return 0L;
        }
    }

    public static float LIZJ(float f, String str) {
        try {
            return Float.parseFloat(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ut.num", "pafl", "java/lang/Throwable", ProfileManager.VERSION);
            return f;
        }
    }

    public static int LJ(String str, int i) {
        if (str == null) {
            return i;
        }
        try {
            return Integer.parseInt(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ut.num", "paint3", "java/lang/Throwable", ProfileManager.VERSION);
            return i;
        }
    }

    public static long LJI(String str, long j) {
        try {
            return Long.parseLong(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ut.num", "palon", "java/lang/Throwable", ProfileManager.VERSION);
            return j;
        }
    }

    public static Boolean LIZ(String str, boolean z) {
        if (str == null) {
            return Boolean.valueOf(z);
        }
        try {
            return Boolean.valueOf(Boolean.parseBoolean(str));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ut.num", "paboo", "java/lang/Throwable", ProfileManager.VERSION);
            return Boolean.valueOf(z);
        }
    }
}
