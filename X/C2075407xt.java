package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07xt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2075407xt {
    public final int LIZ;
    public final Pair<Integer, Integer> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2075407xt) {
            return CheckNpe.checkEqual(((C2075407xt) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MultiSegmentMaskParams:%s,%s", LIZ());
    }

    public C2075407xt(int i, Pair<Integer, Integer> colors) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        this.LIZ = i;
        this.LIZIZ = colors;
    }
}
