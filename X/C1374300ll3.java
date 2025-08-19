package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ll3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1374300ll3 {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1374300ll3) {
            return CheckNpe.checkEqual(((C1374300ll3) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniSmartBeautyStates:%s,%s", LIZIZ());
    }

    public C1374300ll3(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }

    public static C1374300ll3 LIZ(C1374300ll3 c1374300ll3, boolean z, boolean z2, int i) {
        if ((i & 1) != 0) {
            z = c1374300ll3.LIZ;
        }
        if ((i & 2) != 0) {
            z2 = c1374300ll3.LIZIZ;
        }
        c1374300ll3.getClass();
        return new C1374300ll3(z, z2);
    }
}
