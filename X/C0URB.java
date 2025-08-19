package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0URB, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0URB implements C08TW {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0URB) {
            return CheckNpe.checkEqual(((C0URB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VisibilityEvent:%s", LIZ());
    }

    public C0URB(int i) {
        this.LIZ = i;
    }
}
