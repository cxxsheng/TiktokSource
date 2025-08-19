package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;

/* renamed from: X.02P8, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02P8 {
    public static Method LIZ(Class<?> cls, String str, Class<?>[] clsArr) {
        if (cls != null && !TextUtils.isEmpty(str)) {
            try {
                return cls.getMethod(str, clsArr);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.mon.uti.ref14", "gmet", "java/lang/Throwable", ProfileManager.VERSION);
                th.toString();
                C1553440qPz.LIZIZ("ReflectUtils");
                try {
                    return cls.getDeclaredMethod(str, clsArr);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.mon.uti.ref14", "gmet", "java/lang/Throwable", ProfileManager.VERSION);
                    return null;
                }
            }
        }
        return null;
    }

    public static Object LIZIZ(Class<?> cls, String str, Object... objArr) {
        if (cls != null && !TextUtils.isEmpty(str)) {
            Object[] objArr2 = new Object[0];
            try {
                Method methodLIZ = LIZ(cls, str, new Class[0]);
                if (methodLIZ != null) {
                    methodLIZ.setAccessible(true);
                    if (objArr.length > 0) {
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodLIZ, objArr[0], objArr2);
                    }
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodLIZ, null, objArr2);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.mon.uti.ref14", "inv1met", "java/lang/Throwable", ProfileManager.VERSION);
                th.toString();
                C1553440qPz.LIZIZ("ReflectUtils");
            }
        }
        return null;
    }
}
