package X;

import android.os.SystemClock;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;

/* renamed from: X.1I1a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2380631I1a {
    public volatile boolean LIZ;
    public volatile boolean LIZIZ;
    public C2330331G3o LIZJ;
    public final C2380681I1f LIZLLL;
    public C2380681I1f LJ;
    public boolean LJI;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public final Set<InterfaceC1268560j0V> LJII = new HashSet();
    public final LinkedList<C2380681I1f> LJFF = new LinkedList<>();

    public C2380631I1a() {
        C2380681I1f c2380681I1f = new C2380681I1f();
        this.LIZLLL = c2380681I1f;
        this.LJ = c2380681I1f;
    }

    public final C2380681I1f LIZIZ(int i) {
        for (int i2 = 1; i2 < this.LJFF.size(); i2++) {
            C2380681I1f c2380681I1f = this.LJFF.get(i2);
            if (c2380681I1f != null && c2380681I1f.LIZLLL() == i) {
                return this.LJFF.remove(i2);
            }
        }
        return null;
    }

    public final void LIZ(boolean z, C2380681I1f c2380681I1f, final C1I1P c1i1p) {
        C2380681I1f c2380681I1fPeekFirst;
        if (z) {
            if (c2380681I1f == null) {
                c2380681I1f = new C2380681I1f(this, c1i1p) { // from class: X.1I1Z
                    public final C2380631I1a LIZ;
                    public final C1I1P LIZIZ;
                    public final C2380651I1c LIZJ;
                    public final C2380641I1b LIZLLL;

                    @Override // X.C2380681I1f
                    public final int LIZLLL() {
                        return this.LIZIZ.LIZ;
                    }

                    @Override // X.C2380681I1f
                    public final void LIZIZ() {
                        C2380651I1c c2380651I1c = this.LIZJ;
                        if (c2380651I1c.LIZJ != 0) {
                            c2380651I1c.LIZJ = 0;
                            c2380651I1c.LIZLLL = 0;
                            c2380651I1c.LJ = 0;
                            c2380651I1c.LJFF = 0L;
                            c2380651I1c.LJI = 0L;
                            c2380651I1c.LJII = 0L;
                        }
                        this.LIZLLL.LIZ();
                    }

                    @Override // X.C2380681I1f
                    public final boolean LIZJ(long j) {
                        if ((!this.LIZ.LJI && !this.LIZIZ.LJIIIZ) || SystemClock.elapsedRealtime() - j < this.LIZIZ.LIZJ) {
                            return true;
                        }
                        return false;
                    }

                    {
                        this.LIZ = this;
                        this.LIZIZ = c1i1p;
                        this.LIZJ = new C2380651I1c(c1i1p.LIZLLL, c1i1p.LJ);
                        this.LIZLLL = new C2380641I1b(c1i1p.LJIIIIZZ, c1i1p.LJII, c1i1p.LJFF, c1i1p.LJI);
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:21:0x009b, code lost:
                    
                        if (r0 >= r12.LIZ) goto L22;
                     */
                    @Override // X.C2380681I1f
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(int r25, long r26, long r28, long r30) {
                        /*
                            Method dump skipped, instructions count: 320
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1I1Z.LIZ(int, long, long, long):void");
                    }
                };
            } else {
                c2380681I1f.LIZIZ();
            }
            this.LJFF.addFirst(c2380681I1f);
            this.LJ = c2380681I1f;
            return;
        }
        this.LJFF.removeFirst();
        if (this.LJFF.isEmpty()) {
            c2380681I1fPeekFirst = this.LIZLLL;
        } else {
            c2380681I1fPeekFirst = this.LJFF.peekFirst();
        }
        this.LJ = c2380681I1fPeekFirst;
        if (c2380681I1fPeekFirst == null) {
            return;
        }
        c2380681I1fPeekFirst.LIZIZ();
    }
}
