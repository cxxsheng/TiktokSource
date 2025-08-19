package X;

import android.graphics.Rect;
import android.view.WindowInsets;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* renamed from: X.1INW, reason: invalid class name */
/* loaded from: classes49.dex */
public class C1INW extends C1INZ {
    public static Field LJ;
    public static boolean LJFF;
    public static Constructor<WindowInsets> LJI;
    public static boolean LJII;
    public WindowInsets LIZJ;
    public Insets LIZLLL;

    public C1INW() {
        this.LIZJ = LJIIIIZZ();
    }

    @Override // X.C1INZ
    public WindowInsetsCompat LIZIZ() {
        LIZ();
        WindowInsetsCompat windowInsetsCompat = WindowInsetsCompat.toWindowInsetsCompat(this.LIZJ);
        windowInsetsCompat.setOverriddenInsets(this.LIZIZ);
        windowInsetsCompat.setStableInsets(this.LIZLLL);
        return windowInsetsCompat;
    }

    public static WindowInsets LJIIIIZZ() {
        if (!LJFF) {
            try {
                LJ = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException unused) {
            }
            LJFF = true;
        }
        Field field = LJ;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException unused2) {
            }
        }
        if (!LJII) {
            try {
                LJI = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException unused3) {
            }
            LJII = true;
        }
        Constructor<WindowInsets> constructor = LJI;
        if (constructor != null) {
            try {
                return constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException unused4) {
            }
        }
        return null;
    }

    @Override // X.C1INZ
    public void LJ(Insets insets) {
        this.LIZLLL = insets;
    }

    public C1INW(WindowInsetsCompat windowInsetsCompat) {
        super(windowInsetsCompat);
        this.LIZJ = windowInsetsCompat.toWindowInsets();
    }

    @Override // X.C1INZ
    public void LJI(Insets insets) {
        WindowInsets windowInsets = this.LIZJ;
        if (windowInsets != null) {
            this.LIZJ = windowInsets.replaceSystemWindowInsets(insets.left, insets.top, insets.right, insets.bottom);
        }
    }
}
