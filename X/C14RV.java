package X;

import android.view.ViewGroup;
import com.GlobalProxyLancet;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.14RV, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14RV {
    public static void LIZ(ViewGroup viewGroup, boolean z) throws NoSuchMethodException, SecurityException {
        if (!C14RW.LIZIZ) {
            try {
                Method declaredMethod = ViewGroup.class.getDeclaredMethod("suppressLayout", Boolean.TYPE);
                C14RW.LIZ = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            C14RW.LIZIZ = true;
        }
        Method method = C14RW.LIZ;
        if (method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, viewGroup, new Object[]{Boolean.valueOf(z)});
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
        }
    }
}
