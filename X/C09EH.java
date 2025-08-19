package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.09EH, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09EH {
    public int LIZ;
    public int LIZIZ;

    public C09EH() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C09EH) {
            return CheckNpe.checkEqual(((C09EH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PayResult:%s,%s", LIZ());
    }

    public C09EH(int i) {
        this.LIZ = 0;
        this.LIZIZ = 0;
    }
}
