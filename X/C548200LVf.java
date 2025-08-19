package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LVf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C548200LVf {
    public final List<C548230LVi> LIZ;
    public final List<C548230LVi> LIZIZ;
    public final List<C548230LVi> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C548200LVf) {
            return CheckNpe.checkEqual(((C548200LVf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RequestInfo:%s,%s,%s", LIZ());
    }

    public C548200LVf(List<C548230LVi> removed, List<C548230LVi> add, List<C548230LVi> all) {
        Intrinsics.checkNotNullParameter(removed, "removed");
        Intrinsics.checkNotNullParameter(add, "add");
        Intrinsics.checkNotNullParameter(all, "all");
        this.LIZ = removed;
        this.LIZIZ = add;
        this.LIZJ = all;
    }
}
