package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Lyu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C564890Lyu {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public C564890Lyu() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C564890Lyu) {
            return CheckNpe.checkEqual(((C564890Lyu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BaseDataFlowConfigWithSuspend:%s,%s,%s,%s", LIZ());
    }

    public C564890Lyu(int i) {
        this.LIZ = true;
        this.LIZIZ = true;
        this.LIZJ = true;
        this.LIZLLL = true;
    }
}
