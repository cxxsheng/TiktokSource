package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Rta, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C714470Rta {
    public final int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public boolean LJI;
    public double LJII;
    public String LJIIIIZZ;
    public boolean LJIIIZ;
    public double LJIIJ;
    public double LJIIJJI;

    public C714470Rta() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Double.valueOf(this.LJII), this.LJIIIIZZ, Boolean.valueOf(this.LJIIIZ), Double.valueOf(this.LJIIJ), Double.valueOf(this.LJIIJJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C714470Rta) {
            return CheckNpe.checkEqual(((C714470Rta) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VEMusicParamCache:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C714470Rta(int i) {
        this.LIZ = -1;
        this.LIZIZ = 0;
        this.LIZJ = 0;
        this.LIZLLL = 0;
        this.LJ = 0;
        this.LJFF = 0;
        this.LJI = false;
        this.LJII = 0.0d;
        this.LJIIIIZZ = "";
        this.LJIIIZ = false;
        this.LJIIJ = 0.0d;
        this.LJIIJJI = 0.0d;
    }
}
