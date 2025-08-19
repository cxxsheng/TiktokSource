package X;

import android.view.View;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxHelper;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ed5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2289721Ed5 {
    public final InterfaceC2289701Ed3 LIZ;
    public final FlexboxHelper LIZIZ;

    public C2289721Ed5(InterfaceC2289701Ed3 flexContainer, FlexboxHelper flexboxHelper) {
        Intrinsics.checkNotNullParameter(flexContainer, "flexContainer");
        Intrinsics.checkNotNullParameter(flexboxHelper, "flexboxHelper");
        this.LIZ = flexContainer;
        this.LIZIZ = flexboxHelper;
    }

    public final void LIZ(InterfaceC2289741Ed7 interfaceC2289741Ed7, C2289771EdA c2289771EdA) {
        Long lValueOf;
        int i = c2289771EdA.LJFF;
        View view = c2289771EdA.LJIIIIZZ;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
            view = null;
        }
        FlexItem flexItem = c2289771EdA.LJII;
        if (flexItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flexItem");
            flexItem = null;
        }
        C2289631Ecw c2289631Ecw = c2289771EdA.LIZ;
        float f = c2289771EdA.LIZIZ;
        int iLIZ = interfaceC2289741Ed7.LIZ(view);
        int iLIZJ = interfaceC2289741Ed7.LIZJ(view);
        long[] jArr = this.LIZIZ.LJ;
        if (jArr != null && i >= 0 && i < jArr.length && (lValueOf = Long.valueOf(jArr[i])) != null) {
            long jLongValue = lValueOf.longValue();
            iLIZ = interfaceC2289741Ed7.LJII(this.LIZIZ, jLongValue);
            iLIZJ = interfaceC2289741Ed7.LIZLLL(this.LIZIZ, jLongValue);
        }
        boolean[] zArr = this.LIZIZ.LIZIZ;
        if ((zArr == null || i < 0 || i >= zArr.length || !zArr[i]) && flexItem.LJZ() > 0.0f) {
            float fLJZ = iLIZ + (f * flexItem.LJZ());
            if (i == c2289631Ecw.LJII - 1) {
                fLJZ += c2289771EdA.LIZLLL;
                c2289771EdA.LIZLLL = 0.0f;
            }
            int iRound = Math.round(fLJZ);
            if (iRound > interfaceC2289741Ed7.LJ(flexItem)) {
                c2289771EdA.LJI = true;
                iRound = interfaceC2289741Ed7.LJ(flexItem);
                boolean[] zArr2 = this.LIZIZ.LIZIZ;
                if (zArr2 != null && i >= 0 && i < zArr2.length) {
                    zArr2[i] = true;
                }
                c2289631Ecw.LJIIIZ -= flexItem.LJZ();
            } else {
                float f2 = c2289771EdA.LIZLLL + (fLJZ - iRound);
                c2289771EdA.LIZLLL = f2;
                double d = f2;
                if (d > 1.0d) {
                    iRound++;
                    c2289771EdA.LIZLLL = f2 - 1.0f;
                } else if (d < -1.0d) {
                    iRound--;
                    c2289771EdA.LIZLLL = f2 + 1.0f;
                }
            }
            Pair<Integer, Integer> pairLJIIIIZZ = interfaceC2289741Ed7.LJIIIIZZ(this.LIZ, this, new C14P1(iRound, c2289771EdA.LIZJ), flexItem, c2289631Ecw.LJIIL);
            int iIntValue = pairLJIIIIZZ.getFirst().intValue();
            int iIntValue2 = pairLJIIIIZZ.getSecond().intValue();
            view.measure(iIntValue, iIntValue2);
            iLIZ = interfaceC2289741Ed7.LIZ(view);
            iLIZJ = interfaceC2289741Ed7.LIZJ(view);
            this.LIZIZ.LJIILJJIL(i, iIntValue, iIntValue2, view);
            this.LIZ.updateViewCache(i, view);
        }
        c2289771EdA.LJ = Math.max(c2289771EdA.LJ, iLIZJ + interfaceC2289741Ed7.LJFF(flexItem) + this.LIZ.getDecorationLengthCrossAxis(view));
        c2289631Ecw.LJ += iLIZ + interfaceC2289741Ed7.LIZIZ(flexItem);
    }

    public final void LIZJ(InterfaceC2289741Ed7 interfaceC2289741Ed7, C2289781EdB c2289781EdB) {
        Long lValueOf;
        int i = c2289781EdB.LJFF;
        View view = c2289781EdB.LJIIIIZZ;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
            view = null;
        }
        FlexItem flexItem = c2289781EdB.LJII;
        if (flexItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flexItem");
            flexItem = null;
        }
        C2289631Ecw c2289631Ecw = c2289781EdB.LIZ;
        float f = c2289781EdB.LIZIZ;
        int iLIZ = interfaceC2289741Ed7.LIZ(view);
        int iLIZJ = interfaceC2289741Ed7.LIZJ(view);
        long[] jArr = this.LIZIZ.LJ;
        if (jArr != null && i >= 0 && i < jArr.length && (lValueOf = Long.valueOf(jArr[i])) != null) {
            long jLongValue = lValueOf.longValue();
            iLIZ = interfaceC2289741Ed7.LJII(this.LIZIZ, jLongValue);
            iLIZJ = interfaceC2289741Ed7.LIZLLL(this.LIZIZ, jLongValue);
        }
        boolean[] zArr = this.LIZIZ.LIZIZ;
        if ((zArr == null || i < 0 || i >= zArr.length || !zArr[i]) && flexItem.LLIIIZ() > 0.0f) {
            float fLLIIIZ = iLIZ - (f * flexItem.LLIIIZ());
            if (i == c2289631Ecw.LJII - 1) {
                fLLIIIZ += c2289781EdB.LIZLLL;
                c2289781EdB.LIZLLL = 0.0f;
            }
            int iRound = Math.round(fLLIIIZ);
            if (iRound < interfaceC2289741Ed7.LJI(flexItem)) {
                c2289781EdB.LJI = true;
                iRound = interfaceC2289741Ed7.LJI(flexItem);
                boolean[] zArr2 = this.LIZIZ.LIZIZ;
                if (zArr2 != null && i >= 0 && i < zArr2.length) {
                    zArr2[i] = true;
                }
                c2289631Ecw.LJIIJ -= flexItem.LLIIIZ();
            } else {
                float f2 = c2289781EdB.LIZLLL + (fLLIIIZ - iRound);
                c2289781EdB.LIZLLL = f2;
                double d = f2;
                if (d > 1.0d) {
                    iRound++;
                    c2289781EdB.LIZLLL = f2 - 1.0f;
                } else if (d < -1.0d) {
                    iRound--;
                    c2289781EdB.LIZLLL = f2 + 1.0f;
                }
            }
            Pair<Integer, Integer> pairLJIIIIZZ = interfaceC2289741Ed7.LJIIIIZZ(this.LIZ, this, new C14P1(iRound, c2289781EdB.LIZJ), flexItem, c2289631Ecw.LJIIL);
            int iIntValue = pairLJIIIIZZ.getFirst().intValue();
            int iIntValue2 = pairLJIIIIZZ.getSecond().intValue();
            view.measure(iIntValue, iIntValue2);
            iLIZ = interfaceC2289741Ed7.LIZ(view);
            iLIZJ = interfaceC2289741Ed7.LIZJ(view);
            this.LIZIZ.LJIILJJIL(i, iIntValue, iIntValue2, view);
            this.LIZ.updateViewCache(i, view);
        }
        c2289781EdB.LJ = Math.max(c2289781EdB.LJ, iLIZJ + interfaceC2289741Ed7.LJFF(flexItem) + this.LIZ.getDecorationLengthCrossAxis(view));
        c2289631Ecw.LJ += iLIZ + interfaceC2289741Ed7.LIZIZ(flexItem);
    }

    public final void LIZIZ(int i, int i2, C2289631Ecw flexLine, int i3, int i4, boolean z) {
        int i5;
        Intrinsics.checkNotNullParameter(flexLine, "flexLine");
        float f = flexLine.LJIIIZ;
        if (f > 0.0f && i3 >= (i5 = flexLine.LJ)) {
            float f2 = (i3 - i5) / f;
            flexLine.LJ = flexLine.LJFF + i4;
            if (!z) {
                flexLine.LJI = Integer.MIN_VALUE;
            }
            C2289771EdA c2289771EdA = new C2289771EdA(flexLine, f2);
            int i6 = flexLine.LJII;
            for (int i7 = 0; i7 < i6; i7++) {
                View reorderedFlexItemAt = this.LIZ.getReorderedFlexItemAt(flexLine.LJIILJJIL + i7);
                if (reorderedFlexItemAt != null && reorderedFlexItemAt.getVisibility() != 8) {
                    Object layoutParams = reorderedFlexItemAt.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem");
                    FlexItem flexItem = (FlexItem) layoutParams;
                    Intrinsics.checkNotNullParameter(flexItem, "<set-?>");
                    c2289771EdA.LJII = flexItem;
                    c2289771EdA.LJFF = i7;
                    c2289771EdA.LJIIIIZZ = reorderedFlexItemAt;
                    int flexDirection = this.LIZ.getFlexDirection();
                    if (flexDirection != 0 && flexDirection != 1) {
                        c2289771EdA.LIZJ = i;
                        LIZ(C2289711Ed4.LIZ, c2289771EdA);
                    } else {
                        c2289771EdA.LIZJ = i2;
                        LIZ(C2289731Ed6.LIZ, c2289771EdA);
                    }
                    flexLine.LJI = Math.max(flexLine.LJI, c2289771EdA.LJ);
                }
            }
            if (c2289771EdA.LJI && i5 != flexLine.LJ) {
                LIZIZ(i, i2, flexLine, i3, i4, true);
            }
        }
    }

    public final void LIZLLL(int i, int i2, C2289631Ecw flexLine, int i3, int i4, boolean z) {
        Intrinsics.checkNotNullParameter(flexLine, "flexLine");
        int i5 = flexLine.LJ;
        float f = flexLine.LJIIJ;
        if (f > 0.0f && i3 <= i5) {
            float f2 = (i5 - i3) / f;
            flexLine.LJ = flexLine.LJFF + i4;
            if (!z) {
                flexLine.LJI = Integer.MIN_VALUE;
            }
            C2289781EdB c2289781EdB = new C2289781EdB(flexLine, f2);
            int i6 = flexLine.LJII;
            for (int i7 = 0; i7 < i6; i7++) {
                View reorderedFlexItemAt = this.LIZ.getReorderedFlexItemAt(flexLine.LJIILJJIL + i7);
                if (reorderedFlexItemAt != null && reorderedFlexItemAt.getVisibility() != 8) {
                    Object layoutParams = reorderedFlexItemAt.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem");
                    FlexItem flexItem = (FlexItem) layoutParams;
                    Intrinsics.checkNotNullParameter(flexItem, "<set-?>");
                    c2289781EdB.LJII = flexItem;
                    c2289781EdB.LJFF = i7;
                    c2289781EdB.LJIIIIZZ = reorderedFlexItemAt;
                    int flexDirection = this.LIZ.getFlexDirection();
                    if (flexDirection != 0 && flexDirection != 1) {
                        c2289781EdB.LIZJ = i;
                        LIZJ(C2289711Ed4.LIZ, c2289781EdB);
                    } else {
                        c2289781EdB.LIZJ = i2;
                        LIZJ(C2289731Ed6.LIZ, c2289781EdB);
                    }
                    flexLine.LJI = Math.max(flexLine.LJI, c2289781EdB.LJ);
                }
            }
            if (c2289781EdB.LJI && i5 != flexLine.LJ) {
                LIZLLL(i, i2, flexLine, i3, i4, true);
            }
        }
    }
}
