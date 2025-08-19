package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LR7, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LR7 {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0LR7) {
            return CheckNpe.checkEqual(((C0LR7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DeletePoiUserRateEvent:%s,%s", LIZ());
    }

    public C0LR7(String awemeId, String rateId) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(rateId, "rateId");
        this.LIZ = awemeId;
        this.LIZIZ = rateId;
    }
}
