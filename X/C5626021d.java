package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.Set;

/* renamed from: X.021d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5626021d {
    public final Set<Integer> LIZ;
    public final Object LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5626021d) {
            return CheckNpe.checkEqual(((C5626021d) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DataClassifyQuery:%s,%s,%s", LIZ());
    }

    public C5626021d(Set<Integer> set, Object obj, int i) {
        this.LIZ = set;
        this.LIZIZ = obj;
        this.LIZJ = i;
    }
}
