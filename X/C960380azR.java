package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0azR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960380azR {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960380azR) {
            return CheckNpe.checkEqual(((C960380azR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyC2GestureStatus:%s", LIZ());
    }

    public C960380azR(boolean z) {
        this.LIZ = z;
    }
}
