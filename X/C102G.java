package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.102G, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C102G {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C102G) {
            return CheckNpe.checkEqual(((C102G) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InsertTitleConfig:%s", LIZ());
    }

    public C102G() {
        this(true);
    }

    public C102G(boolean z) {
        this.LIZ = z;
    }
}
