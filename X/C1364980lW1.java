package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lW1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1364980lW1 implements C0LRA {
    public final List<C1364960lVz> LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1364980lW1) {
            return CheckNpe.checkEqual(((C1364980lW1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CompositeIndicatorState:%s,%s", LIZ());
    }

    public C1364980lW1(List<C1364960lVz> list, int i) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = list;
        this.LIZIZ = i;
    }
}
