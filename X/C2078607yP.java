package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07yP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2078607yP {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2078607yP) {
            return CheckNpe.checkEqual(((C2078607yP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MLVideoInnerLoadMoreInfo:%s,%s", LIZ());
    }

    public C2078607yP() {
        this(0, 0);
    }

    public C2078607yP(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
