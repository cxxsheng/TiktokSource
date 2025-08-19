package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0axS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959150axS {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959150axS) {
            return CheckNpe.checkEqual(((C959150axS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HandleScrollConflictConfig:%s", LIZ());
    }

    public C959150axS() {
        this(true);
    }

    public C959150axS(boolean z) {
        this.LIZ = z;
    }
}
