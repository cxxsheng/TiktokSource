package X;

import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R31, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R31 {
    public final FilterBean LIZ;
    public final float LIZIZ;
    public final C0R72 LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0R31) {
            return CheckNpe.checkEqual(((C0R31) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FilterData:%s,%s,%s", LIZ());
    }

    public C0R31(FilterBean filterBean, float f, C0R72 source) {
        Intrinsics.checkNotNullParameter(filterBean, "filterBean");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = filterBean;
        this.LIZIZ = f;
        this.LIZJ = source;
    }
}
