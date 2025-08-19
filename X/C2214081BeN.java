package X;

import android.view.View;
import com.GlobalProxyLancet;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.1BeN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2214081BeN extends C2214091BeO {
    public static Method LIZ;
    public static boolean LIZIZ;
    public static Method LIZJ;
    public static boolean LIZLLL;

    @Override // X.C2214091BeO
    public final float LIZ(View view) throws NoSuchMethodException, SecurityException {
        if (!LIZLLL) {
            try {
                Method declaredMethod = View.class.getDeclaredMethod("getTransitionAlpha", new Class[0]);
                LIZJ = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            LIZLLL = true;
        }
        Method method = LIZJ;
        if (method != null) {
            try {
                return ((Float) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, view, new Object[0])).floatValue();
            } catch (IllegalAccessException unused2) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
        return super.LIZ(view);
    }
}
