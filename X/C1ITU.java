package X;

import android.util.Size;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1ITU, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1ITU {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public C1376540lof LIZLLL;
    public C1376500lob LJ;
    public C1376530loe LJFF;
    public C420450GTw LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public C745600T6l LJIIJ;

    public C1ITU() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1ITU) {
            return CheckNpe.checkEqual(((C1ITU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EnhanceAipDagNet$EnhanceAipShareData:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return C0U2L.LIZ(this.LIZ, this.LIZLLL.LIZIZ);
    }

    public C1ITU(int i) {
        C1376540lof c1376540lof = new C1376540lof((Size) null, 3);
        int i2 = 0;
        C1376500lob c1376500lob = new C1376500lob(i2);
        C1376530loe c1376530loe = new C1376530loe(i2);
        C420450GTw c420450GTw = new C420450GTw(i2);
        C745600T6l c745600T6l = new C745600T6l();
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = "";
        this.LIZLLL = c1376540lof;
        this.LJ = c1376500lob;
        this.LJFF = c1376530loe;
        this.LJI = c420450GTw;
        this.LJII = "";
        this.LJIIIIZZ = "";
        this.LJIIIZ = "";
        this.LJIIJ = c745600T6l;
    }
}
