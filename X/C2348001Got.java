package X;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1Got, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2348001Got {
    public static int LIZLLL(ConstraintWidget constraintWidget) {
        float fLJIIJ;
        float fLJI;
        ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.LJJIIJ;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (dimensionBehaviour == dimensionBehaviour2) {
            if (constraintWidget.LJJIJIIJI == 0) {
                fLJI = constraintWidget.LJI() * constraintWidget.LJJIJ;
            } else {
                fLJI = constraintWidget.LJI() / constraintWidget.LJJIJ;
            }
            int i = (int) fLJI;
            constraintWidget.LJIL(i);
            return i;
        }
        if (dimensionBehaviourArr[1] == dimensionBehaviour2) {
            if (constraintWidget.LJJIJIIJI == 1) {
                fLJIIJ = constraintWidget.LJIIJ() * constraintWidget.LJJIJ;
            } else {
                fLJIIJ = constraintWidget.LJIIJ() / constraintWidget.LJJIJ;
            }
            int i2 = (int) fLJIIJ;
            constraintWidget.LJIJ(i2);
            return i2;
        }
        return -1;
    }

    public static int LIZJ(int i, ConstraintWidget constraintWidget) {
        ConstraintAnchor constraintAnchor;
        float f;
        int i2 = i * 2;
        ConstraintAnchor[] constraintAnchorArr = constraintWidget.LJJII;
        ConstraintAnchor constraintAnchor2 = constraintAnchorArr[i2];
        ConstraintAnchor constraintAnchor3 = constraintAnchorArr[i2 + 1];
        ConstraintAnchor constraintAnchor4 = constraintAnchor2.LIZLLL;
        if (constraintAnchor4 != null) {
            ConstraintWidget constraintWidget2 = constraintAnchor4.LIZIZ;
            ConstraintWidget constraintWidget3 = constraintWidget.LJJIIJZLJL;
            if (constraintWidget2 == constraintWidget3 && (constraintAnchor = constraintAnchor3.LIZLLL) != null && constraintAnchor.LIZIZ == constraintWidget3) {
                int iLJII = constraintWidget3.LJII(i);
                if (i == 0) {
                    f = constraintWidget.LJJJJJL;
                } else {
                    f = constraintWidget.LJJJJL;
                }
                return (int) ((((iLJII - constraintAnchor2.LIZIZ()) - constraintAnchor3.LIZIZ()) - constraintWidget.LJII(i)) * f);
            }
            return 0;
        }
        return 0;
    }

    public static int LIZ(C2348031Gow c2348031Gow, int i) {
        List<ConstraintWidget> list;
        boolean z;
        int i2 = i * 2;
        if (i == 0) {
            list = c2348031Gow.LIZLLL;
        } else if (i == 1) {
            list = c2348031Gow.LJ;
        } else {
            c2348031Gow.getClass();
            list = null;
        }
        int size = list.size();
        int iMax = 0;
        for (int i3 = 0; i3 < size; i3++) {
            ConstraintWidget constraintWidget = list.get(i3);
            ConstraintAnchor[] constraintAnchorArr = constraintWidget.LJJII;
            if (constraintAnchorArr[i2 + 1].LIZLLL != null && constraintAnchorArr[i2].LIZLLL == null) {
                z = false;
            } else {
                z = true;
            }
            iMax = Math.max(iMax, LIZIZ(constraintWidget, i, z, 0));
        }
        c2348031Gow.LIZJ[i] = iMax;
        return iMax;
    }

    public static void LJ(int i, int i2, List list) {
        HashSet<ConstraintWidget> hashSet;
        int i3;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            C2348031Gow c2348031Gow = (C2348031Gow) list.get(i4);
            if (i == 0) {
                hashSet = c2348031Gow.LJFF;
            } else if (i == 1) {
                hashSet = c2348031Gow.LJI;
            } else {
                c2348031Gow.getClass();
                hashSet = null;
            }
            Iterator<ConstraintWidget> it = hashSet.iterator();
            while (it.hasNext()) {
                ConstraintWidget next = it.next();
                if (next.LJJJJZI) {
                    int i5 = i * 2;
                    ConstraintAnchor[] constraintAnchorArr = next.LJJII;
                    ConstraintAnchor constraintAnchor = constraintAnchorArr[i5];
                    ConstraintAnchor constraintAnchor2 = constraintAnchorArr[i5 + 1];
                    if (constraintAnchor.LIZLLL != null && constraintAnchor2.LIZLLL != null) {
                        C2348091Gp2.LIZIZ(next, i, LIZJ(i, next) + constraintAnchor.LIZIZ());
                    } else {
                        if (next.LJJIJ != 0.0f) {
                            if (i == 0) {
                                dimensionBehaviour = next.LJJIIJ[0];
                            } else if (i == 1) {
                                dimensionBehaviour = next.LJJIIJ[1];
                            } else {
                                dimensionBehaviour = null;
                            }
                            if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                                int iLIZLLL = LIZLLL(next);
                                int i6 = (int) next.LJJII[i5].LIZ.LJI;
                                int i7 = i6 + iLIZLLL;
                                C2348051Goy c2348051Goy = constraintAnchor2.LIZ;
                                c2348051Goy.LJFF = constraintAnchor.LIZ;
                                c2348051Goy.LJI = iLIZLLL;
                                c2348051Goy.LIZIZ = 1;
                                if (i == 0) {
                                    next.LJJIJIIJIL = i6;
                                    int i8 = i7 - i6;
                                    next.LJJIIZ = i8;
                                    int i9 = next.LJJJJ;
                                    if (i8 < i9) {
                                        next.LJJIIZ = i9;
                                    }
                                } else if (i == 1) {
                                    next.LJJIJIL = i6;
                                    int i10 = i7 - i6;
                                    next.LJJIIZI = i10;
                                    int i11 = next.LJJJJI;
                                    if (i10 < i11) {
                                        next.LJJIIZI = i11;
                                    }
                                }
                                next.LJJJLIIL = true;
                            }
                        }
                        if (i == 0) {
                            i3 = next.LJJIJL;
                        } else if (i == 1) {
                            i3 = next.LJJIJLIJ;
                        } else {
                            i3 = 0;
                        }
                        int i12 = i2 - i3;
                        int iLJII = i12 - next.LJII(i);
                        if (i == 0) {
                            next.LJJIJIIJIL = iLJII;
                            int i13 = i12 - iLJII;
                            next.LJJIIZ = i13;
                            int i14 = next.LJJJJ;
                            if (i13 < i14) {
                                next.LJJIIZ = i14;
                            }
                        } else if (i == 1) {
                            next.LJJIJIL = iLJII;
                            int i15 = i12 - iLJII;
                            next.LJJIIZI = i15;
                            int i16 = next.LJJJJI;
                            if (i15 < i16) {
                                next.LJJIIZI = i16;
                            }
                        }
                        next.LJJJLIIL = true;
                        C2348091Gp2.LIZIZ(next, i, iLJII);
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:97:0x019b A[PHI: r1
      0x019b: PHI (r1v10 int) = (r1v7 int), (r1v26 int) binds: [B:94:0x0192, B:69:0x0143] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZIZ(androidx.constraintlayout.solver.widgets.ConstraintWidget r14, int r15, boolean r16, int r17) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2348001Got.LIZIZ(androidx.constraintlayout.solver.widgets.ConstraintWidget, int, boolean, int):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJFF(androidx.constraintlayout.solver.widgets.ConstraintWidget r9, X.C2348031Gow r10, java.util.List<X.C2348031Gow> r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2348001Got.LJFF(androidx.constraintlayout.solver.widgets.ConstraintWidget, X.1Gow, java.util.List, boolean):boolean");
    }
}
