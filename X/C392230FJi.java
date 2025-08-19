package X;

import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.node.NodeCoordinator;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0FJi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C392230FJi extends NodeCoordinator {

    /* renamed from: J, reason: collision with root package name */
    public static final C0FJN f1546J;
    public final C392320FJr H;
    public C0FHG I;

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final C0FHG LJLJJL() {
        return this.I;
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final C0FK7 LJLJLLL() {
        return this.H;
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final void LJLILLLLZI() {
        if (this.I == null) {
            this.I = new C392240FJj(this);
        }
    }

    static {
        C0FJN c0fjnLIZ = C0FEF.LIZ();
        c0fjnLIZ.LJII(C0FBA.LJ);
        c0fjnLIZ.setStrokeWidth(1.0f);
        c0fjnLIZ.LIZIZ(1);
        f1546J = c0fjnLIZ;
    }

    public C392230FJi(LayoutNode layoutNode) {
        C392240FJj c392240FJj;
        super(layoutNode);
        C392320FJr c392320FJr = new C392320FJr();
        this.H = c392320FJr;
        c392320FJr.h = this;
        if (layoutNode.c != null) {
            c392240FJj = new C392240FJj(this);
        } else {
            c392240FJj = null;
        }
        this.I = c392240FJj;
    }

    @Override // X.C0F4Z
    public final int LJ(int i) {
        C392250FJk c392250FJk = this.i.p;
        C0FH2 c0fh2LIZ = c392250FJk.LIZ();
        LayoutNode layoutNode = c392250FJk.LIZ;
        return c0fh2LIZ.LIZJ(layoutNode.x.LIZJ, layoutNode.LJIJ(), i);
    }

    @Override // X.C0F4Z
    public final int LJIIIIZZ(int i) {
        C392250FJk c392250FJk = this.i.p;
        C0FH2 c0fh2LIZ = c392250FJk.LIZ();
        LayoutNode layoutNode = c392250FJk.LIZ;
        return c0fh2LIZ.LIZ(layoutNode.x.LIZJ, layoutNode.LJIJ(), i);
    }

    @Override // X.C0F4Z
    public final int LJIILJJIL(int i) {
        C392250FJk c392250FJk = this.i.p;
        C0FH2 c0fh2LIZ = c392250FJk.LIZ();
        LayoutNode layoutNode = c392250FJk.LIZ;
        return c0fh2LIZ.LIZLLL(layoutNode.x.LIZJ, layoutNode.LJIJ(), i);
    }

    @Override // X.C0F4Z
    public final int LJIILL(int i) {
        C392250FJk c392250FJk = this.i.p;
        C0FH2 c0fh2LIZ = c392250FJk.LIZ();
        LayoutNode layoutNode = c392250FJk.LIZ;
        return c0fh2LIZ.LIZIZ(layoutNode.x.LIZJ, layoutNode.LJIJ(), i);
    }

    @Override // X.C0F3U
    public final C0FCX LJJI(long j) {
        LJJJJZI(j);
        C392820FLp<LayoutNode> c392820FLpLJJIII = this.i.LJJIII();
        int i = c392820FLpLJJIII.c;
        if (i > 0) {
            LayoutNode[] layoutNodeArr = c392820FLpLJJIII.a;
            int i2 = 0;
            do {
                layoutNodeArr[i2].y.LJIILJJIL.k = LayoutNode.UsageByParent.NotUsed;
                i2++;
            } while (i2 < i);
        }
        LayoutNode layoutNode = this.i;
        LLFII(layoutNode.o.LJ(this, layoutNode.LJIJ(), j));
        LL();
        return this;
    }

    @Override // X.C0FH0
    public final int LJJJLL(C0EZT c0ezt) {
        C0FHG c0fhg = this.I;
        if (c0fhg != null) {
            return c0fhg.LJJJLL(c0ezt);
        }
        LayoutNodeLayoutDelegate.MeasurePassDelegate measurePassDelegate = this.i.y.LJIILJJIL;
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
        if (layoutNodeLayoutDelegate.LIZJ == LayoutNode.LayoutState.Measuring) {
            C0FHF c0fhf = measurePassDelegate.s;
            c0fhf.LJFF = true;
            if (c0fhf.LIZIZ) {
                layoutNodeLayoutDelegate.LJ = true;
                layoutNodeLayoutDelegate.LJFF = true;
            }
        } else {
            measurePassDelegate.s.LJI = true;
        }
        measurePassDelegate.LJJJJI().g = true;
        measurePassDelegate.LJIJJ();
        measurePassDelegate.LJJJJI().g = false;
        Integer num = (Integer) ((HashMap) measurePassDelegate.s.LJIIIIZZ).get(c0ezt);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final void LLF(InterfaceC372460EcD interfaceC372460EcD) {
        C0FK8 c0fk8LIZ = C0FBS.LIZ(this.i);
        C392820FLp<LayoutNode> c392820FLpLJJII = this.i.LJJII();
        int i = c392820FLpLJJII.c;
        if (i > 0) {
            LayoutNode[] layoutNodeArr = c392820FLpLJJII.a;
            int i2 = 0;
            do {
                LayoutNode layoutNode = layoutNodeArr[i2];
                if (layoutNode.LJJIJL()) {
                    layoutNode.LJIILLIIL(interfaceC372460EcD);
                }
                i2++;
            } while (i2 < i);
        }
        if (c0fk8LIZ.getShowLayoutBounds()) {
            C0FJN c0fjn = f1546J;
            long j = this.c;
            interfaceC372460EcD.LJIILL(new C370530EXw(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, C0F47.LIZIZ(j) - 0.5f), c0fjn);
        }
    }

    @Override // androidx.compose.ui.node.NodeCoordinator, X.C0FCX
    public final void LJJJJLL(long j, float f, Function1<? super InterfaceC389360F8h, Unit> function1) {
        LLFF(j, f, function1);
        if (this.f) {
            return;
        }
        LLD();
        this.i.y.LJIILJJIL.LJJLIIIJL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a3  */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [X.0FK7] */
    @Override // androidx.compose.ui.node.NodeCoordinator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLZ(X.InterfaceC392260FJl r23, long r24, X.C392280FJn r26, boolean r27, boolean r28) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C392230FJi.LJLZ(X.0FJl, long, X.0FJn, boolean, boolean):void");
    }
}
