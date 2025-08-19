package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01GQ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01GQ {
    public final int LIZ;
    public final boolean LIZIZ;

    public C01GQ() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01GQ) {
            return CheckNpe.checkEqual(((C01GQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EditIconConfig:%s,%s", LIZ());
    }

    public C01GQ(int i) {
        this.LIZ = 0;
        this.LIZIZ = true;
    }
}
