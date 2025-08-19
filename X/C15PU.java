package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.15PU, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15PU implements C15PC {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C15PU) {
            return CheckNpe.checkEqual(((C15PU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FloatWindowState:%s,%s", LIZ());
    }

    public C15PU() {
        this(false, false);
    }

    public C15PU(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
