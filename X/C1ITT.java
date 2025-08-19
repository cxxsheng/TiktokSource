package X;

import android.util.Size;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1ITT, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1ITT {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public C1376540lof LIZLLL;
    public C1376530loe LJ;

    public C1ITT() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1ITT) {
            return CheckNpe.checkEqual(((C1ITT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EraseUploadSourceDagNet$UploadSourceTaskShareData:%s,%s,%s,%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return C0U2L.LIZ(this.LIZ, this.LIZLLL.LIZIZ);
    }

    public C1ITT(int i) {
        C1376540lof c1376540lof = new C1376540lof((Size) null, 3);
        C1376530loe c1376530loe = new C1376530loe(0);
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = "";
        this.LIZLLL = c1376540lof;
        this.LJ = c1376530loe;
    }
}
