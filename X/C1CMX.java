package X;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CMX, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CMX {
    public float[] LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public boolean LJFF;
    public int LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;

    public final int hashCode() {
        return this.LIZJ + this.LIZLLL + ((int) (((this.LJI + this.LJ) + this.LIZIZ) / 3));
    }

    public C1CMX(float[] outerRadii) {
        Intrinsics.checkNotNullParameter(outerRadii, "outerRadii");
        this.LIZ = outerRadii;
        this.LIZIZ = 0;
        this.LIZJ = 0;
        this.LIZLLL = 0;
        this.LJ = 0;
        this.LJFF = false;
        this.LJI = 0;
        this.LJII = false;
        this.LJIIIIZZ = false;
        this.LJIIIZ = false;
        this.LJIIJ = false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1CMX)) {
            return false;
        }
        C1CMX c1cmx = (C1CMX) obj;
        if (c1cmx.LIZIZ != this.LIZIZ || c1cmx.LJ != this.LJ || c1cmx.LIZJ != this.LIZJ || c1cmx.LIZLLL != this.LIZLLL || c1cmx.LJI != this.LJI || c1cmx.LJFF != this.LJFF || !Arrays.equals(c1cmx.LIZ, this.LIZ)) {
            return false;
        }
        return true;
    }
}
