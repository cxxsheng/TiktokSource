package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.Set;

/* renamed from: X.0VRR, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VRR {
    public static final C801930VRc LJI = new Object() { // from class: X.0VRc
    };
    public final boolean LIZ;
    public final Set<String> LIZIZ;
    public final Set<String> LIZJ;
    public final boolean LIZLLL;
    public final Set<String> LJ;
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL), this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0VRR) {
            return CheckNpe.checkEqual(((C0VRR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RequestUseCellularConfig:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C0VRR(boolean z, Set<String> set, Set<String> set2, boolean z2, Set<String> set3, String str) {
        this.LIZ = z;
        this.LIZIZ = set;
        this.LIZJ = set2;
        this.LIZLLL = z2;
        this.LJ = set3;
        this.LJFF = str;
    }
}
