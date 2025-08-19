package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13YN, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13YN {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;
    public long LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public final C1690440tyx LJIIZILJ;
    public boolean LJIJ;

    public final long LIZ() {
        long j = this.LJI;
        if (j <= 0) {
            long j2 = this.LJFF;
            if (j2 <= 0) {
                if (this.LJIILL) {
                    return -1L;
                }
                return this.LJIIIZ;
            }
            return j2;
        }
        return j;
    }

    public final long LIZIZ() {
        long j = this.LIZJ;
        if (j <= 0) {
            long j2 = this.LIZIZ;
            if (j2 <= 0) {
                return this.LJII;
            }
            return j2;
        }
        return j;
    }

    public final long LIZJ() {
        if (this.LJIIJJI > 0 && LIZ() > 0) {
            return Math.max(this.LJIIJJI, LIZ());
        }
        return -1L;
    }

    public C13YN(String sourceID) {
        Intrinsics.checkNotNullParameter(sourceID, "sourceID");
        this.LIZ = -1L;
        this.LIZIZ = -1L;
        this.LIZJ = -1L;
        this.LIZLLL = -1L;
        this.LJ = -1L;
        this.LJFF = -1L;
        this.LJI = -1L;
        this.LJII = -1L;
        this.LJIIIIZZ = -1L;
        this.LJIIIZ = -1L;
        this.LJIIJ = -1L;
        this.LJIIJJI = -1L;
        this.LJIIL = -1L;
        this.LJIILIIL = -1L;
        this.LJIILJJIL = -1L;
        this.LJIIZILJ = new C1690440tyx();
    }
}
