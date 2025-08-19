package X;

import com.GlobalProxyLancet;
import java.lang.reflect.Method;

/* renamed from: X.0IO4, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IO4 {
    public static boolean LIZ;
    public static boolean LIZIZ;

    public static Object LIZ(String str, String str2, Object... objArr) throws NoSuchMethodException, SecurityException {
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
        Class<?>[] clsArr = new Class[objArr.length];
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            clsArr[i] = objArr[i].getClass();
        }
        Method method = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(str2, clsArr);
        method.setAccessible(true);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, objArr);
    }
}
