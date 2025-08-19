package X;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.02Ox, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C624402Ox {
    public static Object LIZIZ(Class cls) throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = cls.getDeclaredField("INSTANCE");
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon1.uti.ref14", "getStaticFieldValue", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        } catch (NoSuchFieldException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.mon1.uti.ref14", "getStaticFieldValue", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return null;
        }
    }

    public static Method LIZ(Class<?> cls, String str, Class<?>[] clsArr) {
        if (cls != null && !TextUtils.isEmpty(str)) {
            try {
                return cls.getMethod(str, clsArr);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.mon1.uti.ref14", "gmet", "java/lang/Throwable", ProfileManager.VERSION);
                MonitorLog.e("ReflectUtils", O.C("exception in getMethod, pkg : ", cls.getName(), ", function : ", str, ", ", th.toString()));
                try {
                    return cls.getDeclaredMethod(str, clsArr);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.mon1.uti.ref14", "gmet", "java/lang/Throwable", ProfileManager.VERSION);
                    return null;
                }
            }
        }
        return null;
    }

    public static Object LIZJ(Class<?> cls, String str, Object... objArr) {
        if (cls != null && !TextUtils.isEmpty(str)) {
            Object[] objArr2 = new Object[0];
            try {
                Method methodLIZ = LIZ(cls, str, new Class[0]);
                if (methodLIZ != null) {
                    methodLIZ.setAccessible(true);
                    if (objArr.length > 0) {
                        return methodLIZ.invoke(objArr[0], objArr2);
                    }
                    return methodLIZ.invoke(null, objArr2);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.mon1.uti.ref14", "inv1met", "java/lang/Throwable", ProfileManager.VERSION);
                MonitorLog.e("ReflectUtils", O.C("exception in invokeMethod, pkg : ", cls.getName(), ", function : ", str, ", ", th.toString()));
            }
        }
        return null;
    }
}
