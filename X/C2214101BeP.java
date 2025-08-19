package X;

import android.graphics.Matrix;
import android.view.View;
import com.GlobalProxyLancet;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.1BeP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2214101BeP extends C2214081BeN {
    public static Method LJ;
    public static boolean LJFF;
    public static Method LJI;
    public static boolean LJII;
    public static Method LJIIIIZZ;
    public static boolean LJIIIZ;

    public final void LIZIZ(View view, Matrix matrix) throws NoSuchMethodException, SecurityException {
        if (!LJFF) {
            try {
                Method declaredMethod = View.class.getDeclaredMethod("transformMatrixToGlobal", Matrix.class);
                LJ = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            LJFF = true;
        }
        Method method = LJ;
        if (method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, view, new Object[]{matrix});
            } catch (IllegalAccessException unused2) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
    }

    public final void LIZJ(View view, Matrix matrix) throws NoSuchMethodException, SecurityException {
        if (!LJII) {
            try {
                Method declaredMethod = View.class.getDeclaredMethod("transformMatrixToLocal", Matrix.class);
                LJI = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            LJII = true;
        }
        Method method = LJI;
        if (method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, view, new Object[]{matrix});
            } catch (IllegalAccessException unused2) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
    }
}
