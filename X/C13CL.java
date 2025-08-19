package X;

import android.os.SystemClock;

/* renamed from: X.13CL, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13CL implements Comparable<C13CL> {
    public final double a;
    public final double b;
    public final double c;

    @Override // java.lang.Comparable
    public final int compareTo(C13CL c13cl) {
        double d;
        C13CL c13cl2 = c13cl;
        double d2 = this.c;
        if (c13cl2 == null) {
            d = 0.0d;
        } else {
            d = c13cl2.c;
        }
        return Double.compare(d2, d);
    }

    public C13CL(double d, double d2) {
        d = d < 0.0d ? 0.0d : d;
        this.a = d;
        d2 = d2 < 0.0d ? 0.0d : d2;
        this.b = d2;
        SystemClock.elapsedRealtime();
        this.c = d / (d2 / 1000.0d);
    }
}
