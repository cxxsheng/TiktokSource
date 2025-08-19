package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0R9t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C695500R9t {
    public final int LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C695500R9t) {
            return CheckNpe.checkEqual(((C695500R9t) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VeBlurFlag:%s,%s", LIZ());
    }

    public C695500R9t() {
        this(-1, false);
    }

    public C695500R9t(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
