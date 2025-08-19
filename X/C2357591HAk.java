package X;

import java.util.concurrent.ThreadFactory;

/* renamed from: X.1HAk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2357591HAk {
    public final int LIZ;
    public final C2357661HAr[] LIZIZ;
    public long LIZJ;

    public C2357591HAk(ThreadFactory threadFactory, int i) {
        this.LIZ = i;
        this.LIZIZ = new C2357661HAr[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.LIZIZ[i2] = new C2357661HAr(threadFactory);
        }
    }
}
