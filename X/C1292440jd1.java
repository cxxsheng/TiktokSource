package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0jd1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292440jd1 {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1292440jd1) {
            return CheckNpe.checkEqual(((C1292440jd1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECThreadPriorityHandler$State:%s,%s", LIZ());
    }

    public C1292440jd1(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
