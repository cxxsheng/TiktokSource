package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0fZn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1136680fZn {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1136680fZn) {
            return CheckNpe.checkEqual(((C1136680fZn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayletPendantCountDownEvent:%s", LIZ());
    }

    public C1136680fZn(boolean z) {
        this.LIZ = z;
    }
}
