package androidx.appcompat.widget;

import X.C0XNE;
import X.C1CII;
import X.C1CIJ;
import X.C1CIN;
import X.C1CIO;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* loaded from: classes43.dex */
public final class AppCompatDrawableManager {
    public static final PorterDuff.Mode DEFAULT_MODE = PorterDuff.Mode.SRC_IN;
    public static AppCompatDrawableManager INSTANCE;
    public C1CII mResourceManager;

    public static synchronized AppCompatDrawableManager get() {
        if (INSTANCE == null) {
            preload();
        }
        return INSTANCE;
    }

    public static synchronized void preload() {
        if (INSTANCE == null) {
            AppCompatDrawableManager appCompatDrawableManager = new AppCompatDrawableManager();
            INSTANCE = appCompatDrawableManager;
            appCompatDrawableManager.mResourceManager = C1CII.LIZLLL();
            INSTANCE.mResourceManager.LJIILIIL(new C1CIJ());
        }
    }

    public synchronized void onConfigurationChanged(Context context) {
        this.mResourceManager.LJIIJJI(context);
    }

    public static synchronized PorterDuffColorFilter getPorterDuffColorFilter(int i, PorterDuff.Mode mode) {
        return C1CII.LJII(i, mode);
    }

    public synchronized Drawable getDrawable(Context context, int i) {
        return this.mResourceManager.LJFF(context, i);
    }

    public synchronized ColorStateList getTintList(Context context, int i) {
        return this.mResourceManager.LJIIIIZZ(context, i);
    }

    public boolean tintDrawableUsingColorFilter(Context context, int i, Drawable drawable) {
        return this.mResourceManager.LJIILL(context, i, drawable);
    }

    public synchronized Drawable onDrawableLoadedFromResources(Context context, C1CIN c1cin, int i) {
        return this.mResourceManager.LJIIL(context, i);
    }

    public synchronized Drawable getDrawable(Context context, int i, boolean z) {
        return this.mResourceManager.LJI(context, i, z);
    }

    public static void tintDrawable(Drawable drawable, C1CIO c1cio, int[] iArr) {
        ColorStateList colorStateList;
        PorterDuff.Mode mode;
        PorterDuff.Mode mode2 = C1CII.LJII;
        if (C0XNE.LIZ(drawable) && drawable.mutate() != drawable) {
            return;
        }
        boolean z = c1cio.LIZLLL;
        if (!z && !c1cio.LIZJ) {
            drawable.clearColorFilter();
        } else {
            PorterDuffColorFilter porterDuffColorFilterLJII = null;
            if (z) {
                colorStateList = c1cio.LIZ;
            } else {
                colorStateList = null;
            }
            if (c1cio.LIZJ) {
                mode = c1cio.LIZIZ;
            } else {
                mode = C1CII.LJII;
            }
            if (colorStateList != null && mode != null) {
                porterDuffColorFilterLJII = C1CII.LJII(colorStateList.getColorForState(iArr, 0), mode);
            }
            drawable.setColorFilter(porterDuffColorFilterLJII);
        }
        if (Build.VERSION.SDK_INT > 23) {
            return;
        }
        drawable.invalidateSelf();
    }
}
