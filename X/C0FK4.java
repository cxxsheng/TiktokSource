package X;

import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import java.util.Comparator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FK4, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FK4 {
    public final LayoutNode LIZ;
    public final C0FKR LIZIZ;
    public boolean LIZJ;
    public final C0FK9 LIZLLL;
    public final C392820FLp<InterfaceC392460FKf> LJ;
    public final long LJFF;
    public final C392820FLp<C0FKU> LJI;
    public C0F43 LJII;

    public final void LJIIIZ() {
        if (this.LIZIZ.LIZIZ()) {
            if (this.LIZ.LJJIJIL()) {
                if (this.LIZ.LJJIJL()) {
                    if (!this.LIZJ) {
                        if (this.LJII != null) {
                            this.LIZJ = true;
                            try {
                                if (!this.LIZIZ.LIZ.LIZJ()) {
                                    LayoutNode layoutNode = this.LIZ;
                                    if (layoutNode.c != null) {
                                        LJIIL(layoutNode, true);
                                    } else {
                                        LJIIJJI(layoutNode);
                                    }
                                }
                                LJIIL(this.LIZ, false);
                                return;
                            } finally {
                                this.LIZJ = false;
                            }
                        }
                        return;
                    }
                    "performMeasureAndLayout called during measure layout".toString();
                    throw new IllegalArgumentException("performMeasureAndLayout called during measure layout");
                }
                "performMeasureAndLayout called with unplaced root".toString();
                throw new IllegalArgumentException("performMeasureAndLayout called with unplaced root");
            }
            "performMeasureAndLayout called with unattached root".toString();
            throw new IllegalArgumentException("performMeasureAndLayout called with unattached root");
        }
    }

    public static boolean LJFF(LayoutNode layoutNode) {
        LayoutNodeLayoutDelegate.MeasurePassDelegate measurePassDelegate = layoutNode.y.LJIILJJIL;
        if (measurePassDelegate.k != LayoutNode.UsageByParent.InMeasureBlock && !measurePassDelegate.s.LJFF()) {
            return false;
        }
        return true;
    }

    public static boolean LJI(LayoutNode layoutNode) {
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate;
        C0FHE c0fhe;
        if (layoutNode.LJIL() == LayoutNode.UsageByParent.InMeasureBlock || ((lookaheadPassDelegate = layoutNode.y.LJIILL) != null && (c0fhe = lookaheadPassDelegate.p) != null && c0fhe.LJFF())) {
            return true;
        }
        return false;
    }

    public C0FK4(LayoutNode layoutNode) {
        this.LIZ = layoutNode;
        C0FK8.LJI.getClass();
        this.LIZIZ = new C0FKR();
        this.LIZLLL = new C0FK9();
        this.LJ = new C392820FLp<>(new InterfaceC392460FKf[16]);
        this.LJFF = 1L;
        this.LJI = new C392820FLp<>(new C0FKU[16]);
    }

    public final void LJIIJJI(LayoutNode layoutNode) {
        C392820FLp<LayoutNode> c392820FLpLJJIII = layoutNode.LJJIII();
        int i = c392820FLpLJJIII.c;
        if (i > 0) {
            LayoutNode[] layoutNodeArr = c392820FLpLJJIII.a;
            int i2 = 0;
            do {
                LayoutNode layoutNode2 = layoutNodeArr[i2];
                if (LJFF(layoutNode2)) {
                    if (C0FKT.LIZ(layoutNode2)) {
                        LJIIL(layoutNode2, true);
                    } else {
                        LJIIJJI(layoutNode2);
                    }
                }
                i2++;
            } while (i2 < i);
        }
    }

    public final void LJIIZILJ(long j) {
        C0F43 c0f43 = this.LJII;
        boolean z = false;
        if (c0f43 == null || !C0F43.LIZIZ(c0f43.LIZ, j)) {
            if (!this.LIZJ) {
                this.LJII = new C0F43(j);
                LayoutNode layoutNode = this.LIZ;
                LayoutNode layoutNode2 = layoutNode.c;
                if (layoutNode2 != null) {
                    layoutNode.y.LJI = true;
                }
                layoutNode.y.LIZLLL = true;
                C0FKR c0fkr = this.LIZIZ;
                if (layoutNode2 != null) {
                    z = true;
                }
                c0fkr.LIZ(layoutNode, z);
                return;
            }
            "updateRootConstraints called while measuring".toString();
            throw new IllegalArgumentException("updateRootConstraints called while measuring");
        }
    }

    public final void LIZ(boolean z) {
        if (z) {
            C0FK9 c0fk9 = this.LIZLLL;
            LayoutNode layoutNode = this.LIZ;
            c0fk9.LIZ.LJFF();
            c0fk9.LIZ.LIZIZ(layoutNode);
            layoutNode.D = true;
        }
        C0FK9 c0fk92 = this.LIZLLL;
        C392820FLp<LayoutNode> c392820FLp = c0fk92.LIZ;
        ArraysKt___ArraysJvmKt.sortWith(c392820FLp.a, new Comparator<LayoutNode>() { // from class: X.0FKK
            @Override // java.util.Comparator
            public final int compare(LayoutNode layoutNode2, LayoutNode layoutNode3) {
                LayoutNode layoutNode4 = layoutNode2;
                LayoutNode layoutNode5 = layoutNode3;
                int iCompare = Intrinsics.compare(layoutNode5.j, layoutNode4.j);
                if (iCompare == 0) {
                    return Intrinsics.compare(layoutNode4.hashCode(), layoutNode5.hashCode());
                }
                return iCompare;
            }
        }, 0, c392820FLp.c);
        int i = c0fk92.LIZ.c;
        LayoutNode[] layoutNodeArr = c0fk92.LIZIZ;
        if (layoutNodeArr == null || layoutNodeArr.length < i) {
            layoutNodeArr = new LayoutNode[Math.max(16, i)];
        }
        c0fk92.LIZIZ = null;
        for (int i2 = 0; i2 < i; i2++) {
            layoutNodeArr[i2] = c0fk92.LIZ.a[i2];
        }
        c0fk92.LIZ.LJFF();
        for (int i3 = i - 1; -1 < i3; i3--) {
            LayoutNode layoutNode2 = layoutNodeArr[i3];
            Intrinsics.checkNotNull(layoutNode2);
            if (layoutNode2.D) {
                C0FK9.LIZ(layoutNode2);
            }
        }
        c0fk92.LIZIZ = layoutNodeArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJII(Function0<Unit> function0) {
        boolean z;
        C392780FLl c392780FLl;
        if (this.LIZ.LJJIJIL()) {
            if (this.LIZ.LJJIJL()) {
                if (!this.LIZJ) {
                    int i = 0;
                    Object[] objArr = 0;
                    if (this.LJII != null) {
                        this.LIZJ = true;
                        try {
                            if (this.LIZIZ.LIZIZ()) {
                                C0FKR c0fkr = this.LIZIZ;
                                z = false;
                                while (c0fkr.LIZIZ()) {
                                    boolean z2 = !c0fkr.LIZ.LIZJ();
                                    if (z2) {
                                        c392780FLl = c0fkr.LIZ;
                                    } else {
                                        c392780FLl = c0fkr.LIZIZ;
                                    }
                                    LayoutNode layoutNodeLIZLLL = c392780FLl.LIZLLL();
                                    boolean zLJIIJ = LJIIJ(layoutNodeLIZLLL, z2, true);
                                    if (layoutNodeLIZLLL == this.LIZ && zLJIIJ) {
                                        z = true;
                                    }
                                }
                                if (function0 != null) {
                                    function0.invoke();
                                }
                            } else {
                                z = false;
                            }
                        } finally {
                            this.LIZJ = false;
                        }
                    } else {
                        z = false;
                    }
                    C392820FLp<InterfaceC392460FKf> c392820FLp = this.LJ;
                    int i2 = c392820FLp.c;
                    if (i2 > 0) {
                        InterfaceC392460FKf[] interfaceC392460FKfArr = c392820FLp.a;
                        do {
                            interfaceC392460FKfArr[i].LIZIZ();
                            i++;
                        } while (i < i2);
                    }
                    this.LJ.LJFF();
                    return z;
                }
                "performMeasureAndLayout called during measure layout".toString();
                throw new IllegalArgumentException("performMeasureAndLayout called during measure layout");
            }
            "performMeasureAndLayout called with unplaced root".toString();
            throw new IllegalArgumentException("performMeasureAndLayout called with unplaced root");
        }
        "performMeasureAndLayout called with unattached root".toString();
        throw new IllegalArgumentException("performMeasureAndLayout called with unattached root");
    }

    public final void LJIIL(LayoutNode layoutNode, boolean z) {
        C0F43 c0f43;
        if (layoutNode == this.LIZ) {
            c0f43 = this.LJII;
            Intrinsics.checkNotNull(c0f43);
        } else {
            c0f43 = null;
        }
        if (z) {
            LIZIZ(layoutNode, c0f43);
        } else {
            LIZJ(layoutNode, c0f43);
        }
    }

    public final void LIZLLL(LayoutNode layoutNode, boolean z) {
        C392780FLl c392780FLl;
        boolean z2;
        C0FKR c0fkr = this.LIZIZ;
        if (z) {
            c392780FLl = c0fkr.LIZ;
        } else {
            c392780FLl = c0fkr.LIZIZ;
        }
        if (c392780FLl.LIZJ()) {
            return;
        }
        if (this.LIZJ) {
            if (z) {
                z2 = layoutNode.y.LJI;
            } else {
                z2 = layoutNode.y.LIZLLL;
            }
            if (!z2) {
                LJ(layoutNode, z);
                return;
            } else {
                "node not yet measured".toString();
                throw new IllegalArgumentException("node not yet measured");
            }
        }
        "forceMeasureTheSubtree should be executed during the measureAndLayout pass".toString();
        throw new IllegalStateException("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
    }

    public final boolean LIZIZ(LayoutNode layoutNode, C0F43 c0f43) {
        boolean zLJJLIIIJL;
        C0F43 c0f432;
        if (layoutNode.c == null) {
            return false;
        }
        if (c0f43 != null) {
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNode.y.LJIILL;
            Intrinsics.checkNotNull(lookaheadPassDelegate);
            zLJJLIIIJL = lookaheadPassDelegate.LJJLIIIJL(c0f43.LIZ);
        } else {
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate2 = layoutNode.y.LJIILL;
            if (lookaheadPassDelegate2 != null && (c0f432 = lookaheadPassDelegate2.l) != null) {
                Intrinsics.checkNotNull(lookaheadPassDelegate2);
                zLJJLIIIJL = lookaheadPassDelegate2.LJJLIIIJL(c0f432.LIZ);
            } else {
                zLJJLIIIJL = false;
            }
        }
        LayoutNode layoutNodeLJJI = layoutNode.LJJI();
        if (zLJJLIIIJL && layoutNodeLJJI != null) {
            if (layoutNodeLJJI.c == null) {
                LJIILLIIL(layoutNodeLJJI, false);
            } else {
                if (layoutNode.LJIL() == LayoutNode.UsageByParent.InMeasureBlock) {
                    LJIILJJIL(layoutNodeLJJI, false);
                    return zLJJLIIIJL;
                }
                if (layoutNode.LJIL() == LayoutNode.UsageByParent.InLayoutBlock) {
                    LJIILIIL(layoutNodeLJJI, false);
                    return zLJJLIIIJL;
                }
            }
        }
        return zLJJLIIIJL;
    }

    public final boolean LIZJ(LayoutNode layoutNode, C0F43 c0f43) {
        boolean zLJJLJ;
        if (c0f43 != null) {
            if (layoutNode.u == LayoutNode.UsageByParent.NotUsed) {
                layoutNode.LJIIL();
            }
            zLJJLJ = layoutNode.y.LJIILJJIL.LJJLJ(c0f43.LIZ);
        } else {
            LayoutNodeLayoutDelegate.MeasurePassDelegate measurePassDelegate = layoutNode.y.LJIILJJIL;
            if (measurePassDelegate.i) {
                C0F43 c0f432 = new C0F43(measurePassDelegate.d);
                if (layoutNode.u == LayoutNode.UsageByParent.NotUsed) {
                    layoutNode.LJIIL();
                }
                zLJJLJ = layoutNode.y.LJIILJJIL.LJJLJ(c0f432.LIZ);
            } else {
                zLJJLJ = false;
            }
        }
        LayoutNode layoutNodeLJJI = layoutNode.LJJI();
        if (zLJJLJ && layoutNodeLJJI != null) {
            LayoutNode.UsageByParent usageByParent = layoutNode.y.LJIILJJIL.k;
            if (usageByParent == LayoutNode.UsageByParent.InMeasureBlock) {
                LJIILLIIL(layoutNodeLJJI, false);
            } else if (usageByParent == LayoutNode.UsageByParent.InLayoutBlock) {
                LJIILL(layoutNodeLJJI, false);
                return zLJJLJ;
            }
        }
        return zLJJLJ;
    }

    public final boolean LJIILIIL(LayoutNode layoutNode, boolean z) {
        int i = C0FKG.LIZ[layoutNode.y.LIZJ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4 && i != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    return false;
                }
            }
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.y;
            if ((layoutNodeLayoutDelegate.LJI || layoutNodeLayoutDelegate.LJII) && !z) {
                return false;
            }
            layoutNodeLayoutDelegate.LJII = true;
            layoutNodeLayoutDelegate.LJIIIIZZ = true;
            layoutNodeLayoutDelegate.LJ = true;
            layoutNodeLayoutDelegate.LJFF = true;
            if (layoutNode.E) {
                return false;
            }
            LayoutNode layoutNodeLJJI = layoutNode.LJJI();
            if (!Intrinsics.areEqual(layoutNode.LJJIJLIJ(), Boolean.TRUE) || (layoutNodeLJJI != null && (layoutNodeLJJI.y.LJI || layoutNodeLJJI.y.LJII))) {
                if (layoutNode.LJJIJL() && (layoutNodeLJJI == null || (!layoutNodeLJJI.y.LJ && !layoutNodeLJJI.y.LIZLLL))) {
                    this.LIZIZ.LIZ(layoutNode, false);
                }
            } else {
                this.LIZIZ.LIZ(layoutNode, true);
            }
            if (!this.LIZJ) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LJIILL(LayoutNode layoutNode, boolean z) {
        LayoutNode layoutNodeLJJI;
        int i = C0FKG.LIZ[layoutNode.y.LIZJ.ordinal()];
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            if (i == 5) {
                if (!z) {
                    boolean zLJJIJL = layoutNode.LJJIJL();
                    LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.y;
                    if (zLJJIJL == layoutNodeLayoutDelegate.LJIILJJIL.r && (layoutNodeLayoutDelegate.LIZLLL || layoutNodeLayoutDelegate.LJ)) {
                        return false;
                    }
                }
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = layoutNode.y;
                layoutNodeLayoutDelegate2.LJ = true;
                layoutNodeLayoutDelegate2.LJFF = true;
                if (layoutNode.E) {
                    return false;
                }
                if (layoutNodeLayoutDelegate2.LJIILJJIL.r && ((layoutNodeLJJI = layoutNode.LJJI()) == null || (!layoutNodeLJJI.y.LJ && !layoutNodeLJJI.y.LIZLLL))) {
                    this.LIZIZ.LIZ(layoutNode, false);
                }
                if (!this.LIZJ) {
                    return true;
                }
                return false;
            }
            throw new NoWhenBranchMatchedException();
        }
        return false;
    }

    public final boolean LJIILLIIL(LayoutNode layoutNode, boolean z) {
        LayoutNode layoutNodeLJJI;
        int i = C0FKG.LIZ[layoutNode.y.LIZJ.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3 && i != 4) {
                if (i == 5) {
                    LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.y;
                    if (layoutNodeLayoutDelegate.LIZLLL && !z) {
                        return false;
                    }
                    layoutNodeLayoutDelegate.LIZLLL = true;
                    if (layoutNode.E) {
                        return false;
                    }
                    if ((layoutNode.LJJIJL() || (layoutNode.y.LIZLLL && LJFF(layoutNode))) && ((layoutNodeLJJI = layoutNode.LJJI()) == null || !layoutNodeLJJI.y.LIZLLL)) {
                        this.LIZIZ.LIZ(layoutNode, false);
                    }
                    if (!this.LIZJ) {
                        return true;
                    }
                    return false;
                }
                throw new NoWhenBranchMatchedException();
            }
            this.LJI.LIZIZ(new C0FKU(layoutNode, false, z));
            return false;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x008f, code lost:
    
        if (r7.LIZIZ.LIZIZ(r1) == false) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(androidx.compose.ui.node.LayoutNode r9, boolean r10) {
        /*
            r8 = this;
            X.0FLp r0 = r9.LJJIII()
            int r6 = r0.c
            r5 = 0
            r4 = 1
            if (r6 <= 0) goto L1d
            T[] r3 = r0.a
            r2 = 0
        Ld:
            r1 = r3[r2]
            androidx.compose.ui.node.LayoutNode r1 = (androidx.compose.ui.node.LayoutNode) r1
            if (r10 != 0) goto L45
            boolean r0 = LJFF(r1)
            if (r0 != 0) goto L4b
        L19:
            int r2 = r2 + 1
            if (r2 < r6) goto Ld
        L1d:
            if (r10 == 0) goto L40
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r9.y
            boolean r0 = r0.LJI
        L23:
            if (r0 == 0) goto L34
            X.0FKR r1 = r8.LIZIZ
            X.0FLl r0 = r1.LIZ
            boolean r0 = r0.LIZIZ(r9)
            if (r10 == 0) goto L35
            if (r0 == 0) goto L34
        L31:
            r8.LJIIJ(r9, r10, r5)
        L34:
            return
        L35:
            if (r0 != 0) goto L31
            X.0FLl r0 = r1.LIZIZ
            boolean r0 = r0.LIZIZ(r9)
            if (r0 == 0) goto L34
            goto L31
        L40:
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r9.y
            boolean r0 = r0.LIZLLL
            goto L23
        L45:
            boolean r0 = LJI(r1)
            if (r0 == 0) goto L19
        L4b:
            boolean r0 = X.C0FKT.LIZ(r1)
            if (r0 == 0) goto L9b
            if (r10 != 0) goto L9d
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.y
            boolean r0 = r0.LJI
            if (r0 == 0) goto L97
            X.0FKR r0 = r8.LIZIZ
            X.0FLl r0 = r0.LIZ
            boolean r0 = r0.LIZIZ(r1)
            if (r0 == 0) goto L97
            r8.LJIIJ(r1, r4, r5)
        L66:
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.y
            boolean r0 = r0.LIZLLL
        L6a:
            if (r0 == 0) goto L7b
            X.0FKR r7 = r8.LIZIZ
            X.0FLl r0 = r7.LIZ
            boolean r0 = r0.LIZIZ(r1)
            if (r10 == 0) goto L87
            if (r0 == 0) goto L7b
        L78:
            r8.LJIIJ(r1, r10, r5)
        L7b:
            if (r10 == 0) goto L92
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.y
            boolean r0 = r0.LJI
        L81:
            if (r0 != 0) goto L19
            r8.LJ(r1, r10)
            goto L19
        L87:
            if (r0 != 0) goto L78
            X.0FLl r0 = r7.LIZIZ
            boolean r0 = r0.LIZIZ(r1)
            if (r0 == 0) goto L92
            goto L78
        L92:
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.y
            boolean r0 = r0.LIZLLL
            goto L81
        L97:
            r8.LIZLLL(r1, r4)
            goto L66
        L9b:
            if (r10 == 0) goto L66
        L9d:
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.y
            boolean r0 = r0.LJI
            goto L6a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0FK4.LJ(androidx.compose.ui.node.LayoutNode, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIIIZZ(LayoutNode layoutNode, long j) {
        if (layoutNode.E) {
            return;
        }
        if (!Intrinsics.areEqual(layoutNode, this.LIZ)) {
            if (this.LIZ.LJJIJIL()) {
                if (this.LIZ.LJJIJL()) {
                    if (!this.LIZJ) {
                        int i = 0;
                        Object[] objArr = 0;
                        if (this.LJII != null) {
                            this.LIZJ = true;
                            try {
                                C0FKR c0fkr = this.LIZIZ;
                                c0fkr.LIZ.LJ(layoutNode);
                                c0fkr.LIZIZ.LJ(layoutNode);
                                boolean zLIZIZ = LIZIZ(layoutNode, new C0F43(j));
                                LIZJ(layoutNode, new C0F43(j));
                                if ((zLIZIZ || layoutNode.y.LJII) && Intrinsics.areEqual(layoutNode.LJJIJLIJ(), Boolean.TRUE)) {
                                    layoutNode.LJJIL();
                                }
                                if (layoutNode.y.LJ && layoutNode.LJJIJL()) {
                                    layoutNode.LJJJJI();
                                    this.LIZLLL.LIZ.LIZIZ(layoutNode);
                                    layoutNode.D = true;
                                }
                            } finally {
                                this.LIZJ = false;
                            }
                        }
                        C392820FLp<InterfaceC392460FKf> c392820FLp = this.LJ;
                        int i2 = c392820FLp.c;
                        if (i2 > 0) {
                            InterfaceC392460FKf[] interfaceC392460FKfArr = c392820FLp.a;
                            do {
                                interfaceC392460FKfArr[i].LIZIZ();
                                i++;
                            } while (i < i2);
                        }
                        this.LJ.LJFF();
                        return;
                    }
                    "performMeasureAndLayout called during measure layout".toString();
                    throw new IllegalArgumentException("performMeasureAndLayout called during measure layout");
                }
                "performMeasureAndLayout called with unplaced root".toString();
                throw new IllegalArgumentException("performMeasureAndLayout called with unplaced root");
            }
            "performMeasureAndLayout called with unattached root".toString();
            throw new IllegalArgumentException("performMeasureAndLayout called with unattached root");
        }
        "measureAndLayout called on root".toString();
        throw new IllegalArgumentException("measureAndLayout called on root");
    }

    public final boolean LJIILJJIL(LayoutNode layoutNode, boolean z) {
        LayoutNode layoutNodeLJJI;
        LayoutNode layoutNodeLJJI2;
        if (layoutNode.c != null) {
            int i = C0FKG.LIZ[layoutNode.y.LIZJ.ordinal()];
            if (i != 1) {
                if (i != 2 && i != 3 && i != 4) {
                    if (i == 5) {
                        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.y;
                        if (layoutNodeLayoutDelegate.LJI && !z) {
                            return false;
                        }
                        layoutNodeLayoutDelegate.LJI = true;
                        layoutNodeLayoutDelegate.LIZLLL = true;
                        if (layoutNode.E) {
                            return false;
                        }
                        if ((!Intrinsics.areEqual(layoutNode.LJJIJLIJ(), Boolean.TRUE) && (!layoutNode.y.LJI || !LJI(layoutNode))) || ((layoutNodeLJJI = layoutNode.LJJI()) != null && layoutNodeLJJI.y.LJI)) {
                            if ((layoutNode.LJJIJL() || (layoutNode.y.LIZLLL && LJFF(layoutNode))) && ((layoutNodeLJJI2 = layoutNode.LJJI()) == null || !layoutNodeLJJI2.y.LIZLLL)) {
                                this.LIZIZ.LIZ(layoutNode, false);
                            }
                        } else {
                            this.LIZIZ.LIZ(layoutNode, true);
                        }
                        if (!this.LIZJ) {
                            return true;
                        }
                        return false;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                this.LJI.LIZIZ(new C0FKU(layoutNode, true, z));
                return false;
            }
            return false;
        }
        "Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope".toString();
        throw new IllegalStateException("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
    }

    public final boolean LJIIJ(LayoutNode layoutNode, boolean z, boolean z2) {
        C0F43 c0f43;
        boolean zLIZIZ;
        boolean zLIZJ;
        C0F45 placementScope;
        C392230FJi c392230FJi;
        LayoutNode layoutNodeLJJI;
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate;
        C0FHE c0fhe;
        int i = 0;
        if (layoutNode.E) {
            return false;
        }
        if (!layoutNode.LJJIJL()) {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.y;
            if (!layoutNodeLayoutDelegate.LJIILJJIL.r && ((!layoutNodeLayoutDelegate.LIZLLL || !LJFF(layoutNode)) && !Intrinsics.areEqual(layoutNode.LJJIJLIJ(), Boolean.TRUE) && (!layoutNode.y.LJI || !LJI(layoutNode)))) {
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = layoutNode.y;
                if (!layoutNodeLayoutDelegate2.LJIILJJIL.s.LJFF() && ((lookaheadPassDelegate = layoutNodeLayoutDelegate2.LJIILL) == null || (c0fhe = lookaheadPassDelegate.p) == null || !c0fhe.LJFF())) {
                    return false;
                }
            }
        }
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate3 = layoutNode.y;
        if (!layoutNodeLayoutDelegate3.LJI && !layoutNodeLayoutDelegate3.LIZLLL) {
            zLIZJ = false;
            zLIZIZ = false;
        } else {
            if (layoutNode == this.LIZ) {
                c0f43 = this.LJII;
                Intrinsics.checkNotNull(c0f43);
            } else {
                c0f43 = null;
            }
            if (layoutNode.y.LJI && z) {
                zLIZIZ = LIZIZ(layoutNode, c0f43);
            } else {
                zLIZIZ = false;
            }
            zLIZJ = LIZJ(layoutNode, c0f43);
        }
        if (z2) {
            if ((zLIZIZ || layoutNode.y.LJII) && Intrinsics.areEqual(layoutNode.LJJIJLIJ(), Boolean.TRUE) && z) {
                layoutNode.LJJIL();
            }
            if (layoutNode.y.LJ && (layoutNode == this.LIZ || ((layoutNodeLJJI = layoutNode.LJJI()) != null && layoutNodeLJJI.LJJIJL() && layoutNode.y.LJIILJJIL.r))) {
                if (layoutNode == this.LIZ) {
                    if (layoutNode.u == LayoutNode.UsageByParent.NotUsed) {
                        layoutNode.LJIILIIL();
                    }
                    LayoutNode layoutNodeLJJI2 = layoutNode.LJJI();
                    if (layoutNodeLJJI2 == null || (c392230FJi = layoutNodeLJJI2.x.LIZIZ) == null || (placementScope = c392230FJi.h) == null) {
                        placementScope = C0FBS.LIZ(layoutNode).getPlacementScope();
                    }
                    C0F45.LJI(placementScope, layoutNode.y.LJIILJJIL, 0, 0);
                } else {
                    layoutNode.LJJJJI();
                }
                this.LIZLLL.LIZ.LIZIZ(layoutNode);
                layoutNode.D = true;
            }
        }
        if (this.LJI.LJIIJ()) {
            C392820FLp<C0FKU> c392820FLp = this.LJI;
            int i2 = c392820FLp.c;
            if (i2 > 0) {
                C0FKU[] c0fkuArr = c392820FLp.a;
                do {
                    C0FKU c0fku = c0fkuArr[i];
                    if (c0fku.LIZ.LJJIJIL()) {
                        if (!c0fku.LIZIZ) {
                            LJIILLIIL(c0fku.LIZ, c0fku.LIZJ);
                        } else {
                            LJIILJJIL(c0fku.LIZ, c0fku.LIZJ);
                        }
                    }
                    i++;
                } while (i < i2);
            }
            this.LJI.LJFF();
        }
        return zLIZJ;
    }
}
