package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0QjN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C682660QjN {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C682660QjN) {
            return CheckNpe.checkEqual(((C682660QjN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OnVisibilityChanged:%s,%s", LIZ());
    }

    public C682660QjN(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
