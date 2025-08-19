package X;

import android.content.Context;
import android.view.ViewConfiguration;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E2J, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E2J {
    public final int LIZ;
    public float LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public float LJ;

    public final boolean LIZ() {
        float fAbs = Math.abs(this.LIZLLL - this.LIZIZ);
        float fAbs2 = Math.abs(this.LJ - this.LIZJ);
        if (fAbs > this.LIZ && fAbs > fAbs2) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        float fAbs = Math.abs(this.LIZLLL - this.LIZIZ);
        float fAbs2 = Math.abs(this.LJ - this.LIZJ);
        if (fAbs2 > this.LIZ && fAbs2 > fAbs) {
            return true;
        }
        return false;
    }

    public C0E2J(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = ViewConfiguration.get(context).getScaledTouchSlop();
    }
}
