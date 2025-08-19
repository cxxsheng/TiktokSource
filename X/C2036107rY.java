package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07rY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2036107rY {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ = 18;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2036107rY) {
            return CheckNpe.checkEqual(((C2036107rY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TitleUI:%s,%s,%s", LIZ());
    }

    public C2036107rY(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
