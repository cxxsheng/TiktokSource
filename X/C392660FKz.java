package X;

import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: X.0FKz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C392660FKz {
    public static final C370530EXw LIZIZ(FocusTargetNode focusTargetNode) {
        C370530EXw c370530EXwLJJIIJ;
        NodeCoordinator nodeCoordinator = focusTargetNode.h;
        if (nodeCoordinator == null || (c370530EXwLJJIIJ = C392360FJv.LIZIZ(nodeCoordinator).LJJIIJ(nodeCoordinator, false)) == null) {
            return C370530EXw.LJ;
        }
        return c370530EXwLJJIIJ;
    }

    public static final boolean LIZLLL(FocusTargetNode focusTargetNode) {
        LayoutNode layoutNode;
        NodeCoordinator nodeCoordinator;
        LayoutNode layoutNode2;
        NodeCoordinator nodeCoordinator2 = focusTargetNode.h;
        if (nodeCoordinator2 != null && (layoutNode = nodeCoordinator2.i) != null && layoutNode.LJJIJL() && (nodeCoordinator = focusTargetNode.h) != null && (layoutNode2 = nodeCoordinator.i) != null && layoutNode2.LJJIJIL()) {
            return true;
        }
        return false;
    }

    public static final FocusTargetNode LIZ(FocusTargetNode focusTargetNode) {
        int i = C0FL4.LIZIZ[focusTargetNode.LLFFF().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return null;
                    }
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                C0FK7 c0fk7 = focusTargetNode.a;
                if (c0fk7.f1548m) {
                    C392820FLp c392820FLp = new C392820FLp(new C0FK7[16]);
                    C0FK7 c0fk72 = c0fk7.f;
                    if (c0fk72 == null) {
                        C0FK2.LIZ(c392820FLp, c0fk7);
                    } else {
                        c392820FLp.LIZIZ(c0fk72);
                    }
                    while (c392820FLp.LJIIJ()) {
                        C0FK7 c0fk7LIZJ = (C0FK7) c392820FLp.LJIIL(c392820FLp.c - 1);
                        if ((c0fk7LIZJ.d & 1024) == 0) {
                            C0FK2.LIZ(c392820FLp, c0fk7LIZJ);
                        } else {
                            while (true) {
                                if ((c0fk7LIZJ.c & 1024) != 0) {
                                    C392820FLp c392820FLp2 = null;
                                    do {
                                        if (c0fk7LIZJ instanceof FocusTargetNode) {
                                            FocusTargetNode focusTargetNodeLIZ = LIZ((FocusTargetNode) c0fk7LIZJ);
                                            if (focusTargetNodeLIZ != null) {
                                                return focusTargetNodeLIZ;
                                            }
                                        } else if ((c0fk7LIZJ.c & 1024) != 0 && (c0fk7LIZJ instanceof C0FKA)) {
                                            int i2 = 0;
                                            for (C0FK7 c0fk73 = ((C0FKA) c0fk7LIZJ).o; c0fk73 != null; c0fk73 = c0fk73.f) {
                                                if ((c0fk73.c & 1024) != 0) {
                                                    i2++;
                                                    if (i2 == 1) {
                                                        c0fk7LIZJ = c0fk73;
                                                    } else {
                                                        if (c392820FLp2 == null) {
                                                            c392820FLp2 = new C392820FLp(new C0FK7[16]);
                                                        }
                                                        if (c0fk7LIZJ != null) {
                                                            c392820FLp2.LIZIZ(c0fk7LIZJ);
                                                            c0fk7LIZJ = null;
                                                        }
                                                        c392820FLp2.LIZIZ(c0fk73);
                                                    }
                                                }
                                            }
                                            if (i2 == 1) {
                                            }
                                        }
                                        c0fk7LIZJ = C0FK2.LIZJ(c392820FLp2);
                                    } while (c0fk7LIZJ != null);
                                } else {
                                    c0fk7LIZJ = c0fk7LIZJ.f;
                                    if (c0fk7LIZJ != null) {
                                    }
                                }
                            }
                        }
                    }
                    return null;
                }
                "visitChildren called on an unattached node".toString();
                throw new IllegalStateException("visitChildren called on an unattached node");
            }
        }
        return focusTargetNode;
    }

    public static final FocusTargetNode LIZJ(FocusTargetNode focusTargetNode) {
        C0FK7 c0fk7 = focusTargetNode.a;
        if (!c0fk7.f1548m) {
            return null;
        }
        C392820FLp c392820FLp = new C392820FLp(new C0FK7[16]);
        C0FK7 c0fk72 = c0fk7.f;
        if (c0fk72 == null) {
            C0FK2.LIZ(c392820FLp, c0fk7);
        } else {
            c392820FLp.LIZIZ(c0fk72);
        }
        while (c392820FLp.LJIIJ()) {
            C0FK7 c0fk7LIZJ = (C0FK7) c392820FLp.LJIIL(c392820FLp.c - 1);
            if ((c0fk7LIZJ.d & 1024) == 0) {
                C0FK2.LIZ(c392820FLp, c0fk7LIZJ);
            } else {
                while (true) {
                    if ((c0fk7LIZJ.c & 1024) != 0) {
                        C392820FLp c392820FLp2 = null;
                        do {
                            if (c0fk7LIZJ instanceof FocusTargetNode) {
                                FocusTargetNode focusTargetNode2 = (FocusTargetNode) c0fk7LIZJ;
                                if (focusTargetNode2.a.f1548m) {
                                    int i = C0FL4.LIZIZ[focusTargetNode2.LLFFF().ordinal()];
                                    if (i == 1 || i == 2 || i == 3) {
                                        return focusTargetNode2;
                                    }
                                }
                            } else if ((c0fk7LIZJ.c & 1024) != 0 && (c0fk7LIZJ instanceof C0FKA)) {
                                int i2 = 0;
                                for (C0FK7 c0fk73 = ((C0FKA) c0fk7LIZJ).o; c0fk73 != null; c0fk73 = c0fk73.f) {
                                    if ((c0fk73.c & 1024) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            c0fk7LIZJ = c0fk73;
                                        } else {
                                            if (c392820FLp2 == null) {
                                                c392820FLp2 = new C392820FLp(new C0FK7[16]);
                                            }
                                            if (c0fk7LIZJ != null) {
                                                c392820FLp2.LIZIZ(c0fk7LIZJ);
                                                c0fk7LIZJ = null;
                                            }
                                            c392820FLp2.LIZIZ(c0fk73);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            c0fk7LIZJ = C0FK2.LIZJ(c392820FLp2);
                        } while (c0fk7LIZJ != null);
                    } else {
                        c0fk7LIZJ = c0fk7LIZJ.f;
                        if (c0fk7LIZJ != null) {
                        }
                    }
                }
            }
        }
        return null;
    }
}
