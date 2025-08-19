package X;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02OX, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02OX {
    public static Method LIZ(Class<?> cls, String str, Class<?>[] clsArr) {
        if (cls != null && !TextUtils.isEmpty(str)) {
            try {
                String msg = O.C("thread id : ", ThreadMethodProxy.currentThread().getName());
                Intrinsics.checkNotNullParameter(msg, "msg");
                C1484260ocP.LIZLLL("Annie_ReflectUtils", msg, false);
                return cls.getMethod(str, clsArr);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann.uti.ref14", "gmet", "java/lang/Throwable", ProfileManager.VERSION);
                C1484260ocP.LIZ("Annie_ReflectUtils", O.C("exception in getMethod, pkg : ", cls.getName(), ", function : ", str, ", ", th.toString()));
                try {
                    return cls.getDeclaredMethod(str, clsArr);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.ann.uti.ref14", "gmet", "java/lang/Throwable", ProfileManager.VERSION);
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
                CatcherTrace.reportThrowable(th, "c.b.a.ann.uti.ref14", "inv1met", "java/lang/Throwable", ProfileManager.VERSION);
                C1484260ocP.LIZ("Annie_ReflectUtils", O.C("exception in invokeMethod, pkg : ", cls.getName(), ", function : ", str, ", ", th.toString()));
            }
        }
        return null;
    }
}
