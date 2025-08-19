package X;

import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.layout.IntermediateLayoutModifierNode;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.node.NodeCoordinator;

/* renamed from: X.0FK3, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FK3 {
    public static final boolean LJII(int i) {
        return (i & 128) != 0;
    }

    public static final void LIZ(C0FK7 c0fk7) {
        if (c0fk7.f1548m) {
            LIZIZ(c0fk7, -1, 1);
        } else {
            "autoInvalidateInsertedNode called on unattached node".toString();
            throw new IllegalStateException("autoInvalidateInsertedNode called on unattached node");
        }
    }

    public static final void LIZLLL(C0FK7 c0fk7) {
        if (c0fk7.f1548m) {
            LIZIZ(c0fk7, -1, 0);
        } else {
            "autoInvalidateUpdatedNode called on unattached node".toString();
            throw new IllegalStateException("autoInvalidateUpdatedNode called on unattached node");
        }
    }

    public static final int LJI(C0FK7 c0fk7) {
        if (c0fk7 instanceof C0FKA) {
            C0FKA c0fka = (C0FKA) c0fk7;
            int iLJI = c0fka.n;
            for (C0FK7 c0fk72 = c0fka.o; c0fk72 != null; c0fk72 = c0fk72.f) {
                iLJI |= LJI(c0fk72);
            }
            return iLJI;
        }
        return LJFF(c0fk7);
    }

    public static final int LJ(InterfaceC387150Ezu interfaceC387150Ezu) {
        int i;
        if (interfaceC387150Ezu instanceof C0FKM) {
            i = 3;
        } else {
            i = 1;
        }
        if (interfaceC387150Ezu instanceof C0F08) {
            i |= 4;
        }
        if (interfaceC387150Ezu instanceof C0FBU) {
            i |= 8;
        }
        if (interfaceC387150Ezu instanceof InterfaceC392450FKe) {
            i |= 16;
        }
        if ((interfaceC387150Ezu instanceof InterfaceC392510FKk) || (interfaceC387150Ezu instanceof InterfaceC388290F4e)) {
            i |= 32;
        }
        if (interfaceC387150Ezu instanceof C0FKX) {
            i |= 4096;
        }
        if (interfaceC387150Ezu instanceof InterfaceC392440FKd) {
            i |= 2048;
        }
        if (interfaceC387150Ezu instanceof InterfaceC390450FCm) {
            i |= 256;
        }
        if (interfaceC387150Ezu instanceof InterfaceC389080F7f) {
            i |= 64;
        }
        if ((interfaceC387150Ezu instanceof InterfaceC392500FKj) || (interfaceC387150Ezu instanceof C0F09)) {
            return i | 128;
        }
        return i;
    }

    public static final int LJFF(C0FK7 c0fk7) {
        int i;
        int i2 = c0fk7.c;
        if (i2 != 0) {
            return i2;
        }
        if (c0fk7 instanceof C0FI0) {
            i = 3;
        } else {
            i = 1;
        }
        if (c0fk7 instanceof InterfaceC390010FAu) {
            i |= 4;
        }
        if (c0fk7 instanceof C0FKV) {
            i |= 8;
        }
        if (c0fk7 instanceof InterfaceC373440Edn) {
            i |= 16;
        }
        if (c0fk7 instanceof InterfaceC372140Ebh) {
            i |= 32;
        }
        if (c0fk7 instanceof InterfaceC390440FCl) {
            i |= 64;
        }
        if (c0fk7 instanceof InterfaceC392390FJy) {
            i |= 128;
        }
        if (c0fk7 instanceof InterfaceC372910Ecw) {
            i |= 256;
        }
        if (c0fk7 instanceof IntermediateLayoutModifierNode) {
            i |= 512;
        }
        if (c0fk7 instanceof FocusTargetNode) {
            i |= 1024;
        }
        if (c0fk7 instanceof InterfaceC372900Ecv) {
            i |= 2048;
        }
        if (c0fk7 instanceof InterfaceC392560FKp) {
            i |= 4096;
        }
        if (c0fk7 instanceof C0FLE) {
            i |= 8192;
        }
        if (c0fk7 instanceof C0FLF) {
            i |= 16384;
        }
        if (c0fk7 instanceof InterfaceC372170Ebk) {
            i |= 32768;
        }
        if (c0fk7 instanceof C0FLG) {
            i |= 131072;
        }
        if (c0fk7 instanceof InterfaceC392490FKi) {
            return i | 262144;
        }
        return i;
    }

    public static final void LIZIZ(C0FK7 c0fk7, int i, int i2) {
        if (c0fk7 instanceof C0FKA) {
            C0FKA c0fka = (C0FKA) c0fk7;
            LIZJ(c0fk7, c0fka.n & i, i2);
            int i3 = (~c0fka.n) & i;
            for (C0FK7 c0fk72 = c0fka.o; c0fk72 != null; c0fk72 = c0fk72.f) {
                LIZIZ(c0fk72, i3, i2);
            }
            return;
        }
        LIZJ(c0fk7, i & c0fk7.c, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZJ(C0FK7 c0fk7, int i, int i2) {
        boolean z;
        if (i2 == 0 && !c0fk7.LJLLL()) {
            return;
        }
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && (c0fk7 instanceof C0FI0)) {
            C0FK2.LJ(c0fk7).LJJIJ();
            if (i2 == 2) {
                NodeCoordinator nodeCoordinatorLIZLLL = C0FK2.LIZLLL(c0fk7, 2);
                nodeCoordinatorLIZLLL.l = true;
                nodeCoordinatorLIZLLL.y.invoke();
                if (nodeCoordinatorLIZLLL.A != null) {
                    nodeCoordinatorLIZLLL.LLIFFJFJJ(null, false);
                }
            }
        }
        if ((i & 256) != 0 && (c0fk7 instanceof InterfaceC372910Ecw)) {
            C0FK2.LJ(c0fk7).LJJIJ();
        }
        if ((i & 4) != 0 && (c0fk7 instanceof InterfaceC390010FAu)) {
            C0FG0.LIZ((InterfaceC390010FAu) c0fk7);
        }
        if ((i & 8) != 0 && (c0fk7 instanceof C0FKV)) {
            C0FHR.LIZ((C0FKV) c0fk7);
        }
        if ((i & 64) != 0 && (c0fk7 instanceof InterfaceC390440FCl)) {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = C0FK2.LJ(c0fk7).y;
            layoutNodeLayoutDelegate.LJIILJJIL.o = true;
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate.LJIILL;
            if (lookaheadPassDelegate != null) {
                lookaheadPassDelegate.f5073t = true;
            }
        }
        if ((i & 1024) != 0 && (c0fk7 instanceof FocusTargetNode)) {
            if (i2 == 2) {
                c0fk7.LJZI();
            } else {
                C0FK2.LJFF(c0fk7).getFocusOwner().Za((FocusTargetNode) c0fk7);
            }
        }
        if ((i & 2048) != 0 && (c0fk7 instanceof InterfaceC372900Ecv)) {
            InterfaceC372900Ecv interfaceC372900Ecv = (InterfaceC372900Ecv) c0fk7;
            C0FKS c0fks = C0FKS.LIZ;
            C0FKS.LIZIZ = null;
            interfaceC372900Ecv.LJLJJI(c0fks);
            if (C0FKS.LIZIZ != null) {
                if (i2 == 2) {
                    if (interfaceC372900Ecv.getNode().f1548m) {
                        C392820FLp c392820FLp = new C392820FLp(new C0FK7[16]);
                        C0FK7 c0fk72 = interfaceC372900Ecv.getNode().f;
                        if (c0fk72 == null) {
                            C0FK2.LIZ(c392820FLp, interfaceC372900Ecv.getNode());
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
                                                FocusTargetNode focusTargetNode = (FocusTargetNode) c0fk7LIZJ;
                                                C0FK2.LJFF(focusTargetNode).getFocusOwner().Za(focusTargetNode);
                                            } else if ((c0fk7LIZJ.c & 1024) != 0 && (c0fk7LIZJ instanceof C0FKA)) {
                                                int i3 = 0;
                                                for (C0FK7 c0fk73 = ((C0FKA) c0fk7LIZJ).o; c0fk73 != null; c0fk73 = c0fk73.f) {
                                                    if ((c0fk73.c & 1024) != 0) {
                                                        i3++;
                                                        if (i3 == 1) {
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
                                                if (i3 == 1) {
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
                    } else {
                        "visitChildren called on an unattached node".toString();
                        throw new IllegalStateException("visitChildren called on an unattached node");
                    }
                } else {
                    C0FK2.LJFF(interfaceC372900Ecv).getFocusOwner().ab(interfaceC372900Ecv);
                }
            }
        }
        if ((i & 4096) != 0 && (c0fk7 instanceof InterfaceC392560FKp)) {
            InterfaceC392560FKp interfaceC392560FKp = (InterfaceC392560FKp) c0fk7;
            C0FK2.LJFF(interfaceC392560FKp).getFocusOwner().db(interfaceC392560FKp);
        }
    }
}
