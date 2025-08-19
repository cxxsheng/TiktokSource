package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.049n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10940049n {
    public final int LIZ;
    public final Pair<Integer, Integer> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C10940049n) {
            return CheckNpe.checkEqual(((C10940049n) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TeenMultiSegmentMaskParams:%s,%s", LIZ());
    }

    public C10940049n(int i, Pair<Integer, Integer> colors) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        this.LIZ = i;
        this.LIZIZ = colors;
    }
}
