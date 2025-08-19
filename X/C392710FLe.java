package X;

import android.graphics.Rect;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0FLe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C392710FLe extends AbstractC392790FLm {
    public static C392710FLe LJ;
    public static final ResolvedTextDirection LJFF = ResolvedTextDirection.Rtl;
    public static final ResolvedTextDirection LJI = ResolvedTextDirection.Ltr;
    public C391700FHh LIZJ;
    public SemanticsNode LIZLLL;

    public C392710FLe() {
        new Rect();
    }

    @Override // X.C0FN8
    public final int[] LIZ(int i) {
        int iLIZLLL;
        C391700FHh c391700FHh = null;
        if (LIZLLL().length() <= 0 || i <= 0) {
            return null;
        }
        try {
            SemanticsNode semanticsNode = this.LIZLLL;
            if (semanticsNode == null) {
                Intrinsics.throwUninitializedPropertyAccessException("node");
                semanticsNode = null;
            }
            C370530EXw c370530EXwLJ = semanticsNode.LJ();
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(c370530EXwLJ.LIZLLL - c370530EXwLJ.LIZIZ);
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(LIZLLL().length(), i);
            C391700FHh c391700FHh2 = this.LIZJ;
            if (c391700FHh2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
                c391700FHh2 = null;
            }
            int iLIZJ = c391700FHh2.LIZJ(iCoerceAtMost);
            C391700FHh c391700FHh3 = this.LIZJ;
            if (c391700FHh3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
                c391700FHh3 = null;
            }
            float fLJFF = c391700FHh3.LJFF(iLIZJ) - iRoundToInt;
            if (fLJFF > 0.0f) {
                C391700FHh c391700FHh4 = this.LIZJ;
                if (c391700FHh4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
                } else {
                    c391700FHh = c391700FHh4;
                }
                iLIZLLL = c391700FHh.LIZLLL(fLJFF);
            } else {
                iLIZLLL = 0;
            }
            if (iCoerceAtMost == LIZLLL().length() && iLIZLLL < iLIZJ) {
                iLIZLLL++;
            }
            return LIZJ(LJ(iLIZLLL, LJFF), iCoerceAtMost);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    @Override // X.C0FN8
    public final int[] LIZIZ(int i) {
        int iLIZLLL;
        C391700FHh c391700FHh = null;
        if (LIZLLL().length() <= 0 || i >= LIZLLL().length()) {
            return null;
        }
        try {
            SemanticsNode semanticsNode = this.LIZLLL;
            if (semanticsNode == null) {
                Intrinsics.throwUninitializedPropertyAccessException("node");
                semanticsNode = null;
            }
            C370530EXw c370530EXwLJ = semanticsNode.LJ();
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(c370530EXwLJ.LIZLLL - c370530EXwLJ.LIZIZ);
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(0, i);
            C391700FHh c391700FHh2 = this.LIZJ;
            if (c391700FHh2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
                c391700FHh2 = null;
            }
            int iLIZJ = c391700FHh2.LIZJ(iCoerceAtLeast);
            C391700FHh c391700FHh3 = this.LIZJ;
            if (c391700FHh3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
                c391700FHh3 = null;
            }
            float fLJFF = c391700FHh3.LJFF(iLIZJ) + iRoundToInt;
            C391700FHh c391700FHh4 = this.LIZJ;
            if (c391700FHh4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
                c391700FHh4 = null;
            }
            C391700FHh c391700FHh5 = this.LIZJ;
            if (c391700FHh5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
                c391700FHh5 = null;
            }
            if (fLJFF < c391700FHh4.LJFF(c391700FHh5.LIZIZ.LJFF - 1)) {
                C391700FHh c391700FHh6 = this.LIZJ;
                if (c391700FHh6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
                } else {
                    c391700FHh = c391700FHh6;
                }
                iLIZLLL = c391700FHh.LIZLLL(fLJFF);
            } else {
                C391700FHh c391700FHh7 = this.LIZJ;
                if (c391700FHh7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
                } else {
                    c391700FHh = c391700FHh7;
                }
                iLIZLLL = c391700FHh.LIZIZ.LJFF;
            }
            return LIZJ(iCoerceAtLeast, LJ(iLIZLLL - 1, LJI) + 1);
        } catch (IllegalStateException unused) {
            return null;
        }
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
