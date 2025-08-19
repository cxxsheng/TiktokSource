package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Btq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C306950Btq implements InterfaceC306970Bts {
    public String LIZ = "";
    public boolean LIZIZ;
    public boolean LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public boolean LJI;
    public int LJII;
    public int LJIIIIZZ;

    public static long LIZ() {
        int i;
        if (C294920BaR.LJIIJ().LIZJ) {
            i = C294920BaR.LJIIJ().LIZ;
        } else if (C294920BaR.LJII().LIZJ) {
            i = C294920BaR.LJII().LIZ;
        } else if (C294920BaR.LIZ().LIZJ) {
            i = C294920BaR.LIZ().LIZ;
        } else {
            return 0L;
        }
        return i;
    }

    public static long LIZIZ() {
        int i;
        if (C294920BaR.LJIIJ().LIZJ) {
            i = C294920BaR.LJIIJ().LIZIZ;
        } else if (C294920BaR.LJII().LIZJ) {
            i = C294920BaR.LJII().LIZIZ;
        } else if (C294920BaR.LIZ().LIZJ) {
            i = C294920BaR.LIZ().LIZIZ;
        } else {
            return 0L;
        }
        return i;
    }

    public final C306950Btq LIZLLL() {
        C306950Btq c306950Btq = new C306950Btq();
        c306950Btq.LIZ = this.LIZ;
        c306950Btq.LIZIZ = this.LIZIZ;
        c306950Btq.LIZJ = this.LIZJ;
        c306950Btq.LIZLLL = this.LIZLLL;
        c306950Btq.LJ = this.LJ;
        c306950Btq.LJFF = this.LJFF;
        c306950Btq.LJI = this.LJI;
        c306950Btq.LJII = this.LJII;
        c306950Btq.LJIIIIZZ = this.LJIIIIZZ;
        return c306950Btq;
    }

    public final void LIZJ(C306950Btq params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params.LIZ;
        this.LIZIZ = params.LIZIZ;
        this.LIZJ = params.LIZJ;
        this.LIZLLL = params.LIZLLL;
        this.LJ = params.LJ;
        this.LJFF = params.LJFF;
        this.LJI = params.LJI;
        this.LJII = params.LJII;
        this.LJIIIIZZ = params.LJIIIIZZ;
    }
}
