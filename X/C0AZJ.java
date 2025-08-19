package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AZJ, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AZJ {
    public final boolean LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0AZJ) {
            return CheckNpe.checkEqual(((C0AZJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UnionPopViewVisible:%s,%s", LIZ());
    }

    public C0AZJ(boolean z, String identity) {
        Intrinsics.checkNotNullParameter(identity, "identity");
        this.LIZ = z;
        this.LIZIZ = identity;
    }
}
