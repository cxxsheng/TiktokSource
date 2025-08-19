package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0uZa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1713150uZa {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1713150uZa) {
            return CheckNpe.checkEqual(((C1713150uZa) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VisibleState:%s,%s", LIZ());
    }

    public C1713150uZa() {
        this(false, false);
    }

    public C1713150uZa(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
