package X;

import com.ss.android.ugc.aweme.commerce.sdk.markanchor.model.AggregatedTerm;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ct9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1033360ct9 {
    public final AggregatedTerm LIZ;
    public final boolean LIZIZ;
    public final InterfaceC1033310ct4 LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1033360ct9) {
            return CheckNpe.checkEqual(((C1033360ct9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TagItemData:%s,%s,%s", LIZ());
    }

    public C1033360ct9(AggregatedTerm aggregatedTerm, boolean z, C1033300ct3 listener) {
        Intrinsics.checkNotNullParameter(aggregatedTerm, "aggregatedTerm");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = aggregatedTerm;
        this.LIZIZ = z;
        this.LIZJ = listener;
    }
}
