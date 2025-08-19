package X;

import androidx.compose.ui.node.BackwardsCompatNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FK5, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FK5 {
    public final LayoutNode LIZ;
    public final C392230FJi LIZIZ;
    public NodeCoordinator LIZJ;
    public final C392320FJr LIZLLL;
    public C0FK7 LJ;
    public C392820FLp<InterfaceC387150Ezu> LJFF;
    public C392820FLp<InterfaceC387150Ezu> LJI;
    public C0FK6 LJII;

    public final void LJ() {
        for (C0FK7 c0fk7 = this.LJ; c0fk7 != null; c0fk7 = c0fk7.f) {
            c0fk7.LL();
            if (c0fk7.i) {
                C0FK3.LIZ(c0fk7);
            }
            if (c0fk7.j) {
                C0FK3.LIZLLL(c0fk7);
            }
            c0fk7.i = false;
            c0fk7.j = false;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        C0FK7 c0fk7 = this.LJ;
        if (c0fk7 == this.LIZLLL) {
            sb.append("]");
        } else {
            while (true) {
                if (c0fk7 == null || c0fk7 == this.LIZLLL) {
                    break;
                }
                sb.append(String.valueOf(c0fk7));
                if (c0fk7.f == this.LIZLLL) {
                    sb.append("]");
                    break;
                }
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                c0fk7 = c0fk7.f;
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final void LJI() {
        C392230FJi c392230FJi;
        C391870FHy c391870FHy;
        NodeCoordinator nodeCoordinator = this.LIZIZ;
        for (C0FK7 c0fk7 = this.LIZLLL.e; c0fk7 != null; c0fk7 = c0fk7.e) {
            C0FI0 c0fi0LIZIZ = C0FK2.LIZIZ(c0fk7);
            if (c0fi0LIZIZ != null) {
                NodeCoordinator nodeCoordinator2 = c0fk7.h;
                if (nodeCoordinator2 != null) {
                    Intrinsics.checkNotNull(nodeCoordinator2, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
                    C391870FHy c391870FHy2 = (C391870FHy) nodeCoordinator2;
                    C0FI0 c0fi0 = c391870FHy2.H;
                    c391870FHy2.H = c0fi0LIZIZ;
                    c391870FHy = c391870FHy2;
                    if (c0fi0 != c0fk7) {
                        InterfaceC392340FJt interfaceC392340FJt = c391870FHy2.A;
                        c391870FHy = c391870FHy2;
                        if (interfaceC392340FJt != null) {
                            interfaceC392340FJt.invalidate();
                            c391870FHy = c391870FHy2;
                        }
                    }
                } else {
                    C391870FHy c391870FHy3 = new C391870FHy(this.LIZ, c0fi0LIZIZ);
                    c0fk7.LLF(c391870FHy3);
                    c391870FHy = c391870FHy3;
                }
                nodeCoordinator.k = c391870FHy;
                c391870FHy.j = nodeCoordinator;
                nodeCoordinator = c391870FHy;
            } else {
                c0fk7.LLF(nodeCoordinator);
            }
        }
        LayoutNode layoutNodeLJJI = this.LIZ.LJJI();
        if (layoutNodeLJJI != null) {
            c392230FJi = layoutNodeLJJI.x.LIZIZ;
        } else {
            c392230FJi = null;
        }
        nodeCoordinator.k = c392230FJi;
        this.LIZJ = nodeCoordinator;
    }

    public final boolean LIZJ(int i) {
        if ((i & this.LJ.d) != 0) {
            return true;
        }
        return false;
    }

    public C0FK5(LayoutNode layoutNode) {
        this.LIZ = layoutNode;
        C392230FJi c392230FJi = new C392230FJi(layoutNode);
        this.LIZIZ = c392230FJi;
        this.LIZJ = c392230FJi;
        C392320FJr c392320FJr = c392230FJi.H;
        this.LIZLLL = c392320FJr;
        this.LJ = c392320FJr;
    }

    public static C0FK7 LIZIZ(C0FK7 c0fk7) {
        if (c0fk7.f1548m) {
            C0FK3.LIZIZ(c0fk7, -1, 2);
            c0fk7.LLD();
            c0fk7.LJLLLLLL();
        }
        C0FK7 c0fk72 = c0fk7.f;
        C0FK7 c0fk73 = c0fk7.e;
        if (c0fk72 != null) {
            c0fk72.e = c0fk73;
            c0fk7.f = null;
        }
        if (c0fk73 != null) {
            c0fk73.f = c0fk72;
            c0fk7.e = null;
        }
        Intrinsics.checkNotNull(c0fk73);
        return c0fk73;
    }

    public static C0FK7 LIZ(InterfaceC387150Ezu interfaceC387150Ezu, C0FK7 c0fk7) {
        C0FK7 backwardsCompatNode;
        if (interfaceC387150Ezu instanceof AbstractC389240F7v) {
            backwardsCompatNode = ((AbstractC389240F7v) interfaceC387150Ezu).LJIILJJIL();
            backwardsCompatNode.c = C0FK3.LJI(backwardsCompatNode);
        } else {
            backwardsCompatNode = new BackwardsCompatNode(interfaceC387150Ezu);
        }
        if (!backwardsCompatNode.f1548m) {
            backwardsCompatNode.i = true;
            C0FK7 c0fk72 = c0fk7.f;
            if (c0fk72 != null) {
                c0fk72.e = backwardsCompatNode;
                backwardsCompatNode.f = c0fk72;
            }
            c0fk7.f = backwardsCompatNode;
            backwardsCompatNode.e = c0fk7;
            return backwardsCompatNode;
        }
        "A ModifierNodeElement cannot return an already attached node from create() ".toString();
        throw new IllegalStateException("A ModifierNodeElement cannot return an already attached node from create() ");
    }

    public final void LIZLLL(C0FK7 c0fk7, NodeCoordinator nodeCoordinator) {
        C392230FJi c392230FJi;
        for (C0FK7 c0fk72 = c0fk7.e; c0fk72 != null; c0fk72 = c0fk72.e) {
            if (c0fk72 == C0FKO.LIZ) {
                LayoutNode layoutNodeLJJI = this.LIZ.LJJI();
                if (layoutNodeLJJI != null) {
                    c392230FJi = layoutNodeLJJI.x.LIZIZ;
                } else {
                    c392230FJi = null;
                }
                nodeCoordinator.k = c392230FJi;
                this.LIZJ = nodeCoordinator;
                return;
            }
            if ((c0fk72.c & 2) != 0) {
                return;
            }
            c0fk72.LLF(nodeCoordinator);
        }
    }

    public static void LJII(InterfaceC387150Ezu interfaceC387150Ezu, InterfaceC387150Ezu interfaceC387150Ezu2, C0FK7 c0fk7) {
        if ((interfaceC387150Ezu instanceof AbstractC389240F7v) && (interfaceC387150Ezu2 instanceof AbstractC389240F7v)) {
            C392420FKb c392420FKb = C0FKO.LIZ;
            Intrinsics.checkNotNull(c0fk7, "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe");
            ((AbstractC389240F7v) interfaceC387150Ezu2).LJIJJLI(c0fk7);
            if (c0fk7.f1548m) {
                C0FK3.LIZLLL(c0fk7);
                return;
            } else {
                c0fk7.j = true;
                return;
            }
        }
        if (c0fk7 instanceof BackwardsCompatNode) {
            BackwardsCompatNode backwardsCompatNode = (BackwardsCompatNode) c0fk7;
            if (backwardsCompatNode.f1548m) {
                backwardsCompatNode.LLFFF();
            }
            backwardsCompatNode.n = interfaceC387150Ezu2;
            backwardsCompatNode.c = C0FK3.LJ(interfaceC387150Ezu2);
            if (backwardsCompatNode.f1548m) {
                backwardsCompatNode.LLFF(false);
            }
            if (c0fk7.f1548m) {
                C0FK3.LIZLLL(c0fk7);
                return;
            } else {
                c0fk7.j = true;
                return;
            }
        }
        "Unknown Modifier.Node type".toString();
        throw new IllegalStateException("Unknown Modifier.Node type");
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ee, code lost:
    
        if ((r19 % 2) != 0) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00f0, code lost:
    
        r18 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f2, code lost:
    
        r4 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f3, code lost:
    
        if (r4 > r14) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f5, code lost:
    
        if (r4 == r13) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f7, code lost:
    
        if (r4 == r14) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0105, code lost:
    
        if (r7[(r4 + 1) + r20] >= r7[(r4 - 1) + r20]) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0107, code lost:
    
        r3 = r7[(r4 + 1) + r20];
        r2 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x010e, code lost:
    
        r1 = r26 - ((r5 - r2) - r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0113, code lost:
    
        if (r14 == 0) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0115, code lost:
    
        if (r2 != r3) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0117, code lost:
    
        r17 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0119, code lost:
    
        if (r2 <= r12) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x011d, code lost:
    
        if (r1 <= r25) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x011f, code lost:
    
        r15 = r2 - 1;
        r16 = r1 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x012a, code lost:
    
        if (r8.LIZ(r15, r16) == false) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x012c, code lost:
    
        r2 = r15;
        r1 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0130, code lost:
    
        r7[r20 + r4] = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0134, code lost:
    
        if (r18 == false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0136, code lost:
    
        r0 = r19 - r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0138, code lost:
    
        if (r0 < r13) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x013a, code lost:
    
        if (r0 > r14) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0140, code lost:
    
        if (r10[r0 + r20] < r2) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0142, code lost:
    
        r6[0] = r2;
        r6[1] = r1;
        r6[2] = r3;
        r6[3] = r17;
        r6[4] = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0151, code lost:
    
        r4 = r4 + 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0154, code lost:
    
        r17 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0157, code lost:
    
        r3 = r7[(r4 - 1) + r20];
        r2 = r3 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0160, code lost:
    
        r18 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01e2, code lost:
    
        r14 = r14 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(int r32, X.C392820FLp<X.InterfaceC387150Ezu> r33, X.C392820FLp<X.InterfaceC387150Ezu> r34, X.C0FK7 r35, boolean r36) {
        /*
            Method dump skipped, instructions count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0FK5.LJFF(int, X.0FLp, X.0FLp, X.0FK7, boolean):void");
    }
}
