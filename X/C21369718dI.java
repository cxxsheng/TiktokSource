package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18dI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21369718dI {
    public final int LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final List<C21371518da> LJFF;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ), this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21369718dI) {
            return CheckNpe.checkEqual(((C21369718dI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SlideModel:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C21369718dI(int i, boolean z, int i2, float f, float f2, List<C21371518da> fullPeriod) {
        Intrinsics.checkNotNullParameter(fullPeriod, "fullPeriod");
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = i2;
        this.LIZLLL = f;
        this.LJ = f2;
        this.LJFF = fullPeriod;
    }
}
