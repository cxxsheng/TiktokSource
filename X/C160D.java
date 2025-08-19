package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.160D, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C160D {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    public C160D() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C160D) {
            return CheckNpe.checkEqual(((C160D) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RoutePlanResults:%s,%s,%s,%s", LIZ());
    }

    public C160D(int i) {
        this.LIZ = -1;
        this.LIZIZ = -1;
        this.LIZJ = -1;
        this.LIZLLL = -1;
    }
}
