package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.09Kh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2396009Kh {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2396009Kh) {
            return CheckNpe.checkEqual(((C2396009Kh) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TheaterRecommendColumnConfig:%s,%s,%s", LIZ());
    }

    public C2396009Kh() {
        this(2, 8, 16);
    }

    public C2396009Kh(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
