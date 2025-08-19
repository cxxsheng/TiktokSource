package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0US2, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0US2 {
    public String LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final int LJFF;

    public C0US2() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ, Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0US2) {
            return CheckNpe.checkEqual(((C0US2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdRouterParams$OpenUrlData:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C0US2(int i) {
        this.LIZ = "";
        this.LIZIZ = false;
        this.LIZJ = "";
        this.LIZLLL = false;
        this.LJ = true;
        this.LJFF = 0;
    }
}
