package X;

import java.util.concurrent.ThreadPoolExecutor;

/* renamed from: X.13wR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20214413wR {
    public final ThreadPoolExecutor LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final long LJFF;
    public final long LJI;
    public final long LJII;
    public boolean LJIIIIZZ;

    public C20214413wR(C20214313wQ c20214313wQ) {
        this.LIZIZ = 8;
        this.LIZJ = 8;
        this.LIZLLL = 8;
        this.LJ = 8;
        this.LJFF = 10L;
        this.LJI = 30L;
        this.LJII = 10L;
        this.LJIIIIZZ = true;
        ThreadPoolExecutor threadPoolExecutor = c20214313wQ.LIZ;
        if (threadPoolExecutor != null) {
            this.LIZ = threadPoolExecutor;
        }
        int i = c20214313wQ.LIZIZ;
        if (i > 0) {
            this.LIZLLL = i;
        }
        int i2 = c20214313wQ.LIZJ;
        if (i2 > 0) {
            this.LJ = i2;
        }
        int i3 = c20214313wQ.LIZLLL;
        if (i3 > 0) {
            this.LIZIZ = i3;
        }
        int i4 = c20214313wQ.LJ;
        if (i4 > 0) {
            this.LIZJ = i4;
        }
        long j = c20214313wQ.LJFF;
        if (j > 0) {
            this.LJI = j;
        }
        long j2 = c20214313wQ.LJI;
        if (j2 > 0) {
            this.LJII = j2;
        }
        long j3 = c20214313wQ.LJII;
        if (j3 > 0) {
            this.LJFF = j3;
        }
        this.LJIIIIZZ = c20214313wQ.LJIIIIZZ;
    }
}
