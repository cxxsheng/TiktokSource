package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Z7N, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z7N {
    public final int LIZ;
    public final int LIZIZ;
    public int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0Z7N) {
            return CheckNpe.checkEqual(((C0Z7N) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BaseLoadmoreInfo:%s,%s", LIZ());
    }

    public C0Z7N(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
