package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.060L, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C060L {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C060L) {
            return CheckNpe.checkEqual(((C060L) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReloadEvent:%s,%s", LIZ());
    }

    public C060L(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
