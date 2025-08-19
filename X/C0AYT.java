package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0AYT, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AYT {
    public static final /* synthetic */ int LIZLLL = 0;
    public final int LIZ;
    public final int LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0AYT) {
            return CheckNpe.checkEqual(((C0AYT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SinghotInfo:%s,%s,%s", LIZ());
    }

    public C0AYT(int i, int i2, long j) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
    }
}
