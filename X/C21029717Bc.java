package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Bc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21029717Bc {
    public final int LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final C776820USn LIZLLL;
    public final InterfaceC961560b1L LJ;
    public final int LJFF;
    public final int LJI;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), this.LIZLLL, this.LJ, Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21029717Bc) {
            return CheckNpe.checkEqual(((C21029717Bc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PkBarLayoutParams:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C21029717Bc(int i, int i2, boolean z, C776820USn fixParam, InterfaceC961560b1L floatOffset, int i3, int i4) {
        Intrinsics.checkNotNullParameter(fixParam, "fixParam");
        Intrinsics.checkNotNullParameter(floatOffset, "floatOffset");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = z;
        this.LIZLLL = fixParam;
        this.LJ = floatOffset;
        this.LJFF = i3;
        this.LJI = i4;
    }
}
