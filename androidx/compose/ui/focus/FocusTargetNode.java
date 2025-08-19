package androidx.compose.ui.focus;

import X.AbstractC372100Ebd;
import X.AbstractC389240F7v;
import X.C0FK2;
import X.C0FK7;
import X.C0FK8;
import X.C0FKB;
import X.C0FKC;
import X.C0FKH;
import X.C0FKL;
import X.C0FL8;
import X.C0FLH;
import X.C372060EbZ;
import X.C372070Eba;
import X.C390070FBa;
import X.C392550FKo;
import X.InterfaceC371500Eaf;
import X.InterfaceC372140Ebh;
import X.InterfaceC372170Ebk;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes54.dex */
public final class FocusTargetNode extends C0FK7 implements InterfaceC372170Ebk, C0FLH, InterfaceC372140Ebh {
    public boolean n;
    public boolean o;
    public FocusStateImpl p = FocusStateImpl.Inactive;

    @Override // X.InterfaceC372140Ebh
    public final /* synthetic */ Object LJLJJLL(C372070Eba c372070Eba) {
        return C390070FBa.LIZ(this, c372070Eba);
    }

    @Override // X.InterfaceC372140Ebh
    public final AbstractC372100Ebd LJIJJLI() {
        return C372060EbZ.LIZ;
    }

    public static final class FocusTargetElement extends AbstractC389240F7v<FocusTargetNode> {
        public static final FocusTargetElement LIZIZ = new FocusTargetElement();

        public final boolean equals(Object obj) {
            return obj == this;
        }

        public final int hashCode() {
            return 1739042953;
        }

        @Override // X.AbstractC389240F7v
        public final C0FK7 LJIILJJIL() {
            return new FocusTargetNode();
        }

        @Override // X.AbstractC389240F7v
        public final /* bridge */ /* synthetic */ void LJIJJLI(C0FK7 c0fk7) {
        }
    }

    @Override // X.C0FLH
    public final void LJLLI() {
        FocusStateImpl focusStateImplLLFFF = LLFFF();
        LLFII();
        if (focusStateImplLLFFF != LLFFF()) {
            C392550FKo.LIZIZ(this);
        }
    }

    public final FocusStateImpl LLFFF() {
        LayoutNode layoutNode;
        C0FK8 c0fk8;
        C0FKH focusOwner;
        C0FKB c0fkbYa;
        FocusStateImpl focusStateImpl;
        NodeCoordinator nodeCoordinator = this.a.h;
        if (nodeCoordinator == null || (layoutNode = nodeCoordinator.i) == null || (c0fk8 = layoutNode.i) == null || (focusOwner = c0fk8.getFocusOwner()) == null || (c0fkbYa = focusOwner.Ya()) == null || (focusStateImpl = (FocusStateImpl) ((LinkedHashMap) c0fkbYa.LIZ).get(this)) == null) {
            return this.p;
        }
        return focusStateImpl;
    }

    public final void LLFII() {
        InterfaceC371500Eaf interfaceC371500Eaf;
        int i = C0FL8.LIZ[LLFFF().ordinal()];
        if (i != 1 && i != 2) {
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C0FKC.LIZ(this, new ALambdaS533S0200000_8(objectRef, (Ref.ObjectRef<InterfaceC371500Eaf>) this, (FocusTargetNode) 7));
        T t2 = objectRef.element;
        if (t2 == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("focusProperties");
            interfaceC371500Eaf = null;
        } else {
            interfaceC371500Eaf = (InterfaceC371500Eaf) t2;
        }
        if (interfaceC371500Eaf.LIZ()) {
            return;
        }
        C0FK2.LJFF(this).getFocusOwner().LIZIZ(true);
    }

    @Override // X.C0FK7
    public final void LJZI() {
        int i = C0FL8.LIZ[LLFFF().ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i == 4) {
                    LLFZ();
                    return;
                }
                return;
            }
            LLFZ();
            C0FKB c0fkbLIZ = C0FKL.LIZ(this);
            try {
                if (c0fkbLIZ.LIZJ) {
                    c0fkbLIZ.LIZ();
                }
                c0fkbLIZ.LIZJ = true;
                LLI(FocusStateImpl.Inactive);
                return;
            } finally {
                c0fkbLIZ.LIZIZ();
            }
        }
        C0FK2.LJFF(this).getFocusOwner().LIZIZ(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x008b, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x002c A[EDGE_INSN: B:55:0x002c->B:15:0x002c BREAK  A[LOOP:0: B:5:0x0010->B:50:0x008b, LOOP_LABEL: LOOP:0: B:5:0x0010->B:50:0x008b], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [X.0FK7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.compose.ui.focus.FocusPropertiesImpl LLFF() {
        /*
            r11 = this;
            androidx.compose.ui.focus.FocusPropertiesImpl r8 = new androidx.compose.ui.focus.FocusPropertiesImpl
            r8.<init>()
            X.0FK7 r7 = r11.a
            boolean r0 = r7.f1548m
            if (r0 == 0) goto L8d
            androidx.compose.ui.node.LayoutNode r6 = X.C0FK2.LJ(r11)
            r9 = r7
        L10:
            if (r6 == 0) goto L2c
        L12:
            X.0FK5 r0 = r6.x
            X.0FK7 r0 = r0.LJ
            int r0 = r0.d
            r0 = r0 & 3072(0xc00, float:4.305E-42)
            r10 = 0
            if (r0 == 0) goto L7e
        L1d:
            if (r9 == 0) goto L7e
            int r1 = r9.c
            r0 = r1 & 3072(0xc00, float:4.305E-42)
            if (r0 == 0) goto L7b
            r5 = 1
            if (r9 == r7) goto L2d
            r0 = r1 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L2d
        L2c:
            return r8
        L2d:
            r0 = r1 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L7b
            r4 = r9
            r3 = r10
        L33:
            boolean r0 = r4 instanceof X.InterfaceC372900Ecv
            if (r0 == 0) goto L43
            X.0Ecv r4 = (X.InterfaceC372900Ecv) r4
            r4.LJLJJI(r8)
        L3c:
            X.0FK7 r4 = X.C0FK2.LIZJ(r3)
        L40:
            if (r4 == 0) goto L7b
            goto L33
        L43:
            int r0 = r4.c
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L3c
            boolean r0 = r4 instanceof X.C0FKA
            if (r0 == 0) goto L3c
            r0 = r4
            X.0FKA r0 = (X.C0FKA) r0
            X.0FK7 r2 = r0.o
            r1 = 0
        L53:
            if (r2 == 0) goto L78
            int r0 = r2.c
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L60
            int r1 = r1 + 1
            if (r1 != r5) goto L63
            r4 = r2
        L60:
            X.0FK7 r2 = r2.f
            goto L53
        L63:
            if (r3 != 0) goto L6e
            X.0FLp r3 = new X.0FLp
            r0 = 16
            X.0FK7[] r0 = new X.C0FK7[r0]
            r3.<init>(r0)
        L6e:
            if (r4 == 0) goto L74
            r3.LIZIZ(r4)
            r4 = r10
        L74:
            r3.LIZIZ(r2)
            goto L60
        L78:
            if (r1 != r5) goto L3c
            goto L40
        L7b:
            X.0FK7 r9 = r9.e
            goto L1d
        L7e:
            androidx.compose.ui.node.LayoutNode r6 = r6.LJJI()
            if (r6 == 0) goto L2c
            X.0FK5 r0 = r6.x
            if (r0 == 0) goto L8b
            X.0FJr r9 = r0.LIZLLL
            goto L12
        L8b:
            r9 = r10
            goto L10
        L8d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitAncestors called on an unattached node"
            r0.toString()
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusTargetNode.LLFF():androidx.compose.ui.focus.FocusPropertiesImpl");
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x00dd, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r4v10, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v3, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLFZ() {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusTargetNode.LLFZ():void");
    }

    public final void LLI(FocusStateImpl focusStateImpl) {
        Map<FocusTargetNode, FocusStateImpl> map = C0FKL.LIZ(this).LIZ;
        if (focusStateImpl != null) {
            map.put(this, focusStateImpl);
        } else {
            "requires a non-null focus state".toString();
            throw new IllegalStateException("requires a non-null focus state");
        }
    }
}
