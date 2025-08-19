package X;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import java.util.WeakHashMap;

/* renamed from: X.0zQy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1900010zQy {
    public final WeakHashMap<Activity, C1900020zQz> LIZ = new WeakHashMap<>();

    public final synchronized void LIZJ(C1900020zQz c1900020zQz) {
        if (c1900020zQz.LIZ()) {
            this.LIZ.remove(c1900020zQz);
        }
    }

    public final synchronized C1900020zQz LIZ(Activity activity, boolean z) {
        C1900020zQz c1900020zQz;
        c1900020zQz = this.LIZ.get(activity);
        if (c1900020zQz == null && z) {
            c1900020zQz = new C1900020zQz();
            this.LIZ.put(activity, c1900020zQz);
        }
        return c1900020zQz;
    }

    public final void LIZIZ(Activity activity, Fragment fragment) {
        if (activity != null && fragment != null && !activity.isDestroyed()) {
            C1900020zQz c1900020zQzLIZ = LIZ(activity, true);
            synchronized (c1900020zQzLIZ) {
                c1900020zQzLIZ.LIZ.put(fragment, C1900020zQz.LIZJ);
            }
        }
    }
}
