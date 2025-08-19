package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14Oj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20299814Oj {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public C20299814Oj() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20299814Oj) {
            return CheckNpe.checkEqual(((C20299814Oj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MLFeedJXAnchorOptConfig:%s,%s,%s", LIZ());
    }

    public C20299814Oj(int i) {
        this.LIZ = true;
        this.LIZIZ = true;
        this.LIZJ = true;
    }
}
