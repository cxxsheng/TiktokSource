package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;

/* renamed from: X.034N, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C034N {
    public final boolean LIZ;
    public final int LIZIZ;
    public final List<Pair<String, String>> LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C034N) {
            return CheckNpe.checkEqual(((C034N) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ResponseBundle:%s,%s,%s,%s", LIZ());
    }

    public C034N(boolean z, int i, List<Pair<String, String>> list, String str) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = list;
        this.LIZLLL = str;
    }
}
