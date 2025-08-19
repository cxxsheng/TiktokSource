package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07k8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1990107k8 {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1990107k8) {
            return CheckNpe.checkEqual(((C1990107k8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MultiMatchSuccessEvent:%s", LIZ());
    }

    public C1990107k8(boolean z) {
        this.LIZ = z;
    }
}
