package androidx.compose.ui.focus;

import X.C0FBZ;
import X.C0FK2;
import X.C0FK7;
import X.C0FKA;
import X.C0FL2;
import X.C0FL9;
import X.C392660FKz;
import X.C392820FLp;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS32S0301000_8;

/* loaded from: classes54.dex */
public final class OneDimensionalFocusSearchKt {
    public static final boolean LIZIZ(FocusTargetNode focusTargetNode, Function1<? super FocusTargetNode, Boolean> function1) {
        int i = C0FL9.LIZ[focusTargetNode.LLFFF().ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i == 4) {
                    if (focusTargetNode.LLFF().LIZ) {
                        return function1.invoke(focusTargetNode).booleanValue();
                    }
                    return LJ(focusTargetNode, function1);
                }
                throw new NoWhenBranchMatchedException();
            }
            return LJ(focusTargetNode, function1);
        }
        FocusTargetNode focusTargetNodeLIZJ = C392660FKz.LIZJ(focusTargetNode);
        if (focusTargetNodeLIZJ != null) {
            if (LIZIZ(focusTargetNodeLIZJ, function1) || LIZJ(focusTargetNode, focusTargetNodeLIZJ, 1, function1)) {
                return true;
            }
            return false;
        }
        "ActiveParent must have a focusedChild".toString();
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    }

    public static final boolean LIZ(FocusTargetNode focusTargetNode, Function1<? super FocusTargetNode, Boolean> function1) {
        FocusStateImpl focusStateImplLLFFF = focusTargetNode.LLFFF();
        int[] iArr = C0FL9.LIZ;
        int i = iArr[focusStateImplLLFFF.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i == 4) {
                    if (!LIZLLL(focusTargetNode, function1) && (!focusTargetNode.LLFF().LIZ || !function1.invoke(focusTargetNode).booleanValue())) {
                        return false;
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                return LIZLLL(focusTargetNode, function1);
            }
        } else {
            FocusTargetNode focusTargetNodeLIZJ = C392660FKz.LIZJ(focusTargetNode);
            if (focusTargetNodeLIZJ != null) {
                int i2 = iArr[focusTargetNodeLIZJ.LLFFF().ordinal()];
                if (i2 != 1) {
                    if (i2 != 2 && i2 != 3) {
                        if (i2 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        "ActiveParent must have a focusedChild".toString();
                        throw new IllegalStateException("ActiveParent must have a focusedChild");
                    }
                    return LIZJ(focusTargetNode, focusTargetNodeLIZJ, 2, function1);
                }
                if (!LIZ(focusTargetNodeLIZJ, function1) && !LIZJ(focusTargetNode, focusTargetNodeLIZJ, 2, function1) && (!focusTargetNodeLIZJ.LLFF().LIZ || !function1.invoke(focusTargetNodeLIZJ).booleanValue())) {
                    return false;
                }
            } else {
                "ActiveParent must have a focusedChild".toString();
                throw new IllegalStateException("ActiveParent must have a focusedChild");
            }
        }
        return true;
    }

    public static final boolean LIZLLL(FocusTargetNode focusTargetNode, Function1<? super FocusTargetNode, Boolean> function1) {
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
                                    int i = 0;
                                    for (C0FK7 c0fk73 = ((C0FKA) c0fk7LIZJ).o; c0fk73 != null; c0fk73 = c0fk73.f) {
                                        if ((c0fk73.c & 1024) != 0) {
                                            i++;
                                            if (i == 1) {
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
            ArraysKt___ArraysJvmKt.sortWith(c392820FLp.a, C0FL2.a, 0, c392820FLp.c);
            int i2 = c392820FLp.c;
            if (i2 > 0) {
                int i3 = i2 - 1;
                Object[] objArr = c392820FLp.a;
                do {
                    FocusTargetNode focusTargetNode2 = (FocusTargetNode) objArr[i3];
                    if (C392660FKz.LIZLLL(focusTargetNode2) && LIZ(focusTargetNode2, function1)) {
                        return true;
                    }
                    i3--;
                } while (i3 >= 0);
            }
            return false;
        }
        "visitChildren called on an unattached node".toString();
        throw new IllegalStateException("visitChildren called on an unattached node");
    }

    public static final boolean LJ(FocusTargetNode focusTargetNode, Function1<? super FocusTargetNode, Boolean> function1) {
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
                                    int i = 0;
                                    for (C0FK7 c0fk73 = ((C0FKA) c0fk7LIZJ).o; c0fk73 != null; c0fk73 = c0fk73.f) {
                                        if ((c0fk73.c & 1024) != 0) {
                                            i++;
                                            if (i == 1) {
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
            ArraysKt___ArraysJvmKt.sortWith(c392820FLp.a, C0FL2.a, 0, c392820FLp.c);
            int i2 = c392820FLp.c;
            if (i2 > 0) {
                Object[] objArr = c392820FLp.a;
                int i3 = 0;
                do {
                    FocusTargetNode focusTargetNode2 = (FocusTargetNode) objArr[i3];
                    if (C392660FKz.LIZLLL(focusTargetNode2) && LIZIZ(focusTargetNode2, function1)) {
                        return true;
                    }
                    i3++;
                } while (i3 < i2);
                return false;
            }
            return false;
        }
        "visitChildren called on an unattached node".toString();
        throw new IllegalStateException("visitChildren called on an unattached node");
    }

    public static final boolean LIZJ(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2, int i, Function1<? super FocusTargetNode, Boolean> function1) {
        if (LJFF(focusTargetNode, focusTargetNode2, i, function1)) {
            return true;
        }
        Boolean bool = (Boolean) C0FBZ.LIZ(focusTargetNode, i, new ALambdaS32S0301000_8(focusTargetNode, focusTargetNode2, (FocusTargetNode) i, (int) function1, (Function1<? super FocusTargetNode, Boolean>) 2));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:121:0x0199, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x017f A[PHI: r3
      0x017f: PHI (r3v3 X.0FLp) = (r3v2 X.0FLp), (r3v2 X.0FLp), (r3v5 X.0FLp) binds: [B:95:0x0150, B:97:0x0154, B:112:0x0184] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:165:? A[LOOP:8: B:90:0x013d->B:165:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJFF(androidx.compose.ui.focus.FocusTargetNode r11, androidx.compose.ui.focus.FocusTargetNode r12, int r13, kotlin.jvm.functions.Function1<? super androidx.compose.ui.focus.FocusTargetNode, java.lang.Boolean> r14) {
        /*
            Method dump skipped, instructions count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.OneDimensionalFocusSearchKt.LJFF(androidx.compose.ui.focus.FocusTargetNode, androidx.compose.ui.focus.FocusTargetNode, int, kotlin.jvm.functions.Function1):boolean");
    }
}
