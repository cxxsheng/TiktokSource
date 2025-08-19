package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LVZ, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LVZ {
    public final List<C0LVS> LIZ;
    public final List<C0LVS> LIZIZ;
    public final List<C0LVS> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0LVZ) {
            return CheckNpe.checkEqual(((C0LVZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RequestInfo:%s,%s,%s", LIZ());
    }

    public C0LVZ(List<C0LVS> removed, List<C0LVS> add, List<C0LVS> all) {
        Intrinsics.checkNotNullParameter(removed, "removed");
        Intrinsics.checkNotNullParameter(add, "add");
        Intrinsics.checkNotNullParameter(all, "all");
        this.LIZ = removed;
        this.LIZIZ = add;
        this.LIZJ = all;
    }
}
