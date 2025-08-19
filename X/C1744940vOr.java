package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vOr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744940vOr {
    public int LIZ;
    public int LIZIZ;

    public C1744940vOr() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1744940vOr) {
            return CheckNpe.checkEqual(((C1744940vOr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImageExtData:%s,%s", LIZ());
    }

    public C1744940vOr(int i) {
        this.LIZ = -1;
        this.LIZIZ = -1;
    }
}
