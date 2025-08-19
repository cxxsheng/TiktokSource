package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FWQ, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FWQ {
    public final long LIZ;
    public final Set<Integer> LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0FWQ) {
            return CheckNpe.checkEqual(((C0FWQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecentDeleteUpdateOuterDataEvent:%s,%s,%s,%s", LIZ());
    }

    public C0FWQ(long j, Set<Integer> restoreWorkType, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(restoreWorkType, "restoreWorkType");
        this.LIZ = j;
        this.LIZIZ = restoreWorkType;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
