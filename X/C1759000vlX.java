package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vlX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1759000vlX {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1759000vlX) {
            return CheckNpe.checkEqual(((C1759000vlX) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InnerGradientColor:%s,%s", LIZIZ());
    }

    public C1759000vlX(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }

    public static C1759000vlX LIZ(C1759000vlX c1759000vlX, int i) {
        int i2 = c1759000vlX.LIZ;
        c1759000vlX.getClass();
        return new C1759000vlX(i2, i);
    }
}
