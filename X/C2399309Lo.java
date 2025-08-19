package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Lo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2399309Lo {
    public final String LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2399309Lo) {
            return CheckNpe.checkEqual(((C2399309Lo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FilterCategoryRequest:%s,%s", LIZ());
    }

    public C2399309Lo(String filterPageId, int i) {
        Intrinsics.checkNotNullParameter(filterPageId, "filterPageId");
        this.LIZ = filterPageId;
        this.LIZIZ = i;
    }
}
