package X;

import com.ss.android.ugc.aweme.payment.trackevent.CeSaleType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ezK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1114070ezK {
    public final String LIZ;
    public final int LIZIZ;
    public final CeSaleType LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1114070ezK) {
            return CheckNpe.checkEqual(((C1114070ezK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoPaySuccessEvent:%s,%s,%s", LIZ());
    }

    public C1114070ezK(String containerId, int i, CeSaleType saleType) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(saleType, "saleType");
        this.LIZ = containerId;
        this.LIZIZ = i;
        this.LIZJ = saleType;
    }
}
