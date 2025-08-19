package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01J2, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01J2 {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public C01J2() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01J2) {
            return CheckNpe.checkEqual(((C01J2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MomentEditTitleBarStates:%s,%s", LIZ());
    }

    public C01J2(int i) {
        this.LIZ = true;
        this.LIZIZ = true;
    }
}
