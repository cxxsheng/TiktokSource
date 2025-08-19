package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lWI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1365150lWI {
    public final C1368230lbG LIZ;
    public final C1368230lbG LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1365150lWI) {
            return CheckNpe.checkEqual(((C1365150lWI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FilterInfoEvent:%s,%s", LIZ());
    }

    public C1365150lWI(C1368230lbG from, C1368230lbG to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        this.LIZ = from;
        this.LIZIZ = to;
    }
}
