package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0QlM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683890QlM {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C683890QlM) {
            return CheckNpe.checkEqual(((C683890QlM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIImageExpandStates:%s", LIZ());
    }

    public C683890QlM(boolean z) {
        this.LIZ = z;
    }
}
