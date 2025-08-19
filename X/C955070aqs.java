package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0aqs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C955070aqs {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public C955070aqs() {
        this(0, 0, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C955070aqs) {
            return CheckNpe.checkEqual(((C955070aqs) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ContainerConfig:%s,%s,%s", LIZ());
    }

    public C955070aqs(int i, int i2, int i3) {
        i = (i3 & 1) != 0 ? -1 : i;
        i2 = (i3 & 2) != 0 ? -1 : i2;
        int i4 = (i3 & 4) == 0 ? 0 : -1;
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i4;
    }
}
