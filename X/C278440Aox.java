package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Aox, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C278440Aox {
    public final int LIZ;
    public final int LIZIZ;
    public final List<Pair<Float, Float>> LIZJ;
    public final long LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C278440Aox) {
            return CheckNpe.checkEqual(((C278440Aox) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MoveInfo:%s,%s,%s,%s", LIZ());
    }

    public C278440Aox(int i, int i2, List<Pair<Float, Float>> list, long j) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = list;
        this.LIZLLL = j;
    }
}
