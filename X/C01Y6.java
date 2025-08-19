package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Y6, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01Y6 {
    public final boolean LIZ = true;
    public final String LIZIZ = "AllSupportChecker";
    public final long LIZJ = 0;
    public final String LIZLLL = "";
    public final int LJ = 0;
    public final String LJFF = "";

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Long.valueOf(this.LIZJ), this.LIZLLL, Integer.valueOf(this.LJ), this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01Y6) {
            return CheckNpe.checkEqual(((C01Y6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoCheckInfo:%s,%s,%s,%s,%s,%s", LIZ());
    }
}
