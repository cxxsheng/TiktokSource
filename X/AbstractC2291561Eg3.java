package X;

import android.os.Build;
import android.view.View;
import androidx.core.view.ViewCompat;

/* renamed from: X.1Eg3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2291561Eg3<T> {
    public final int LIZ;
    public final Class<T> LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public abstract T LIZIZ(View view);

    public abstract void LIZJ(View view, T t2);

    public abstract boolean LJFF(T t2, T t3);

    public final T LIZLLL(View view) {
        if (Build.VERSION.SDK_INT >= this.LIZJ) {
            return LIZIZ(view);
        }
        T t2 = (T) view.getTag(this.LIZ);
        if (this.LIZIZ.isInstance(t2)) {
            return t2;
        }
        return null;
    }

    public static boolean LIZ(Boolean bool, Boolean bool2) {
        boolean z;
        boolean z2;
        if (bool != null && bool.booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        if (bool2 != null && bool2.booleanValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z == z2) {
            return true;
        }
        return false;
    }

    public final void LJ(View view, T t2) {
        if (Build.VERSION.SDK_INT >= this.LIZJ) {
            LIZJ(view, t2);
        } else {
            if (!LJFF(LIZLLL(view), t2)) {
                return;
            }
            ViewCompat.ensureAccessibilityDelegateCompat(view);
            view.setTag(this.LIZ, t2);
            ViewCompat.notifyViewAccessibilityStateChangedIfNeeded(view, this.LIZLLL);
        }
    }

    public AbstractC2291561Eg3(int i, int i2, int i3, Class cls) {
        this.LIZ = i;
        this.LIZIZ = cls;
        this.LIZLLL = i2;
        this.LIZJ = i3;
    }
}
