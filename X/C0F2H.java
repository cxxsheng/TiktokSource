package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0F2H, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F2H {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0F2H) {
            return CheckNpe.checkEqual(((C0F2H) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LazyLayoutBeyondBoundsInfo$Interval:%s,%s", LIZ());
    }

    public C0F2H(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        if (i >= 0) {
            if (i2 >= i) {
                return;
            }
            "end index greater than start".toString();
            throw new IllegalArgumentException("end index greater than start");
        }
        "negative start index".toString();
        throw new IllegalArgumentException("negative start index");
    }
}
