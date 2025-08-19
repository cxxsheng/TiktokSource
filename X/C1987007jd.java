package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07jd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1987007jd {
    public final int LIZ;
    public final double LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Double.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1987007jd) {
            return CheckNpe.checkEqual(((C1987007jd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NetWorkStatus:%s,%s", LIZ());
    }

    public C1987007jd(int i, double d) {
        this.LIZ = i;
        this.LIZIZ = d;
    }
}
