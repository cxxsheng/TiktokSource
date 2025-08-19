package X;

import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FLf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C392720FLf extends AbstractC392790FLm {
    public static C392720FLf LIZLLL;
    public static final ResolvedTextDirection LJ = ResolvedTextDirection.Rtl;
    public static final ResolvedTextDirection LJFF = ResolvedTextDirection.Ltr;
    public C391700FHh LIZJ;

    @Override // X.C0FN8
    public final int[] LIZ(int i) {
        int iLIZJ;
        if (LIZLLL().length() <= 0 || i <= 0) {
            return null;
        }
        if (i > LIZLLL().length()) {
            C391700FHh c391700FHh = this.LIZJ;
            if (c391700FHh == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
                c391700FHh = null;
            }
            iLIZJ = c391700FHh.LIZJ(LIZLLL().length());
        } else {
            C391700FHh c391700FHh2 = this.LIZJ;
            if (c391700FHh2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
                c391700FHh2 = null;
            }
            iLIZJ = c391700FHh2.LIZJ(i);
            if (LJ(iLIZJ, LJFF) + 1 != i) {
                iLIZJ--;
            }
        }
        if (iLIZJ < 0) {
            return null;
        }
        return LIZJ(LJ(iLIZJ, LJ), LJ(iLIZJ, LJFF) + 1);
    }

    @Override // X.C0FN8
    public final int[] LIZIZ(int i) {
        int iLIZJ;
        if (LIZLLL().length() <= 0 || i >= LIZLLL().length()) {
            return null;
        }
        if (i < 0) {
            C391700FHh c391700FHh = this.LIZJ;
            if (c391700FHh == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
                c391700FHh = null;
            }
            iLIZJ = c391700FHh.LIZJ(0);
        } else {
            C391700FHh c391700FHh2 = this.LIZJ;
            if (c391700FHh2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
                c391700FHh2 = null;
            }
            iLIZJ = c391700FHh2.LIZJ(i);
            if (LJ(iLIZJ, LJ) != i) {
                iLIZJ++;
            }
        }
        C391700FHh c391700FHh3 = this.LIZJ;
        if (c391700FHh3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
            c391700FHh3 = null;
        }
        if (iLIZJ >= c391700FHh3.LIZIZ.LJFF) {
            return null;
        }
        return LIZJ(LJ(iLIZJ, LJ), LJ(iLIZJ, LJFF) + 1);
    }

    public final int LJ(int i, ResolvedTextDirection resolvedTextDirection) {
        C391700FHh c391700FHh = this.LIZJ;
        C391700FHh c391700FHh2 = null;
        if (c391700FHh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
            c391700FHh = null;
        }
        int iLJ = c391700FHh.LJ(i);
        C391700FHh c391700FHh3 = this.LIZJ;
        if (c391700FHh3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
            c391700FHh3 = null;
        }
        if (resolvedTextDirection != c391700FHh3.LJI(iLJ)) {
            C391700FHh c391700FHh4 = this.LIZJ;
            if (c391700FHh4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
            } else {
                c391700FHh2 = c391700FHh4;
            }
            return c391700FHh2.LJ(i);
        }
        C391700FHh c391700FHh5 = this.LIZJ;
        if (c391700FHh5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
        } else {
            c391700FHh2 = c391700FHh5;
        }
        return c391700FHh2.LIZIZ(i, false) - 1;
    }
}
