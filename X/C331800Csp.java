package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Csp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C331800Csp {
    public float LIZ;
    public float LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    public C331800Csp() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C331800Csp) {
            return CheckNpe.checkEqual(((C331800Csp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SharedUIVariables:%s,%s,%s,%s", LIZ());
    }

    public C331800Csp(int i) {
        this.LIZ = 0.0f;
        this.LIZIZ = 0.0f;
        this.LIZJ = 0;
        this.LIZLLL = 0;
    }
}
