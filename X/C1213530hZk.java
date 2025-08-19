package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0hZk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1213530hZk extends AbstractC1275190jBC {
    public boolean a;
    public int b;
    public int c;
    public long d;
    public final List<C2380421I0f> e = new ArrayList();

    @Override // X.AbstractC1275190jBC
    public final void dispatchEnd(long j, long j2, long j3, long j4, boolean z) {
        super.dispatchEnd(j, j2, j3, j4, z);
        long j5 = j3 - j;
        this.b++;
        if (j5 > 1000) {
            this.c++;
            this.d += j5;
        }
        if (!z && j5 > 50) {
            ((ArrayList) this.e).add(new C2380421I0f(j5, j));
        }
    }
}
