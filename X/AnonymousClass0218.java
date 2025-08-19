package X;

import com.GlobalProxyLancet;
import java.lang.reflect.Method;

/* renamed from: X.0218, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0218 {
    public static Object LIZ(String str, Class[] clsArr, Object... objArr) throws NoSuchMethodException, SecurityException {
        Method declaredMethod;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.telephony.vturbo.VTurboNetworkManagerEx");
            if (clsArr.length > 0) {
                declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod(str, clsArr);
            } else {
                declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod(str, new Class[0]);
            }
            declaredMethod.setAccessible(true);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, objArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
