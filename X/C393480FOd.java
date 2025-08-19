package X;

import android.graphics.Canvas;
import android.os.Build;
import com.GlobalProxyLancet;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FOd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C393480FOd {
    public static Method LIZ;
    public static Method LIZIZ;
    public static boolean LIZJ;

    public static void LIZ(Canvas canvas, boolean z) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            C393490FOe.LIZ.LIZ(canvas, z);
            return;
        }
        if (!LIZJ) {
            try {
                if (i != 28) {
                    LIZ = Canvas.class.getDeclaredMethod("insertReorderBarrier", new Class[0]);
                    LIZIZ = Canvas.class.getDeclaredMethod("insertInorderBarrier", new Class[0]);
                } else {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                    LIZ = (Method) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, Canvas.class, new Object[]{"insertReorderBarrier", new Class[0]});
                    LIZIZ = (Method) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, Canvas.class, new Object[]{"insertInorderBarrier", new Class[0]});
                }
                Method method = LIZ;
                if (method != null) {
                    method.setAccessible(true);
                }
                Method method2 = LIZIZ;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            LIZJ = true;
        }
        try {
            if (z) {
                Method method3 = LIZ;
                if (method3 == null) {
                    return;
                }
                Intrinsics.checkNotNull(method3);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method3, canvas, new Object[0]);
                return;
            }
            Method method4 = LIZIZ;
            if (method4 == null) {
                return;
            }
            Intrinsics.checkNotNull(method4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method4, canvas, new Object[0]);
        } catch (IllegalAccessException | InvocationTargetException unused2) {
        }
    }
}
