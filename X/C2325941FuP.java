package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FuP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2325941FuP {
    public final C2324321Frn LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2325941FuP) {
            return CheckNpe.checkEqual(((C2325941FuP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TopFlowDataWrapper:%s,%s", LIZ());
    }

    public C2325941FuP(C2324321Frn card, boolean z) {
        Intrinsics.checkNotNullParameter(card, "card");
        this.LIZ = card;
        this.LIZIZ = z;
    }
}
