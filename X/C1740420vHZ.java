package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vHZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1740420vHZ {
    public final InterfaceC1741420vJB LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1740420vHZ) {
            return CheckNpe.checkEqual(((C1740420vHZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RefreshIndicatorEvent:%s,%s", LIZ());
    }

    public C1740420vHZ(InterfaceC1741420vJB indicator, String source) {
        Intrinsics.checkNotNullParameter(indicator, "indicator");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = indicator;
        this.LIZIZ = source;
    }
}
