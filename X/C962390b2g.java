package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b2g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962390b2g {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C962390b2g) {
            return CheckNpe.checkEqual(((C962390b2g) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PendantConfig:%s", LIZ());
    }

    public C962390b2g() {
        this(false);
    }

    public C962390b2g(boolean z) {
        this.LIZ = z;
    }
}
