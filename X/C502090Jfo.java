package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jfo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C502090Jfo {
    public final boolean LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C502090Jfo) {
            return CheckNpe.checkEqual(((C502090Jfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FmpCalculator$ChangeInfo:%s,%s,%s", LIZ());
    }

    public C502090Jfo(boolean z, int i, String extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = extra;
    }
}
