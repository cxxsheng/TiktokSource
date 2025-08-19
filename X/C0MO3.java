package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0MO3, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MO3 {
    public int LIZ;
    public int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0MO3) {
            return CheckNpe.checkEqual(((C0MO3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Size:%s,%s", LIZ());
    }

    public C0MO3() {
        this(-1, -1);
    }

    public C0MO3(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
