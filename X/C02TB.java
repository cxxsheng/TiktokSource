package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.camera.sdk.BuildConfig;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.02TB, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02TB {
    public static Class LIZ;
    public static Field LIZIZ;
    public static Object LIZJ;
    public static Object LIZLLL;
    public static final Set<Integer> LJ;

    public static synchronized Field LIZIZ() {
        if (LIZIZ == null) {
            LIZIZ = C02T8.LIZ(LIZ(), "mH");
        }
        return LIZIZ;
    }

    public static synchronized Class LIZ() {
        if (LIZ == null) {
            try {
                LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread");
            } catch (ClassNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.pla.horae.com.ActivityThreadUtils", "getActivityThreadClass", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return LIZ;
    }

    public static synchronized Object LIZJ() {
        if (LIZLLL == null) {
            try {
                LIZLLL = LIZIZ().get(LIZLLL());
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.pla.horae.com.ActivityThreadUtils", "getHInActivityThread", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return LIZLLL;
    }

    static {
        HashSet hashSet = new HashSet();
        LJ = hashSet;
        hashSet.add(113);
        hashSet.add(114);
        hashSet.add(115);
        hashSet.add(116);
        hashSet.add(Integer.valueOf(BuildConfig.VERSION_CODE));
        hashSet.add(122);
        hashSet.add(100);
        hashSet.add(159);
        hashSet.add(123);
    }

    public static synchronized Object LIZLLL() {
        try {
            try {
                if (LIZJ == null) {
                    LIZJ = C02T6.LIZIZ(LIZ(), "currentActivityThread", new Object[0]);
                }
                return LIZJ;
            } catch (InvocationTargetException e) {
                CatcherTrace.reportThrowable(e, "c.b.pla.horae.com.ActivityThreadUtils", "getsActivityThread", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                return null;
            }
        } catch (IllegalAccessException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.pla.horae.com.ActivityThreadUtils", "getsActivityThread", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            return null;
        } catch (NoSuchMethodException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.pla.horae.com.ActivityThreadUtils", "getsActivityThread", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            return null;
        }
    }
}
