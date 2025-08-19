package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tlq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1682310tlq {
    public final Aweme LIZ;
    public final double LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Double.valueOf(this.LIZIZ), this.LIZJ, Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1682310tlq) {
            return CheckNpe.checkEqual(((C1682310tlq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FamiliarCardInsertConfig:%s,%s,%s,%s", LIZ());
    }

    public C1682310tlq(Aweme aweme, double d, String businessId, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        this.LIZ = aweme;
        this.LIZIZ = d;
        this.LIZJ = businessId;
        this.LIZLLL = z;
    }
}
