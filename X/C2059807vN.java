package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* renamed from: X.07vN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2059807vN {
    public final Set<String> LIZ;
    public final List<String> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2059807vN) {
            return CheckNpe.checkEqual(((C2059807vN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LabelPack:%s,%s", LIZ());
    }

    public C2059807vN(List list, Set set) {
        this.LIZ = set;
        this.LIZIZ = list;
    }
}
