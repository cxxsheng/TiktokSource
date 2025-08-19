package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.04Jk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1119704Jk {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1119704Jk) {
            return CheckNpe.checkEqual(((C1119704Jk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ViewConfig:%s,%s", LIZ());
    }

    public C1119704Jk() {
        this(0, 0);
    }

    public C1119704Jk(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
