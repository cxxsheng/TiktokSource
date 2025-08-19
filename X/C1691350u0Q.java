package X;

import com.ss.android.ugc.aweme.payment.trackevent.CeButtonStatus;
import com.ss.android.ugc.aweme.payment.trackevent.CePaidEntrance;
import com.ss.android.ugc.aweme.payment.trackevent.CeWatchStatus;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u0Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1691350u0Q {
    public final CeButtonStatus LIZ;
    public final CeWatchStatus LIZIZ;
    public final CePaidEntrance LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1691350u0Q) {
            return CheckNpe.checkEqual(((C1691350u0Q) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CeButtonInfo:%s,%s,%s,%s", LIZ());
    }

    public C1691350u0Q(CeButtonStatus buttonStatus, CeWatchStatus watchStatus, CePaidEntrance paidEntrance, boolean z) {
        Intrinsics.checkNotNullParameter(buttonStatus, "buttonStatus");
        Intrinsics.checkNotNullParameter(watchStatus, "watchStatus");
        Intrinsics.checkNotNullParameter(paidEntrance, "paidEntrance");
        this.LIZ = buttonStatus;
        this.LIZIZ = watchStatus;
        this.LIZJ = paidEntrance;
        this.LIZLLL = z;
    }
}
