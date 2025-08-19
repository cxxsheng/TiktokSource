package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0qXG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1557950qXG {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public final boolean LJ;
    public String LJFF;
    public final String LJI;
    public int LJII;
    public int LJIIIIZZ;
    public boolean LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;

    public C1557950qXG() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), this.LJFF, this.LJI, Integer.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), Boolean.valueOf(this.LJIIIZ), this.LJIIJ, this.LJIIJJI, this.LJIIL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1557950qXG) {
            return CheckNpe.checkEqual(((C1557950qXG) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdRouterParams$DownloadData:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1557950qXG(int i) {
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = "";
        this.LIZLLL = false;
        this.LJ = false;
        this.LJFF = "";
        this.LJI = "";
        this.LJII = 0;
        this.LJIIIIZZ = 0;
        this.LJIIIZ = false;
        this.LJIIJ = "";
        this.LJIIJJI = "";
        this.LJIIL = "";
    }
}
