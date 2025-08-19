package X;

import java.util.concurrent.ThreadFactory;

/* renamed from: X.0sVv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1634000sVv {
    public final int LIZ;
    public final C1633980sVt[] LIZIZ;
    public long LIZJ;

    public final C1633980sVt LIZ() {
        int i = this.LIZ;
        if (i == 0) {
            return C1633990sVu.f;
        }
        C1633980sVt[] c1633980sVtArr = this.LIZIZ;
        long j = this.LIZJ;
        this.LIZJ = 1 + j;
        return c1633980sVtArr[(int) (j % i)];
    }

    public C1634000sVv(int i, ThreadFactory threadFactory) {
        this.LIZ = i;
        this.LIZIZ = new C1633980sVt[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.LIZIZ[i2] = new C1633980sVt(threadFactory);
        }
    }
}
