package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0EYH, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EYH {
    public final int LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0EYH) {
            return CheckNpe.checkEqual(((C0EYH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("KiwiBehaviorState:%s,%s", LIZ());
    }

    public C0EYH(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
