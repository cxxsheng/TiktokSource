package X;

import androidx.compose.ui.focus.CustomDestinationResult;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS839S0100000_8;

/* renamed from: X.0FKy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C392650FKy {
    public static final boolean LJIIIIZZ(FocusTargetNode focusTargetNode) {
        LayoutNode layoutNode;
        C0FK8 c0fk8;
        NodeCoordinator nodeCoordinator = focusTargetNode.h;
        if (nodeCoordinator != null && (layoutNode = nodeCoordinator.i) != null && (c0fk8 = layoutNode.i) != null) {
            return c0fk8.requestFocus();
        }
        "Owner not initialized.".toString();
        throw new IllegalStateException("Owner not initialized.");
    }

    public static final FocusTargetNode LJIIIZ(FocusTargetNode focusTargetNode) {
        FocusTargetNode focusTargetNodeLIZJ = C392660FKz.LIZJ(focusTargetNode);
        if (focusTargetNodeLIZJ != null) {
            return focusTargetNodeLIZJ;
        }
        "ActiveParent with no focused child".toString();
        throw new IllegalArgumentException("ActiveParent with no focused child");
    }

    public static final void LIZIZ(FocusTargetNode focusTargetNode) {
        C0FKC.LIZ(focusTargetNode, new ALambdaS839S0100000_8(focusTargetNode, 39));
        int i = C0FL6.LIZIZ[focusTargetNode.LLFFF().ordinal()];
        if (i != 3 && i != 4) {
            return;
        }
        focusTargetNode.LLI(FocusStateImpl.Active);
    }

    public static final boolean LJI(FocusTargetNode focusTargetNode) {
        C0FKB c0fkbLIZ = C0FKL.LIZ(focusTargetNode);
        try {
            if (c0fkbLIZ.LIZJ) {
                c0fkbLIZ.LIZ();
            }
            boolean zLJFF = true;
            c0fkbLIZ.LIZJ = true;
            int i = C0FL6.LIZ[LJ(focusTargetNode, 7).ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3 && i != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    zLJFF = false;
                }
            } else {
                zLJFF = LJFF(focusTargetNode);
            }
            return zLJFF;
        } finally {
            c0fkbLIZ.LIZIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x009b A[PHI: r3
      0x009b: PHI (r3v2 X.0FLp) = (r3v1 X.0FLp), (r3v1 X.0FLp), (r3v4 X.0FLp) binds: [B:37:0x006a, B:39:0x006e, B:54:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[LOOP:2: B:21:0x003c->B:88:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJFF(androidx.compose.ui.focus.FocusTargetNode r9) {
        /*
            Method dump skipped, instructions count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C392650FKy.LJFF(androidx.compose.ui.focus.FocusTargetNode):boolean");
    }

    public static final CustomDestinationResult LIZLLL(FocusTargetNode focusTargetNode, int i) {
        CustomDestinationResult customDestinationResult;
        if (!focusTargetNode.o) {
            focusTargetNode.o = true;
            try {
                FocusRequester focusRequesterInvoke = focusTargetNode.LLFF().LJIIIZ.invoke(new C0FLD(i));
                if (focusRequesterInvoke != FocusRequester.LIZIZ) {
                    if (focusRequesterInvoke == FocusRequester.LIZJ) {
                        return CustomDestinationResult.Cancelled;
                    }
                    if (focusRequesterInvoke.LIZ()) {
                        customDestinationResult = CustomDestinationResult.Redirected;
                    } else {
                        customDestinationResult = CustomDestinationResult.RedirectCancelled;
                    }
                    return customDestinationResult;
                }
            } finally {
                focusTargetNode.o = false;
            }
        }
        return CustomDestinationResult.None;
    }

    public static final CustomDestinationResult LIZJ(FocusTargetNode focusTargetNode, int i) {
        int i2 = C0FL6.LIZIZ[focusTargetNode.LLFFF().ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    CustomDestinationResult customDestinationResultLIZJ = LIZJ(LJIIIZ(focusTargetNode), i);
                    CustomDestinationResult customDestinationResult = CustomDestinationResult.None;
                    if (customDestinationResultLIZJ == customDestinationResult || customDestinationResultLIZJ == null) {
                        if (!focusTargetNode.n) {
                            focusTargetNode.n = true;
                            try {
                                FocusRequester focusRequesterInvoke = focusTargetNode.LLFF().LJIIJ.invoke(new C0FLD(i));
                                if (focusRequesterInvoke != FocusRequester.LIZIZ) {
                                    if (focusRequesterInvoke == FocusRequester.LIZJ) {
                                        customDestinationResult = CustomDestinationResult.Cancelled;
                                    } else if (focusRequesterInvoke.LIZ()) {
                                        customDestinationResult = CustomDestinationResult.Redirected;
                                    } else {
                                        customDestinationResult = CustomDestinationResult.RedirectCancelled;
                                    }
                                }
                            } finally {
                                focusTargetNode.n = false;
                            }
                        }
                        return customDestinationResult;
                    }
                    return customDestinationResultLIZJ;
                }
            } else {
                return CustomDestinationResult.Cancelled;
            }
        }
        return CustomDestinationResult.None;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0074 A[PHI: r10
      0x0074: PHI (r10v2 X.0FLp) = (r10v1 X.0FLp), (r10v1 X.0FLp), (r10v4 X.0FLp) binds: [B:24:0x0043, B:26:0x0047, B:41:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[LOOP:2: B:21:0x003b->B:95:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.ui.focus.CustomDestinationResult LJ(androidx.compose.ui.focus.FocusTargetNode r11, int r12) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C392650FKy.LJ(androidx.compose.ui.focus.FocusTargetNode, int):androidx.compose.ui.focus.CustomDestinationResult");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:139:? A[LOOP:2: B:13:0x0029->B:139:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x00c1 A[EDGE_INSN: B:145:0x00c1->B:67:0x00c1 BREAK  A[LOOP:4: B:57:0x00a6->B:107:0x013b, LOOP_LABEL: LOOP:4: B:57:0x00a6->B:107:0x013b], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:153:? A[LOOP:7: B:64:0x00bc->B:153:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0060 A[PHI: r4
      0x0060: PHI (r4v10 X.0FLp) = (r4v9 X.0FLp), (r4v9 X.0FLp), (r4v12 X.0FLp) binds: [B:16:0x0031, B:18:0x0035, B:33:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0120 A[PHI: r4
      0x0120: PHI (r4v2 X.0FLp) = (r4v1 X.0FLp), (r4v1 X.0FLp), (r4v4 X.0FLp) binds: [B:81:0x00f1, B:83:0x00f5, B:98:0x0125] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJII(androidx.compose.ui.focus.FocusTargetNode r12, androidx.compose.ui.focus.FocusTargetNode r13) {
        /*
            Method dump skipped, instructions count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C392650FKy.LJII(androidx.compose.ui.focus.FocusTargetNode, androidx.compose.ui.focus.FocusTargetNode):boolean");
    }

    public static final boolean LIZ(FocusTargetNode focusTargetNode, boolean z, boolean z2) {
        int i = C0FL6.LIZIZ[focusTargetNode.LLFFF().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    FocusTargetNode focusTargetNodeLIZJ = C392660FKz.LIZJ(focusTargetNode);
                    if (focusTargetNodeLIZJ != null && !LIZ(focusTargetNodeLIZJ, z, z2)) {
                        return false;
                    }
                    focusTargetNode.LLI(FocusStateImpl.Inactive);
                    if (z2) {
                        C392550FKo.LIZIZ(focusTargetNode);
                    }
                }
            } else {
                if (z) {
                    focusTargetNode.LLI(FocusStateImpl.Inactive);
                    if (z2) {
                        C392550FKo.LIZIZ(focusTargetNode);
                        return z;
                    }
                    return z;
                }
                return z;
            }
        } else {
            focusTargetNode.LLI(FocusStateImpl.Inactive);
            if (z2) {
                C392550FKo.LIZIZ(focusTargetNode);
            }
        }
        return true;
    }
}
