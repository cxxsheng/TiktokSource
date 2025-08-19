package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UkX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785300UkX {
    public final int LIZ;
    public final double LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Double.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C785300UkX) {
            return CheckNpe.checkEqual(((C785300UkX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameDetailLynxLayoutStyle:%s,%s", LIZ());
    }

    public C785300UkX(int i, double d) {
        this.LIZ = i;
        this.LIZIZ = d;
    }
}
