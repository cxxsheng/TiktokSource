package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0o41, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1462940o41 {
    public boolean LIZ;
    public int LIZIZ;
    public boolean LIZJ;

    public C1462940o41() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1462940o41) {
            return CheckNpe.checkEqual(((C1462940o41) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InteractEntranceCellLocalExtra:%s,%s,%s", LIZ());
    }

    public C1462940o41(int i) {
        this.LIZ = false;
        this.LIZIZ = 1;
        this.LIZJ = true;
    }
}
