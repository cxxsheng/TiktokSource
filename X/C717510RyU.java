package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0RyU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C717510RyU {
    public static final C717510RyU LIZJ = new C717510RyU(false, false);
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C717510RyU) {
            return CheckNpe.checkEqual(((C717510RyU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShouldSkipExtractCoverResult:%s,%s", LIZ());
    }

    public C717510RyU(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
