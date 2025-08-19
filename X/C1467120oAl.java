package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0oAl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1467120oAl {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1467120oAl) {
            return CheckNpe.checkEqual(((C1467120oAl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Size:%s,%s", LIZ());
    }

    public C1467120oAl(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
