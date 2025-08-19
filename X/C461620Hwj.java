package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Hwj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C461620Hwj {
    public static Class<?> LIZ;
    public static Method LIZIZ;
    public static Method LIZJ;
    public static Method LIZLLL;
    public static boolean LJ;
    public static boolean LJFF;
    public static boolean LJI;
    public static boolean LJII;

    public static boolean LIZLLL() {
        Object objCreateFailure;
        if (LIZ != null || LJ) {
            return true;
        }
        try {
            LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.agilelogger.ALog");
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bmf_mods_lite.com.Logger", "reflectClass", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            LJ = true;
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LIZ(String str) {
        Object objCreateFailure;
        Method method;
        if (LIZLLL()) {
            if (LIZIZ == null && !LJFF) {
                try {
                    Class<?> cls = LIZ;
                    if (cls != null) {
                        method = cls.getMethod("d", String.class, String.class);
                    } else {
                        method = null;
                    }
                    LIZIZ = method;
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.bmf_mods_lite.com.Logger", "reflectD", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    LJFF = true;
                }
                if (!Result.m1873isSuccessimpl(objCreateFailure)) {
                    return;
                }
            }
            Method method2 = LIZIZ;
            if (method2 != null) {
                Object[] objArr = new Object[2];
                objArr[0] = "bmf_mods_lite";
                if (str == null) {
                    str = "";
                }
                objArr[1] = str;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, null, objArr);
            }
        }
    }

    @JvmStatic
    public static final void LIZIZ(String str) {
        Object objCreateFailure;
        Method method;
        if (LIZLLL()) {
            if (LIZLLL == null && !LJII) {
                try {
                    Class<?> cls = LIZ;
                    if (cls != null) {
                        method = cls.getMethod("e", String.class, String.class);
                    } else {
                        method = null;
                    }
                    LIZLLL = method;
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.bmf_mods_lite.com.Logger", "reflectE", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    LJII = true;
                }
                if (!Result.m1873isSuccessimpl(objCreateFailure)) {
                    return;
                }
            }
            Method method2 = LIZLLL;
            if (method2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bmf_mods_lite");
                sb.append(": ");
                sb.append(str);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, null, new Object[]{"bmf_mods_lite", StringBuilderCache.release(sb)});
            }
        }
    }

    @JvmStatic
    public static final void LIZJ(String str, String str2) {
        Object objCreateFailure;
        Method method;
        if (LIZLLL()) {
            if (LIZJ == null && !LJI) {
                try {
                    Class<?> cls = LIZ;
                    if (cls != null) {
                        method = cls.getMethod("i", String.class, String.class);
                    } else {
                        method = null;
                    }
                    LIZJ = method;
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.bmf_mods_lite.com.Logger", "reflectI", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    LJI = true;
                }
                if (!Result.m1873isSuccessimpl(objCreateFailure)) {
                    return;
                }
            }
            Method method2 = LIZJ;
            if (method2 != null) {
                Object[] objArr = new Object[2];
                objArr[0] = str;
                if (str2 == null) {
                    str2 = "";
                }
                objArr[1] = str2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, null, objArr);
            }
        }
    }
}
