package X;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.1Bgd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2215481Bgd {
    public static final C2215491Bge LIZ = new C2215491Bge();
    public static Field LIZIZ;
    public static boolean LIZJ;
    public static final C2215501Bgf LIZLLL;
    public static final C1ARS LJ;

    /* JADX WARN: Type inference failed for: r1v0, types: [X.1Bgf] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.1ARS] */
    static {
        final Class<Float> cls = Float.class;
        LIZLLL = new Property<View, Float>(cls) { // from class: X.1Bgf
            @Override // android.util.Property
            public final Float get(View view) {
                return Float.valueOf(C2215481Bgd.LIZ.LIZ(view));
            }

            @Override // android.util.Property
            public final void set(View view, Float f) throws NoSuchMethodException, SecurityException {
                C2215481Bgd.LIZJ(f.floatValue(), view);
            }
        };
        final Class<Rect> cls2 = Rect.class;
        LJ = new Property<View, Rect>(cls2) { // from class: X.1ARS
            @Override // android.util.Property
            public final Rect get(View view) {
                return ViewCompat.getClipBounds(view);
            }

            @Override // android.util.Property
            public final void set(View view, Rect rect) {
                ViewCompat.setClipBounds(view, rect);
            }
        };
    }

    public static void LIZ(View view, Matrix matrix) throws NoSuchMethodException, SecurityException {
        if (!C2214101BeP.LJIIIZ) {
            try {
                Method declaredMethod = View.class.getDeclaredMethod("setAnimationMatrix", Matrix.class);
                C2214101BeP.LJIIIIZZ = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            C2214101BeP.LJIIIZ = true;
        }
        Method method = C2214101BeP.LJIIIIZZ;
        if (method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, view, new Object[]{matrix});
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e.getCause());
            } catch (InvocationTargetException unused2) {
            }
        }
    }

    public static void LIZJ(float f, View view) throws NoSuchMethodException, SecurityException {
        if (!C2214081BeN.LIZIZ) {
            try {
                Method declaredMethod = View.class.getDeclaredMethod("setTransitionAlpha", Float.TYPE);
                C2214081BeN.LIZ = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            C2214081BeN.LIZIZ = true;
        }
        Method method = C2214081BeN.LIZ;
        if (method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, view, new Object[]{Float.valueOf(f)});
                return;
            } catch (IllegalAccessException unused2) {
                return;
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
        view.setAlpha(f);
    }

    public static void LIZLLL(int i, View view) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (!LIZJ) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                LIZIZ = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            LIZJ = true;
        }
        Field field = LIZIZ;
        if (field != null) {
            try {
                LIZIZ.setInt(view, i | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public static void LIZIZ(View view, int i, int i2, int i3, int i4) throws NoSuchMethodException, SecurityException {
        if (!C2215491Bge.LJIIJJI) {
            try {
                Class cls = Integer.TYPE;
                Method declaredMethod = View.class.getDeclaredMethod("setLeftTopRightBottom", cls, cls, cls, cls);
                C2215491Bge.LJIIJ = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            C2215491Bge.LJIIJJI = true;
        }
        Method method = C2215491Bge.LJIIJ;
        if (method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, view, new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
            } catch (IllegalAccessException unused2) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
    }
}
