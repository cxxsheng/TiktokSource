package androidx.compose.ui.focus;

import X.C0FBZ;
import X.C0FK2;
import X.C0FK7;
import X.C0FKA;
import X.C0FLA;
import X.C370530EXw;
import X.C392660FKz;
import X.C392820FLp;
import X.InterfaceC390020FAv;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS32S0301000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class TwoDimensionalFocusSearchKt {
    public static final void LIZJ(InterfaceC390020FAv interfaceC390020FAv, C392820FLp<FocusTargetNode> c392820FLp) {
        if (interfaceC390020FAv.getNode().f1548m) {
            C392820FLp c392820FLp2 = new C392820FLp(new C0FK7[16]);
            C0FK7 c0fk7 = interfaceC390020FAv.getNode().f;
            if (c0fk7 == null) {
                C0FK2.LIZ(c392820FLp2, interfaceC390020FAv.getNode());
            } else {
                c392820FLp2.LIZIZ(c0fk7);
            }
            while (c392820FLp2.LJIIJ()) {
                C0FK7 c0fk7LIZJ = (C0FK7) c392820FLp2.LJIIL(c392820FLp2.c - 1);
                if ((c0fk7LIZJ.d & 1024) == 0) {
                    C0FK2.LIZ(c392820FLp2, c0fk7LIZJ);
                } else {
                    while (true) {
                        if ((c0fk7LIZJ.c & 1024) != 0) {
                            C392820FLp c392820FLp3 = null;
                            do {
                                if (c0fk7LIZJ instanceof FocusTargetNode) {
                                    FocusTargetNode focusTargetNode = (FocusTargetNode) c0fk7LIZJ;
                                    if (focusTargetNode.f1548m) {
                                        if (focusTargetNode.LLFF().LIZ) {
                                            c392820FLp.LIZIZ(focusTargetNode);
                                        } else {
                                            LIZJ(focusTargetNode, c392820FLp);
                                        }
                                    }
                                } else if ((c0fk7LIZJ.c & 1024) != 0 && (c0fk7LIZJ instanceof C0FKA)) {
                                    int i = 0;
                                    for (C0FK7 c0fk72 = ((C0FKA) c0fk7LIZJ).o; c0fk72 != null; c0fk72 = c0fk72.f) {
                                        if ((c0fk72.c & 1024) != 0) {
                                            i++;
                                            if (i == 1) {
                                                c0fk7LIZJ = c0fk72;
                                            } else {
                                                if (c392820FLp3 == null) {
                                                    c392820FLp3 = new C392820FLp(new C0FK7[16]);
                                                }
                                                if (c0fk7LIZJ != null) {
                                                    c392820FLp3.LIZIZ(c0fk7LIZJ);
                                                    c0fk7LIZJ = null;
                                                }
                                                c392820FLp3.LIZIZ(c0fk72);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                c0fk7LIZJ = C0FK2.LIZJ(c392820FLp3);
                            } while (c0fk7LIZJ != null);
                        } else {
                            c0fk7LIZJ = c0fk7LIZJ.f;
                            if (c0fk7LIZJ != null) {
                            }
                        }
                    }
                }
            }
            return;
        }
        "visitChildren called on an unattached node".toString();
        throw new IllegalStateException("visitChildren called on an unattached node");
    }

    public static final boolean LIZIZ(int i, C370530EXw c370530EXw, C370530EXw c370530EXw2) {
        if (i != 3 && i != 4) {
            if (i != 5 && i != 6) {
                "This function should only be used for 2-D focus search".toString();
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            if (c370530EXw.LIZJ <= c370530EXw2.LIZ || c370530EXw.LIZ >= c370530EXw2.LIZJ) {
                return false;
            }
        } else if (c370530EXw.LIZLLL <= c370530EXw2.LIZIZ || c370530EXw.LIZIZ >= c370530EXw2.LIZLLL) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJ(androidx.compose.ui.focus.FocusTargetNode r5, int r6, kotlin.jvm.functions.Function1<? super androidx.compose.ui.focus.FocusTargetNode, java.lang.Boolean> r7) {
        /*
            X.0FLp r3 = new X.0FLp
            r0 = 16
            androidx.compose.ui.focus.FocusTargetNode[] r0 = new androidx.compose.ui.focus.FocusTargetNode[r0]
            r3.<init>(r0)
            LIZJ(r5, r3)
            int r1 = r3.c
            r4 = 0
            r0 = 1
            if (r1 > r0) goto L29
            boolean r0 = r3.LJIIIZ()
            if (r0 != 0) goto L28
            T[] r0 = r3.a
            r0 = r0[r4]
            if (r0 == 0) goto L28
            java.lang.Object r0 = r7.invoke(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r4 = r0.booleanValue()
        L28:
            return r4
        L29:
            r0 = 7
            if (r6 != r0) goto L73
            r1 = 1
        L2d:
            r0 = 4
            if (r1 == 0) goto L4f
            r6 = 4
        L31:
            X.0EXw r0 = X.C392660FKz.LIZIZ(r5)
            X.0EXw r2 = new X.0EXw
            float r1 = r0.LIZ
            float r0 = r0.LIZIZ
            r2.<init>(r1, r0, r1, r0)
        L3e:
            androidx.compose.ui.focus.FocusTargetNode r0 = LIZLLL(r3, r2, r6)
            if (r0 == 0) goto L4e
            java.lang.Object r0 = r7.invoke(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r4 = r0.booleanValue()
        L4e:
            return r4
        L4f:
            if (r6 == r0) goto L31
            r0 = 6
            if (r6 == r0) goto L31
            r0 = 3
            if (r6 == r0) goto L65
            r0 = 5
            if (r6 == r0) goto L65
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "This function should only be used for 2-D focus search"
            r0.toString()
            r1.<init>(r0)
            throw r1
        L65:
            X.0EXw r0 = X.C392660FKz.LIZIZ(r5)
            X.0EXw r2 = new X.0EXw
            float r1 = r0.LIZJ
            float r0 = r0.LIZLLL
            r2.<init>(r1, r0, r1, r0)
            goto L3e
        L73:
            r1 = 0
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.TwoDimensionalFocusSearchKt.LJ(androidx.compose.ui.focus.FocusTargetNode, int, kotlin.jvm.functions.Function1):boolean");
    }

    public static final boolean LJI(int i, C370530EXw c370530EXw, C370530EXw c370530EXw2) {
        if (i == 3) {
            float f = c370530EXw2.LIZJ;
            float f2 = c370530EXw.LIZJ;
            if ((f > f2 || c370530EXw2.LIZ >= f2) && c370530EXw2.LIZ > c370530EXw.LIZ) {
                return true;
            }
            return false;
        }
        if (i == 4) {
            float f3 = c370530EXw2.LIZ;
            float f4 = c370530EXw.LIZ;
            if ((f3 < f4 || c370530EXw2.LIZJ <= f4) && c370530EXw2.LIZJ < c370530EXw.LIZJ) {
                return true;
            }
            return false;
        }
        if (i == 5) {
            float f5 = c370530EXw2.LIZLLL;
            float f6 = c370530EXw.LIZLLL;
            if ((f5 > f6 || c370530EXw2.LIZIZ >= f6) && c370530EXw2.LIZIZ > c370530EXw.LIZIZ) {
                return true;
            }
            return false;
        }
        if (i == 6) {
            float f7 = c370530EXw2.LIZIZ;
            float f8 = c370530EXw.LIZIZ;
            if ((f7 < f8 || c370530EXw2.LIZLLL <= f8) && c370530EXw2.LIZLLL < c370530EXw.LIZLLL) {
                return true;
            }
            return false;
        }
        "This function should only be used for 2-D focus search".toString();
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    public static final long LJII(int i, C370530EXw c370530EXw, C370530EXw c370530EXw2) {
        boolean z;
        float f;
        float f2;
        boolean z2;
        float f3;
        float f4;
        float f5;
        float f6;
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f = c370530EXw.LIZ;
            f2 = c370530EXw2.LIZJ;
        } else if (i == 4) {
            f = c370530EXw2.LIZ;
            f2 = c370530EXw.LIZJ;
        } else if (i == 5) {
            f = c370530EXw.LIZIZ;
            f2 = c370530EXw2.LIZLLL;
        } else if (i == 6) {
            f = c370530EXw2.LIZIZ;
            f2 = c370530EXw.LIZLLL;
        } else {
            "This function should only be used for 2-D focus search".toString();
            throw new IllegalStateException("This function should only be used for 2-D focus search");
        }
        long jAbs = (long) Math.abs(Math.max(0.0f, f - f2));
        if (i != 3 && i != 4) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            float f7 = c370530EXw.LIZIZ;
            f3 = 2;
            f4 = f7 + ((c370530EXw.LIZLLL - f7) / f3);
            f5 = c370530EXw2.LIZIZ;
            f6 = c370530EXw2.LIZLLL;
        } else {
            if (i != 5 && i != 6) {
                "This function should only be used for 2-D focus search".toString();
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            float f8 = c370530EXw.LIZ;
            f3 = 2;
            f4 = f8 + ((c370530EXw.LIZJ - f8) / f3);
            f5 = c370530EXw2.LIZ;
            f6 = c370530EXw2.LIZJ;
        }
        long jAbs2 = (long) Math.abs(f4 - (f5 + ((f6 - f5) / f3)));
        return (13 * jAbs * jAbs) + (jAbs2 * jAbs2);
    }

    public static final FocusTargetNode LIZLLL(C392820FLp<FocusTargetNode> c392820FLp, C370530EXw c370530EXw, int i) {
        boolean z;
        C370530EXw c370530EXwLIZJ;
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            c370530EXwLIZJ = c370530EXw.LIZJ((c370530EXw.LIZJ - c370530EXw.LIZ) + 1, 0.0f);
        } else if (i == 4) {
            c370530EXwLIZJ = c370530EXw.LIZJ(-((c370530EXw.LIZJ - c370530EXw.LIZ) + 1), 0.0f);
        } else if (i == 5) {
            c370530EXwLIZJ = c370530EXw.LIZJ(0.0f, (c370530EXw.LIZLLL - c370530EXw.LIZIZ) + 1);
        } else if (i == 6) {
            c370530EXwLIZJ = c370530EXw.LIZJ(0.0f, -((c370530EXw.LIZLLL - c370530EXw.LIZIZ) + 1));
        } else {
            "This function should only be used for 2-D focus search".toString();
            throw new IllegalStateException("This function should only be used for 2-D focus search");
        }
        int i2 = c392820FLp.c;
        FocusTargetNode focusTargetNode = null;
        if (i2 > 0) {
            FocusTargetNode[] focusTargetNodeArr = c392820FLp.a;
            int i3 = 0;
            do {
                FocusTargetNode focusTargetNode2 = focusTargetNodeArr[i3];
                if (C392660FKz.LIZLLL(focusTargetNode2)) {
                    C370530EXw c370530EXwLIZIZ = C392660FKz.LIZIZ(focusTargetNode2);
                    if (LJI(i, c370530EXwLIZIZ, c370530EXw) && (!LJI(i, c370530EXwLIZJ, c370530EXw) || LIZ(c370530EXw, c370530EXwLIZIZ, c370530EXwLIZJ, i) || (!LIZ(c370530EXw, c370530EXwLIZJ, c370530EXwLIZIZ, i) && LJII(i, c370530EXw, c370530EXwLIZIZ) < LJII(i, c370530EXw, c370530EXwLIZJ)))) {
                        focusTargetNode = focusTargetNode2;
                        c370530EXwLIZJ = c370530EXwLIZIZ;
                    }
                }
                i3++;
            } while (i3 < i2);
        }
        return focusTargetNode;
    }

    public static final Boolean LJIIIZ(FocusTargetNode focusTargetNode, int i, Function1<? super FocusTargetNode, Boolean> function1) {
        FocusStateImpl focusStateImplLLFFF = focusTargetNode.LLFFF();
        int[] iArr = C0FLA.LIZ;
        int i2 = iArr[focusStateImplLLFFF.ordinal()];
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3) {
                if (i2 == 4) {
                    if (focusTargetNode.LLFF().LIZ) {
                        return function1.invoke(focusTargetNode);
                    }
                    return Boolean.FALSE;
                }
                throw new NoWhenBranchMatchedException();
            }
            return Boolean.valueOf(LJ(focusTargetNode, i, function1));
        }
        FocusTargetNode focusTargetNodeLIZJ = C392660FKz.LIZJ(focusTargetNode);
        if (focusTargetNodeLIZJ != null) {
            int i3 = iArr[focusTargetNodeLIZJ.LLFFF().ordinal()];
            if (i3 != 1) {
                if (i3 != 2 && i3 != 3) {
                    if (i3 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    "ActiveParent must have a focusedChild".toString();
                    throw new IllegalStateException("ActiveParent must have a focusedChild");
                }
                return Boolean.valueOf(LJFF(focusTargetNode, focusTargetNodeLIZJ, i, function1));
            }
            Boolean boolLJIIIZ = LJIIIZ(focusTargetNodeLIZJ, i, function1);
            if (!Intrinsics.areEqual(boolLJIIIZ, Boolean.FALSE)) {
                return boolLJIIIZ;
            }
            if (focusTargetNodeLIZJ.LLFFF() == FocusStateImpl.ActiveParent) {
                FocusTargetNode focusTargetNodeLIZ = C392660FKz.LIZ(focusTargetNodeLIZJ);
                if (focusTargetNodeLIZ != null) {
                    return Boolean.valueOf(LJFF(focusTargetNode, focusTargetNodeLIZ, i, function1));
                }
                "ActiveParent must have a focusedChild".toString();
                throw new IllegalStateException("ActiveParent must have a focusedChild");
            }
            "Searching for active node in inactive hierarchy".toString();
            throw new IllegalStateException("Searching for active node in inactive hierarchy");
        }
        "ActiveParent must have a focusedChild".toString();
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    }

    public static final boolean LJFF(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2, int i, Function1<? super FocusTargetNode, Boolean> function1) {
        if (LJIIIIZZ(focusTargetNode, focusTargetNode2, i, function1)) {
            return true;
        }
        Boolean bool = (Boolean) C0FBZ.LIZ(focusTargetNode, i, new ALambdaS32S0301000_8(focusTargetNode, focusTargetNode2, (FocusTargetNode) i, (int) function1, (Function1<? super FocusTargetNode, Boolean>) 3));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZ(X.C370530EXw r9, X.C370530EXw r10, X.C370530EXw r11, int r12) {
        /*
            boolean r0 = LIZIZ(r12, r11, r9)
            r8 = 0
            if (r0 != 0) goto L42
            boolean r0 = LIZIZ(r12, r10, r9)
            if (r0 == 0) goto L42
            r6 = 3
            if (r12 != r6) goto L8e
            r0 = 1
        L11:
            java.lang.String r3 = "This function should only be used for 2-D focus search"
            r5 = 6
            r4 = 5
            r2 = 4
            if (r0 == 0) goto L6d
            float r1 = r9.LIZ
            float r0 = r11.LIZJ
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L41
        L20:
            if (r12 == r6) goto L41
            if (r12 == r2) goto L41
            if (r12 != r6) goto L58
            float r1 = r9.LIZ
            float r0 = r10.LIZJ
        L2a:
            float r1 = r1 - r0
            r0 = 0
            float r7 = java.lang.Math.max(r0, r1)
            if (r12 != r6) goto L43
            float r1 = r9.LIZ
            float r0 = r11.LIZ
        L36:
            float r1 = r1 - r0
            r0 = 1065353216(0x3f800000, float:1.0)
            float r0 = java.lang.Math.max(r0, r1)
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 >= 0) goto L42
        L41:
            r8 = 1
        L42:
            return r8
        L43:
            if (r12 != r2) goto L4a
            float r1 = r11.LIZJ
            float r0 = r9.LIZJ
            goto L36
        L4a:
            if (r12 != r4) goto L51
            float r1 = r9.LIZIZ
            float r0 = r11.LIZIZ
            goto L36
        L51:
            if (r12 != r5) goto L90
            float r1 = r11.LIZLLL
            float r0 = r9.LIZLLL
            goto L36
        L58:
            if (r12 != r2) goto L5f
            float r1 = r10.LIZ
            float r0 = r9.LIZJ
            goto L2a
        L5f:
            if (r12 != r4) goto L66
            float r1 = r9.LIZIZ
            float r0 = r10.LIZLLL
            goto L2a
        L66:
            if (r12 != r5) goto L99
            float r1 = r10.LIZIZ
            float r0 = r9.LIZLLL
            goto L2a
        L6d:
            if (r12 != r2) goto L78
            float r1 = r9.LIZJ
            float r0 = r11.LIZ
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto L41
            goto L20
        L78:
            if (r12 != r4) goto L83
            float r1 = r9.LIZIZ
            float r0 = r11.LIZLLL
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L41
            goto L20
        L83:
            if (r12 != r5) goto La2
            float r1 = r9.LIZLLL
            float r0 = r11.LIZIZ
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto L41
            goto L20
        L8e:
            r0 = 0
            goto L11
        L90:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r3.toString()
            r0.<init>(r3)
            throw r0
        L99:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r3.toString()
            r0.<init>(r3)
            throw r0
        La2:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r3.toString()
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.TwoDimensionalFocusSearchKt.LIZ(X.0EXw, X.0EXw, X.0EXw, int):boolean");
    }

    public static final boolean LJIIIIZZ(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2, int i, Function1<? super FocusTargetNode, Boolean> function1) {
        FocusTargetNode focusTargetNodeLIZLLL;
        C392820FLp c392820FLp = new C392820FLp(new FocusTargetNode[16]);
        C0FK7 c0fk7 = focusTargetNode.a;
        if (c0fk7.f1548m) {
            C392820FLp c392820FLp2 = new C392820FLp(new C0FK7[16]);
            C0FK7 c0fk72 = c0fk7.f;
            if (c0fk72 == null) {
                C0FK2.LIZ(c392820FLp2, c0fk7);
            } else {
                c392820FLp2.LIZIZ(c0fk72);
            }
            while (c392820FLp2.LJIIJ()) {
                C0FK7 c0fk7LIZJ = (C0FK7) c392820FLp2.LJIIL(c392820FLp2.c - 1);
                if ((c0fk7LIZJ.d & 1024) == 0) {
                    C0FK2.LIZ(c392820FLp2, c0fk7LIZJ);
                } else {
                    while (true) {
                        if ((c0fk7LIZJ.c & 1024) != 0) {
                            C392820FLp c392820FLp3 = null;
                            do {
                                if (c0fk7LIZJ instanceof FocusTargetNode) {
                                    c392820FLp.LIZIZ(c0fk7LIZJ);
                                } else if ((c0fk7LIZJ.c & 1024) != 0 && (c0fk7LIZJ instanceof C0FKA)) {
                                    int i2 = 0;
                                    for (C0FK7 c0fk73 = ((C0FKA) c0fk7LIZJ).o; c0fk73 != null; c0fk73 = c0fk73.f) {
                                        if ((c0fk73.c & 1024) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                c0fk7LIZJ = c0fk73;
                                            } else {
                                                if (c392820FLp3 == null) {
                                                    c392820FLp3 = new C392820FLp(new C0FK7[16]);
                                                }
                                                if (c0fk7LIZJ != null) {
                                                    c392820FLp3.LIZIZ(c0fk7LIZJ);
                                                    c0fk7LIZJ = null;
                                                }
                                                c392820FLp3.LIZIZ(c0fk73);
                                            }
                                        }
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                c0fk7LIZJ = C0FK2.LIZJ(c392820FLp3);
                            } while (c0fk7LIZJ != null);
                        } else {
                            c0fk7LIZJ = c0fk7LIZJ.f;
                            if (c0fk7LIZJ != null) {
                            }
                        }
                    }
                }
            }
            while (c392820FLp.LJIIJ() && (focusTargetNodeLIZLLL = LIZLLL(c392820FLp, C392660FKz.LIZIZ(focusTargetNode2), i)) != null) {
                if (focusTargetNodeLIZLLL.LLFF().LIZ) {
                    return function1.invoke(focusTargetNodeLIZLLL).booleanValue();
                }
                if (LJFF(focusTargetNodeLIZLLL, focusTargetNode2, i, function1)) {
                    return true;
                }
                c392820FLp.LJIIJJI(focusTargetNodeLIZLLL);
            }
            return false;
        }
        "visitChildren called on an unattached node".toString();
        throw new IllegalStateException("visitChildren called on an unattached node");
    }
}
