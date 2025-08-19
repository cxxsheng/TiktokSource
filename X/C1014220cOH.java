package X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.LongSparseArray;
import com.GlobalProxyLancet;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0cOH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1014220cOH {
    public static boolean LIZIZ;
    public static Object LIZJ;
    public static boolean LIZLLL;
    public static Method LJ;
    public static Method LJI;
    public static final String[] LIZ = {"com.dy.resources.DyTypeArray", "com.dy.resources.TypedArrayPool"};
    public static final ConcurrentHashMap<Long, Boolean> LJFF = new ConcurrentHashMap<>();

    public static Object LIZ(Resources resources) throws NoSuchFieldException, SecurityException {
        Object obj = LIZJ;
        if (obj != null) {
            return obj;
        }
        Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.content.res.ResourcesImpl").getDeclaredField("sPreloadedDrawables");
        declaredField.setAccessible(true);
        LongSparseArray longSparseArray = ((LongSparseArray[]) declaredField.get(null))[resources.getConfiguration().getLayoutDirection()];
        LIZJ = longSparseArray;
        return longSparseArray;
    }

    public static void LIZIZ(Object obj, long j, Drawable.ConstantState constantState) throws NoSuchMethodException, SecurityException {
        if (obj != null && constantState != null) {
            Method declaredMethod = LJ;
            if (declaredMethod == null) {
                declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.util.LongSparseArray").getDeclaredMethod("put", Long.TYPE, Object.class);
                declaredMethod.setAccessible(true);
                LJ = declaredMethod;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, obj, new Object[]{Long.valueOf(j), constantState});
        }
    }
}
