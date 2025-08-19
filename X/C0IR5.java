package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0IR5, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IR5 {
    public final int LIZ;
    public int LIZIZ;
    public int LIZJ;

    public C0IR5() {
        this(0, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0IR5) {
            return CheckNpe.checkEqual(((C0IR5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HexagonalPoint:%s,%s,%s", LIZ());
    }

    public C0IR5(int i, int i2) {
        this.LIZ = (i2 & 1) != 0 ? 0 : i;
        this.LIZIZ = 0;
        this.LIZJ = 0;
    }
}
