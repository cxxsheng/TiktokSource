package X;

import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.revlink.impl.multianchor.constants.GravityDef;
import com.bytedance.android.live.revlink.impl.multianchor.ui.UILayout;
import com.bytedance.android.livesdk.model.RevSeiRegion;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17B7, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17B7 {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public boolean LJ = false;
    public int LJFF = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17B7)) {
            return false;
        }
        C17B7 c17b7 = (C17B7) obj;
        return this.LIZ == c17b7.LIZ && this.LIZIZ == c17b7.LIZIZ && this.LIZJ == c17b7.LIZJ && this.LIZLLL == c17b7.LIZLLL && this.LJ == c17b7.LJ && this.LJFF == c17b7.LJFF;
    }

    public final int hashCode() {
        return (((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("width = ");
        sb.append(this.LIZ);
        sb.append(", height = ");
        sb.append(this.LIZIZ);
        sb.append(", topMargin = ");
        sb.append(this.LIZJ);
        sb.append(", leftMargin = ");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public final C21030217Bh LIZ(C171D seiCache) {
        List<RevSeiRegion> listLIZLLL;
        C21031717Bw c21031717Bw;
        C21041717Fs c21041717FsLJ;
        int iLIZJ;
        int i;
        C21042217Fx canvas;
        Intrinsics.checkNotNullParameter(seiCache, "seiCache");
        int i2 = this.LIZ;
        int i3 = this.LIZIZ;
        C0ZN8 c0zn8 = seiCache.LIZ;
        C21042017Fv c21042017Fv = seiCache.LIZIZ;
        if (c21042017Fv != null && (listLIZLLL = c21042017Fv.LIZLLL()) != null) {
            if (c0zn8 == null) {
                double dLIZLLL = C17BF.LIZLLL(listLIZLLL);
                double dLIZ = C17BF.LIZ(listLIZLLL);
                if (dLIZLLL > 0.0d && dLIZ > 0.0d) {
                    int i4 = (int) (i2 / dLIZLLL);
                    int i5 = (int) (i3 / dLIZ);
                    double dLIZLLL2 = C17BF.LIZLLL(listLIZLLL);
                    double dLIZ2 = C17BF.LIZ(listLIZLLL);
                    if (dLIZLLL2 > 0.0d && dLIZ2 > 0.0d) {
                        double d = i4;
                        double d2 = i5;
                        c21031717Bw = new C21031717Bw(i4, i5, (int) (C17BF.LIZIZ(listLIZLLL) * d), (int) (C17BF.LIZJ(listLIZLLL) * d2), (int) (dLIZLLL2 * d), (int) (d2 * dLIZ2));
                    } else {
                        return null;
                    }
                } else {
                    return null;
                }
            } else {
                double dLIZLLL3 = C17BF.LIZLLL(listLIZLLL);
                double dLIZ3 = C17BF.LIZ(listLIZLLL);
                if (dLIZLLL3 > 0.0d && dLIZ3 > 0.0d) {
                    int iLJFF = (int) (((i2 / dLIZLLL3) * c0zn8.LJFF()) / c0zn8.LIZIZ());
                    int iLJ = (int) (((i3 / dLIZ3) * c0zn8.LJ()) / c0zn8.LIZ());
                    double dLIZLLL4 = C17BF.LIZLLL(listLIZLLL);
                    double dLIZ4 = C17BF.LIZ(listLIZLLL);
                    if (dLIZLLL4 > 0.0d && dLIZ4 > 0.0d) {
                        double dLIZIZ = (int) ((c0zn8.LIZIZ() * iLJFF) / c0zn8.LJFF());
                        double dLIZ5 = (int) ((c0zn8.LIZ() * iLJ) / c0zn8.LJ());
                        c21031717Bw = new C21031717Bw(iLJFF, iLJ, (int) (((int) ((r7 * c0zn8.LIZJ()) / c0zn8.LJFF())) + (C17BF.LIZIZ(listLIZLLL) * dLIZIZ)), (int) (((int) ((r3 * c0zn8.LIZLLL()) / c0zn8.LJ())) + (C17BF.LIZJ(listLIZLLL) * dLIZ5)), (int) (dLIZIZ * dLIZLLL4), (int) (dLIZ5 * dLIZ4));
                    } else {
                        return null;
                    }
                } else {
                    return null;
                }
            }
            if (this.LJ) {
                int iLJIL = C1621630sBy.LJIL() - C1621630sBy.LJJII();
                if (!FoldScreenUtils.LJFF() || FoldScreenUtils.LIZ() != 0 || (i = this.LJFF) == 0) {
                    i = iLJIL;
                }
                int iLIZIZ = (i * 9) / 16;
                C21042017Fv c21042017Fv2 = seiCache.LIZIZ;
                if (c21042017Fv2 != null && (canvas = c21042017Fv2.getCanvas()) != null) {
                    iLIZIZ = (canvas.LIZIZ() * i) / canvas.LIZ();
                }
                GravityDef gravityDef = GravityDef.LEFT;
                int iLJJI = (C1621630sBy.LJJI() - iLIZIZ) / 2;
                if (iLIZIZ > C1621630sBy.LJJI()) {
                    gravityDef = GravityDef.RIGHT;
                    iLJJI = C1621630sBy.LJJI() - iLIZIZ;
                }
                return new C21030217Bh(iLIZIZ, i, 0, iLJJI, gravityDef);
            }
            C21042017Fv c21042017Fv3 = seiCache.LIZIZ;
            if (c21042017Fv3 != null && (c21041717FsLJ = c21042017Fv3.LJ()) != null) {
                if (c21041717FsLJ.LJ() == 1 && c21041717FsLJ.LIZJ() == UILayout.FULL.ordinal()) {
                    iLIZJ = UILayout.FULL_RECORD.ordinal();
                } else {
                    iLIZJ = c21041717FsLJ.LIZJ();
                }
                if (iLIZJ == UILayout.FULL_RECORD.ordinal()) {
                    int iLJIL2 = C1621630sBy.LJIL();
                    int i6 = (iLJIL2 * 9) / 16;
                    int iLJJI2 = (C1621630sBy.LJJI() - i6) / 2;
                    if (i6 > C1621630sBy.LJJI()) {
                        iLJJI2 = C1621630sBy.LJJI() - i6;
                    }
                    return new C21030217Bh(i6, iLJIL2, 0, iLJJI2, GravityDef.CENTER_HORIZONTAL);
                }
            }
            return new C21030217Bh(c21031717Bw.LIZ, c21031717Bw.LIZIZ, this.LIZJ - c21031717Bw.LIZLLL, this.LIZLLL - c21031717Bw.LIZJ, GravityDef.LEFT_TOP);
        }
        return null;
    }

    public C17B7(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }
}
