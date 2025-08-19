package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G3Z, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G3Z {
    public final C1G3F<?, ?> LIZ;
    public final C1G3F<?, ?> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1G3Z) {
            return CheckNpe.checkEqual(((C1G3Z) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NodePair:%s,%s", LIZ());
    }

    public C1G3Z(C1G3F<?, ?> first, C1G3F<?, ?> second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        this.LIZ = first;
        this.LIZIZ = second;
    }
}
