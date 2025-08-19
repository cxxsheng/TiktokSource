package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17QE, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17QE {
    public final C21155217jn LIZ;
    public final long LIZIZ;
    public final List<Long> LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), this.LIZJ, Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C17QE) {
            return CheckNpe.checkEqual(((C17QE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RechargePreOrderData:%s,%s,%s,%s", LIZ());
    }

    public C17QE(C21155217jn entranceParams, long j, List<Long> diamondList, boolean z) {
        Intrinsics.checkNotNullParameter(entranceParams, "entranceParams");
        Intrinsics.checkNotNullParameter(diamondList, "diamondList");
        this.LIZ = entranceParams;
        this.LIZIZ = j;
        this.LIZJ = diamondList;
        this.LIZLLL = z;
    }
}
