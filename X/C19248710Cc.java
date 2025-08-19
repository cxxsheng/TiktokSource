package X;

import android.graphics.Point;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Cc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19248710Cc implements InterfaceC2202871B3i {
    public static final C19248710Cc LJ = new C19248710Cc(3, 7, 0, new Point(6, 6));
    public static final C19248710Cc LJFF = new C19248710Cc(3, 7, 1, new Point(6, 6));
    public static final C19248710Cc LJI = new C19248710Cc(3, 8, 2, new Point(7, 6));
    public static final C19248710Cc LJII = new C19248710Cc(3, 8, 3, new Point(7, 6));
    public static final C19248710Cc LJIIIIZZ = new C19248710Cc(3, 7, 4, new Point(6, 4));
    public static final C19248710Cc LJIIIZ = new C19248710Cc(3, 7, 5, new Point(6, 4));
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
        if (obj instanceof C19248710Cc) {
            return CheckNpe.checkEqual(((C19248710Cc) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MainPageGridInfo:%s,%s,%s,%s", LIZJ());
    }

    @Override // X.InterfaceC2202871B3i
    public final int LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2202871B3i
    public final int getLoopCount() {
        return this.LIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0049  */
    @Override // X.InterfaceC2202871B3i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C2208011BNc LIZIZ(int r7) {
        /*
            r6 = this;
            boolean r0 = X.C10AX.LIZ()
            if (r7 != 0) goto L3d
            X.109z r5 = X.C192432109z.LIZJ
        L8:
            X.1BNc r4 = new X.1BNc
            java.util.List<kotlin.Pair<java.lang.Integer, java.lang.Integer>> r1 = r5.LIZIZ
            int r0 = r6.LIZLLL
            java.lang.Object r0 = r1.get(r0)
            kotlin.Pair r0 = (kotlin.Pair) r0
            java.lang.Object r0 = r0.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r3 = r0.intValue()
            java.util.List<kotlin.Pair<java.lang.Integer, java.lang.Integer>> r1 = r5.LIZIZ
            int r0 = r6.LIZLLL
            java.lang.Object r0 = r1.get(r0)
            kotlin.Pair r0 = (kotlin.Pair) r0
            java.lang.Object r0 = r0.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r2 = r0.intValue()
            X.1IEu r1 = X.C2384211IEu.LIZIZ
            java.lang.String r0 = r5.LIZ
            r1.LJFF(r0)
            r4.<init>(r3, r2)
            return r4
        L3d:
            r5 = 1
            if (r7 != r5) goto L45
            if (r0 == 0) goto L49
            X.109z r5 = X.C192432109z.LJFF
            goto L8
        L45:
            if (r7 != r5) goto L4c
            if (r0 != 0) goto L4c
        L49:
            X.109z r5 = X.C192432109z.LJI
            goto L8
        L4c:
            r4 = 2
            if (r7 != r4) goto L54
            if (r0 == 0) goto L54
            X.109z r5 = X.C192432109z.LJII
            goto L8
        L54:
            int r0 = r6.LIZ
            int r7 = r7 - r0
            int r3 = r6.LIZIZ
            int r2 = r7 % r3
            android.graphics.Point r1 = r6.LIZJ
            int r0 = r1.x
            if (r2 != r0) goto L66
            int r0 = r7 / r3
            int r0 = r0 % r4
            if (r0 == 0) goto L6e
        L66:
            int r0 = r1.y
            if (r2 != r0) goto L71
            int r7 = r7 / r3
            int r7 = r7 % r4
            if (r7 != r5) goto L71
        L6e:
            X.109z r5 = X.C192432109z.LIZLLL
            goto L8
        L71:
            X.109z r5 = X.C192432109z.LJ
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19248710Cc.LIZIZ(int):X.1BNc");
    }

    public C19248710Cc(int i, int i2, int i3, Point middlePos) {
        Intrinsics.checkNotNullParameter(middlePos, "middlePos");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = middlePos;
        this.LIZLLL = i3;
    }
}
