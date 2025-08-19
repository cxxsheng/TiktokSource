package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17k5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21157017k5 {
    public final AbstractC21156117jw LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RechargeSelectedDealLog:%s", this.LIZ);
    }

    public C21157017k5(AbstractC21156117jw deal) {
        Intrinsics.checkNotNullParameter(deal, "deal");
        this.LIZ = deal;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21157017k5)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C21157017k5) obj).LIZ}, new Object[]{this.LIZ});
    }
}
