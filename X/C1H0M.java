package X;

import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.1H0M, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1H0M {
    public static final Field LIZ;
    public static final Field LIZIZ;
    public static final Field LIZJ;
    public static final Field LIZLLL;
    public static final Field LJ;
    public static final Field LJFF;
    public static final Field LJI;
    public static final Field LJII;
    public static final Field LJIIIIZZ;
    public static final Method LJIIIZ;
    public static final Method LJIIJ;
    public static final Field LJIIJJI;
    public static final Method LJIIL;
    public static final Object LJIILIIL;
    public static final Method LJIILJJIL;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00f0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static {
        /*
            Method dump skipped, instructions count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1H0M.<clinit>():void");
    }

    public static long LIZJ(long j) {
        Object obj;
        Method method = LJIIL;
        if (method != null && (obj = LJIILIIL) != null) {
            try {
                return ((Long) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{Long.valueOf(j)})).longValue();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.sur2", "uns1glon", "java/lang/Throwable", ProfileManager.VERSION);
                C439160H3v.LIZ(Log.getStackTraceString(th));
                return -1L;
            }
        }
        return -1L;
    }

    public static Object LIZ(Field field, Object obj) {
        try {
            return field.get(obj);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.sur2", "gfieva", "java/lang/Throwable", ProfileManager.VERSION);
            C439160H3v.LIZ(Log.getStackTraceString(th));
            return null;
        }
    }

    public static void LIZIZ(Object obj, Field field, Object obj2) {
        try {
            field.set(obj, obj2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.sur2", "sefieva", "java/lang/Throwable", ProfileManager.VERSION);
            C439160H3v.LIZ(Log.getStackTraceString(th));
        }
    }
}
