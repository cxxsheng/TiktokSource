package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0ybw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1868370ybw {
    public final String LIZ;
    public final float LIZIZ;
    public final CopyOnWriteArrayList<InterfaceC1869030yd0> LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final Double LJII;
    public final Double LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;

    public C1868370ybw() {
        this(null, 0.0f, null, false, false, null, false, false, 8191);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), this.LJII, this.LJIIIIZZ, Boolean.valueOf(this.LJIIIZ), Boolean.valueOf(this.LJIIJ), Boolean.valueOf(this.LJIIJJI), Boolean.valueOf(this.LJIIL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1868370ybw) {
            return CheckNpe.checkEqual(((C1868370ybw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TempoViewLoadConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1868370ybw(String str, float f, String str2, boolean z, boolean z2, Double d, boolean z3, boolean z4, int i) {
        str = (i & 1) != 0 ? null : str;
        f = (i & 2) != 0 ? 1.0f : f;
        str2 = (i & 8) != 0 ? null : str2;
        z = (i & 16) != 0 ? false : z;
        z2 = (i & 64) != 0 ? false : z2;
        d = (i & 128) != 0 ? null : d;
        z3 = (i & 1024) != 0 ? false : z3;
        z4 = (i & 4096) != 0 ? false : z4;
        this.LIZ = str;
        this.LIZIZ = f;
        this.LIZJ = null;
        this.LIZLLL = str2;
        this.LJ = z;
        this.LJFF = false;
        this.LJI = z2;
        this.LJII = d;
        this.LJIIIIZZ = null;
        this.LJIIIZ = false;
        this.LJIIJ = z3;
        this.LJIIJJI = false;
        this.LJIIL = z4;
    }
}
