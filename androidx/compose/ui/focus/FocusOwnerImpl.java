package androidx.compose.ui.focus;

import X.AbstractC389240F7v;
import X.C0FK7;
import X.C0FKB;
import X.C0FKH;
import X.C0FL5;
import X.C370530EXw;
import X.C392650FKy;
import X.C392660FKz;
import X.InterfaceC372900Ecv;
import X.InterfaceC392560FKp;
import androidx.collection.MutableLongSet;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes54.dex */
public final class FocusOwnerImpl implements C0FKH {
    public final FocusInvalidationManager LIZIZ;
    public LayoutDirection LJ;
    public MutableLongSet LJFF;
    public final FocusTargetNode LIZ = new FocusTargetNode();
    public final C0FKB LIZJ = new C0FKB();
    public final FocusOwnerImpl$modifier$1 LIZLLL = new AbstractC389240F7v<FocusTargetNode>() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$1
        public final boolean equals(Object obj) {
            return obj == this;
        }

        @Override // X.AbstractC389240F7v
        public final C0FK7 LJIILJJIL() {
            return this.LIZIZ.LIZ;
        }

        public final int hashCode() {
            return this.LIZIZ.LIZ.hashCode();
        }

        @Override // X.AbstractC389240F7v
        public final /* bridge */ /* synthetic */ void LJIJJLI(C0FK7 c0fk7) {
        }
    };

    @Override // X.C0FKH
    public final FocusOwnerImpl$modifier$1 Va() {
        return this.LIZLLL;
    }

    @Override // X.C0FKH
    public final C0FKB Ya() {
        return this.LIZJ;
    }

    @Override // X.C0FKH
    public final void Ta() {
        C392650FKy.LIZ(this.LIZ, true, true);
    }

    @Override // X.C0FKH
    public final C370530EXw Xa() {
        FocusTargetNode focusTargetNodeLIZ = C392660FKz.LIZ(this.LIZ);
        if (focusTargetNodeLIZ != null) {
            return C392660FKz.LIZIZ(focusTargetNodeLIZ);
        }
        return null;
    }

    @Override // X.C0FKH
    public final void bb() {
        if (this.LIZ.LLFFF() == FocusStateImpl.Inactive) {
            this.LIZ.LLI(FocusStateImpl.Active);
        }
    }

    @Override // X.C0FKH
    public final void LIZ(LayoutDirection layoutDirection) {
        this.LJ = layoutDirection;
    }

    @Override // X.InterfaceC371750Eb4
    public final void LIZIZ(boolean z) {
        Wa(z, true);
    }

    @Override // X.C0FKH
    public final void Za(FocusTargetNode focusTargetNode) {
        FocusInvalidationManager focusInvalidationManager = this.LIZIZ;
        focusInvalidationManager.LIZ(focusInvalidationManager.LIZIZ, focusTargetNode);
    }

    @Override // X.C0FKH
    public final void ab(InterfaceC372900Ecv interfaceC372900Ecv) {
        FocusInvalidationManager focusInvalidationManager = this.LIZIZ;
        focusInvalidationManager.LIZ(focusInvalidationManager.LIZLLL, interfaceC372900Ecv);
    }

    @Override // X.C0FKH
    public final void db(InterfaceC392560FKp interfaceC392560FKp) {
        FocusInvalidationManager focusInvalidationManager = this.LIZIZ;
        focusInvalidationManager.LIZ(focusInvalidationManager.LIZJ, interfaceC392560FKp);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.compose.ui.focus.FocusOwnerImpl$modifier$1] */
    public FocusOwnerImpl(Function1<? super Function0<Unit>, Unit> function1) {
        this.LIZIZ = new FocusInvalidationManager(function1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00b5, code lost:
    
        r10 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01ea A[EDGE_INSN: B:164:0x01ea->B:161:0x01ea BREAK  A[LOOP:0: B:7:0x001d->B:87:0x0105, LOOP_LABEL: LOOP:0: B:7:0x001d->B:87:0x0105], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:171:? A[LOOP:3: B:14:0x0031->B:171:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e8 A[PHI: r5
      0x00e8: PHI (r5v26 X.0FLp) = (r5v1 X.0FLp), (r5v1 X.0FLp), (r5v28 X.0FLp) binds: [B:61:0x00ba, B:63:0x00be, B:78:0x00ed] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00fd  */
    /* JADX WARN: Type inference failed for: r5v10, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v10, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r6v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v4, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r6v5, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r6v6, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r6v7, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // X.C0FKH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean Ua(android.view.KeyEvent r15) {
        /*
            Method dump skipped, instructions count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusOwnerImpl.Ua(android.view.KeyEvent):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00b9, code lost:
    
        r10 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01f4 A[EDGE_INSN: B:164:0x01f4->B:161:0x01f4 BREAK  A[LOOP:0: B:7:0x001b->B:87:0x010b, LOOP_LABEL: LOOP:0: B:7:0x001b->B:87:0x010b], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:171:? A[LOOP:3: B:14:0x0031->B:171:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ee A[PHI: r5
      0x00ee: PHI (r5v26 X.0FLp) = (r5v1 X.0FLp), (r5v1 X.0FLp), (r5v28 X.0FLp) binds: [B:61:0x00bf, B:63:0x00c3, B:78:0x00f3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0103  */
    /* JADX WARN: Type inference failed for: r5v10, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r7v10, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r7v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v4, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r7v5, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r7v6, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r7v7, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // X.C0FKH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean eb(X.C8222032z r14) {
        /*
            Method dump skipped, instructions count: 501
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusOwnerImpl.eb(X.032z):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01d5 A[EDGE_INSN: B:154:0x01d5->B:141:0x01d5 BREAK  A[LOOP:0: B:96:0x0140->B:137:0x01c6, LOOP_LABEL: LOOP:0: B:96:0x0140->B:137:0x01c6], EDGE_INSN: B:155:0x01d5->B:141:0x01d5 BREAK  A[LOOP:0: B:96:0x0140->B:137:0x01c6]] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01d5 A[EDGE_INSN: B:154:0x01d5->B:141:0x01d5 BREAK  A[LOOP:0: B:96:0x0140->B:137:0x01c6, LOOP_LABEL: LOOP:0: B:96:0x0140->B:137:0x01c6], SYNTHETIC] */
    @Override // X.InterfaceC371750Eb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ(int r19) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusOwnerImpl.LIZJ(int):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:90:0x010d, code lost:
    
        r10 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0142 A[PHI: r5
      0x0142: PHI (r5v27 X.0FLp) = (r5v26 X.0FLp), (r5v26 X.0FLp), (r5v29 X.0FLp) binds: [B:92:0x0113, B:94:0x0117, B:109:0x0147] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x023b A[EDGE_INSN: B:204:0x023b->B:190:0x023b BREAK  A[LOOP:1: B:36:0x006f->B:118:0x015f, LOOP_LABEL: LOOP:1: B:36:0x006f->B:118:0x015f], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:211:? A[LOOP:4: B:43:0x0085->B:211:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r7v1, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r7v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r7v3, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // X.C0FKH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean cb(android.view.KeyEvent r14) {
        /*
            Method dump skipped, instructions count: 604
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusOwnerImpl.cb(android.view.KeyEvent):boolean");
    }

    @Override // X.C0FKH
    public final void Wa(boolean z, boolean z2) {
        FocusStateImpl focusStateImpl;
        C0FKB c0fkb = this.LIZJ;
        try {
            if (c0fkb.LIZJ) {
                c0fkb.LIZ();
            }
            c0fkb.LIZJ = true;
            if (!z) {
                int i = C0FL5.LIZ[C392650FKy.LIZJ(this.LIZ, 8).ordinal()];
                if (i == 1 || i == 2 || i == 3) {
                    return;
                }
            }
            FocusStateImpl focusStateImplLLFFF = this.LIZ.LLFFF();
            if (C392650FKy.LIZ(this.LIZ, z, z2)) {
                FocusTargetNode focusTargetNode = this.LIZ;
                int i2 = C0FL5.LIZIZ[focusStateImplLLFFF.ordinal()];
                if (i2 != 1 && i2 != 2 && i2 != 3) {
                    if (i2 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    focusStateImpl = FocusStateImpl.Inactive;
                } else {
                    focusStateImpl = FocusStateImpl.Active;
                }
                focusTargetNode.LLI(focusStateImpl);
            }
        } finally {
            c0fkb.LIZIZ();
        }
    }
}
