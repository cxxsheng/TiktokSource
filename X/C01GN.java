package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01GN, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01GN {
    public final int LIZ;
    public final boolean LIZIZ;

    public C01GN() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01GN) {
            return CheckNpe.checkEqual(((C01GN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DeleteIconConfig:%s,%s", LIZ());
    }

    public C01GN(int i) {
        this.LIZ = 0;
        this.LIZIZ = true;
    }
}
