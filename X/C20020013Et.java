package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Et, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20020013Et {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20020013Et) {
            return CheckNpe.checkEqual(((C20020013Et) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SmartFilterManager$SimpleDoublePartFilter$Companion$FindPartResult:%s,%s,%s", LIZ());
    }

    public C20020013Et(String op, String part1, String part2) {
        Intrinsics.checkNotNullParameter(op, "op");
        Intrinsics.checkNotNullParameter(part1, "part1");
        Intrinsics.checkNotNullParameter(part2, "part2");
        this.LIZ = op;
        this.LIZIZ = part1;
        this.LIZJ = part2;
    }
}
