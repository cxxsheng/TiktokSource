package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nwt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1458520nwt {
    public final C1475750oOg LIZ;
    public final C1458550nww LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1458520nwt) {
            return CheckNpe.checkEqual(((C1458520nwt) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ZipResponse:%s,%s", LIZ());
    }

    public C1458520nwt(C1475750oOg totalDiamondResponse, C1458550nww diamondRankListResponse) {
        Intrinsics.checkNotNullParameter(totalDiamondResponse, "totalDiamondResponse");
        Intrinsics.checkNotNullParameter(diamondRankListResponse, "diamondRankListResponse");
        this.LIZ = totalDiamondResponse;
        this.LIZIZ = diamondRankListResponse;
    }
}
