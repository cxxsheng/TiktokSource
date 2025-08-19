package X;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.1Efy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2291511Efy {
    public static void LJJIFFI(View view) {
        view.stopNestedScroll();
    }

    public static ColorStateList LJI(View view) {
        return view.getBackgroundTintList();
    }

    public static PorterDuff.Mode LJII(View view) {
        return view.getBackgroundTintMode();
    }

    public static float LJIIIIZZ(View view) {
        return view.getElevation();
    }

    public static String LJIIJ(View view) {
        return view.getTransitionName();
    }

    public static float LJIIJJI(View view) {
        return view.getTranslationZ();
    }

    public static float LJIIL(View view) {
        return view.getZ();
    }

    public static boolean LJIILIIL(View view) {
        return view.hasNestedScrollingParent();
    }

    public static boolean LJIILJJIL(View view) {
        return view.isImportantForAccessibility();
    }

    public static boolean LJIILL(View view) {
        return view.isNestedScrollingEnabled();
    }

    public static WindowInsetsCompat LJIIIZ(View view) throws IllegalAccessException, IllegalArgumentException {
        if (C2291611Eg8.LIZLLL && view.isAttachedToWindow()) {
            try {
                Object obj = C2291611Eg8.LIZ.get(view.getRootView());
                if (obj != null) {
                    Rect rect = (Rect) C2291611Eg8.LIZIZ.get(obj);
                    Rect rect2 = (Rect) C2291611Eg8.LIZJ.get(obj);
                    if (rect != null && rect2 != null) {
                        C1INY c1iny = new C1INY();
                        c1iny.LIZ.LJ(Insets.of(rect));
                        c1iny.LIZ.LJI(Insets.of(rect2));
                        WindowInsetsCompat windowInsetsCompatLIZ = c1iny.LIZ();
                        windowInsetsCompatLIZ.setRootWindowInsets(windowInsetsCompatLIZ);
                        windowInsetsCompatLIZ.copyRootViewBounds(view.getRootView());
                        return windowInsetsCompatLIZ;
                    }
                    return null;
                }
                return null;
            } catch (IllegalAccessException unused) {
                return null;
            }
        }
        return null;
    }

    public static void LJIILLIIL(View view, ColorStateList colorStateList) {
        view.setBackgroundTintList(colorStateList);
    }

    public static void LJIIZILJ(View view, PorterDuff.Mode mode) {
        view.setBackgroundTintMode(mode);
    }

    public static void LJIJ(View view, float f) {
        view.setElevation(f);
    }

    public static void LJIJI(View view, boolean z) {
        view.setNestedScrollingEnabled(z);
    }

    public static void LJIJJLI(View view, String str) {
        view.setTransitionName(str);
    }

    public static void LJIL(View view, float f) {
        view.setTranslationZ(f);
    }

    public static void LJJ(View view, float f) {
        view.setZ(f);
    }

    public static boolean LJJI(View view, int i) {
        return view.startNestedScroll(i);
    }

    public static void LIZ(WindowInsets windowInsets, View view) {
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(R.id.zzz);
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
        }
    }

    public static void LJIJJ(final View view, final OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        if (Build.VERSION.SDK_INT < 30) {
            view.setTag(R.id.zy9, onApplyWindowInsetsListener);
        }
        if (onApplyWindowInsetsListener == null) {
            view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.zzz));
        } else {
            view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: X.1CLz
                public WindowInsetsCompat LIZ;

                @Override // android.view.View.OnApplyWindowInsetsListener
                public WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                    WindowInsetsCompat windowInsetsCompat = WindowInsetsCompat.toWindowInsetsCompat(windowInsets, view2);
                    int i = Build.VERSION.SDK_INT;
                    if (i < 30) {
                        C2291511Efy.LIZ(windowInsets, view);
                        if (windowInsetsCompat.equals(this.LIZ)) {
                            return onApplyWindowInsetsListener.onApplyWindowInsets(view2, windowInsetsCompat).toWindowInsets();
                        }
                    }
                    this.LIZ = windowInsetsCompat;
                    WindowInsetsCompat windowInsetsCompatOnApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(view2, windowInsetsCompat);
                    if (i >= 30) {
                        return windowInsetsCompatOnApplyWindowInsets.toWindowInsets();
                    }
                    ViewCompat.requestApplyInsets(view2);
                    return windowInsetsCompatOnApplyWindowInsets.toWindowInsets();
                }
            });
        }
    }

    public static boolean LIZLLL(View view, float f, float f2) {
        return view.dispatchNestedPreFling(f, f2);
    }

    public static WindowInsetsCompat LIZIZ(View view, WindowInsetsCompat windowInsetsCompat, Rect rect) {
        WindowInsets windowInsets = windowInsetsCompat.toWindowInsets();
        if (windowInsets != null) {
            return WindowInsetsCompat.toWindowInsetsCompat(view.computeSystemWindowInsets(windowInsets, rect), view);
        }
        rect.setEmpty();
        return windowInsetsCompat;
    }

    public static boolean LIZJ(View view, float f, float f2, boolean z) {
        return view.dispatchNestedFling(f, f2, z);
    }

    public static boolean LJ(View view, int i, int i2, int[] iArr, int[] iArr2) {
        return view.dispatchNestedPreScroll(i, i2, iArr, iArr2);
    }

    public static boolean LJFF(View view, int i, int i2, int i3, int i4, int[] iArr) {
        return view.dispatchNestedScroll(i, i2, i3, i4, iArr);
    }
}
