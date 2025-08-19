package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;

/* renamed from: X.02UH, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02UH {
    public static Object LIZIZ(Object[] objArr) throws SecurityException {
        try {
            Method methodLIZ = LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties"), objArr);
            methodLIZ.setAccessible(true);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodLIZ, null, objArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.fra1.TEReflectUtil", "invokeStatic", "java/lang/Exception", ProfileManager.VERSION);
            C1766350vxO.LJ("TEReflectUtil", "couldn't invoke get, " + e);
            return null;
        }
    }

    public static Method LIZ(Class cls, Object[] objArr) throws SecurityException {
        for (Method method : cls.getDeclaredMethods()) {
            if (method.getName().equals(FetchV3Method.METHOD_GET)) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes != null && parameterTypes.length != 0) {
                    if (parameterTypes.length == objArr.length) {
                        for (int i = 0; i < parameterTypes.length; i++) {
                            Object obj = objArr[i];
                            if (obj == null || parameterTypes[i].isAssignableFrom(obj.getClass())) {
                            }
                        }
                        return method;
                    }
                    continue;
                } else if (objArr.length == 0) {
                    return method;
                }
            }
        }
        Class superclass = cls.getSuperclass();
        if (superclass != null) {
            return LIZ(superclass, objArr);
        }
        return null;
    }
}
