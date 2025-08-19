package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Z9L, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z9L {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;

    public C0Z9L() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0Z9L) {
            return CheckNpe.checkEqual(((C0Z9L) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ExactlyHeightInfo:%s,%s,%s,%s,%s", LIZ());
    }

    public C0Z9L(int i) {
        this.LIZ = -1;
        this.LIZIZ = -1;
        this.LIZJ = 0;
        this.LIZLLL = 0;
        this.LJ = 0;
    }
}
