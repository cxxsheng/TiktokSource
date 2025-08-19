package X;

import android.graphics.Point;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Cd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19248810Cd implements InterfaceC2202871B3i {
    public static final C19248810Cd LJ = new C19248810Cd(0, 0, 0, new Point(0, 0));
    public final int LIZ;
    public final int LIZIZ;
    public final Point LIZJ;
    public final int LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19248810Cd) {
            return CheckNpe.checkEqual(((C19248810Cd) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SecondaryPageGridInfo:%s,%s,%s,%s", LIZJ());
    }

    @Override // X.InterfaceC2202871B3i
    public final int LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2202871B3i
    public final int getLoopCount() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2202871B3i
    public final C2208011BNc LIZIZ(int i) {
        C192432109z c192432109z = C192432109z.LJ;
        int iIntValue = c192432109z.LIZIZ.get(this.LIZLLL).getFirst().intValue();
        int iIntValue2 = c192432109z.LIZIZ.get(this.LIZLLL).getSecond().intValue();
        C2384211IEu.LIZIZ.LJFF(c192432109z.LIZ);
        return new C2208011BNc(iIntValue, iIntValue2);
    }

    public C19248810Cd(int i, int i2, int i3, Point middlePos) {
        Intrinsics.checkNotNullParameter(middlePos, "middlePos");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = middlePos;
        this.LIZLLL = i3;
    }
}
