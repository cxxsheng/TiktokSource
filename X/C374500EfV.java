package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EfV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C374500EfV {
    public final List<String> LIZ;
    public final List<String> LIZIZ;
    public final List<C374520EfX> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C374500EfV) {
            return CheckNpe.checkEqual(((C374500EfV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TableDisplayData:%s,%s,%s", LIZ());
    }

    public C374500EfV(List<String> displayColumns, List<String> allColumns, List<C374520EfX> rows) {
        Intrinsics.checkNotNullParameter(displayColumns, "displayColumns");
        Intrinsics.checkNotNullParameter(allColumns, "allColumns");
        Intrinsics.checkNotNullParameter(rows, "rows");
        this.LIZ = displayColumns;
        this.LIZIZ = allColumns;
        this.LIZJ = rows;
    }
}
