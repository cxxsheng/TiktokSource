package X;

import android.os.Build;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Choreographer;

/* renamed from: X.02bD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C660802bD extends AbstractC660702bC {
    @Override // X.AbstractC660702bC
    public final int LIZLLL() {
        return 1;
    }

    @Override // X.AbstractC660702bC
    public final boolean LJI() {
        if (Build.VERSION.SDK_INT <= 30) {
            return true;
        }
        return false;
    }

    public C660802bD(boolean z) {
        super(z);
    }

    @Override // X.AbstractC660702bC
    public final Pair<C658702as, Boolean> LIZJ(int i, Choreographer choreographer) {
        SystemClock.uptimeMillis();
        boolean z = true;
        C658702as c658702asLIZ = LIZ(1, choreographer);
        if (c658702asLIZ == null || c658702asLIZ.LIZLLL || !c658702asLIZ.LIZIZ()) {
            z = false;
        }
        Pair<C658702as, Boolean> pair = new Pair<>(c658702asLIZ, Boolean.valueOf(z));
        if (!((Boolean) pair.second).booleanValue()) {
            this.LIZJ = 3;
            LJ(i, 2, false);
        }
        return pair;
    }
}
