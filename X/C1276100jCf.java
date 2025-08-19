package X;

import android.content.res.Resources;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import java.lang.reflect.Method;

/* renamed from: X.0jCf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1276100jCf {
    public static TypedValue LIZ = new TypedValue();
    public static final Object LIZIZ = new Object();
    public static Method LIZJ;

    public static Method LIZ() throws NoSuchMethodException, SecurityException {
        Method method = LIZJ;
        if (method == null) {
            Class cls = Integer.TYPE;
            Method declaredMethod = Resources.class.getDeclaredMethod("loadDrawable", TypedValue.class, cls, cls, Resources.Theme.class);
            declaredMethod.setAccessible(true);
            LIZJ = declaredMethod;
            return declaredMethod;
        }
        return method;
    }

    public static void LIZJ(TypedValue typedValue) {
        synchronized (LIZIZ) {
            if (LIZ == null) {
                LIZ = typedValue;
            }
        }
    }

    public static C1276090jCe LIZIZ(Resources resources, int i, int i2) throws NoSuchMethodException, Resources.NotFoundException, SecurityException {
        TypedValue typedValue;
        Method methodLIZ = LIZ();
        synchronized (LIZIZ) {
            typedValue = LIZ;
            if (typedValue != null) {
                LIZ = null;
            } else {
                typedValue = null;
            }
        }
        if (typedValue == null) {
            typedValue = new TypedValue();
        }
        resources.getValueForDensity(i, i2, typedValue, true);
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodLIZ, resources, new Object[]{typedValue, Integer.valueOf(i), Integer.valueOf(i2), null});
        C1276090jCe c1276090jCe = new C1276090jCe(typedValue.assetCookie, typedValue.data);
        LIZJ(typedValue);
        if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke == null) {
            return null;
        }
        return c1276090jCe;
    }
}
