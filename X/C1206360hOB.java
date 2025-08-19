package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0hOB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1206360hOB {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1206360hOB) {
            return CheckNpe.checkEqual(((C1206360hOB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SelectConfig:%s,%s", LIZ());
    }

    public C1206360hOB(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
