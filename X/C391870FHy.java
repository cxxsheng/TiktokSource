package X;

import androidx.compose.ui.layout.IntermediateLayoutModifierNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.NodeMeasuringIntrinsics;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FHy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C391870FHy extends NodeCoordinator {
    public static final C0FJN K;
    public C0FI0 H;
    public C0F43 I;

    /* renamed from: J, reason: collision with root package name */
    public C0FHG f1545J;

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final C0FHG LJLJJL() {
        return this.f1545J;
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final C0FK7 LJLJLLL() {
        return this.H.getNode();
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final void LJLILLLLZI() {
        if (this.f1545J == null) {
            this.f1545J = new C391880FHz(this);
        }
    }

    static {
        C0FJN c0fjnLIZ = C0FEF.LIZ();
        c0fjnLIZ.LJII(C0FBA.LJFF);
        c0fjnLIZ.setStrokeWidth(1.0f);
        c0fjnLIZ.LIZIZ(1);
        K = c0fjnLIZ;
    }

    @Override // X.C0FH0
    public final int LJJJLL(C0EZT c0ezt) {
        C0FHG c0fhg = this.f1545J;
        if (c0fhg != null) {
            Integer num = (Integer) ((LinkedHashMap) c0fhg.n).get(c0ezt);
            if (num != null) {
                return num.intValue();
            }
            return Integer.MIN_VALUE;
        }
        return C0FH1.LIZ(this, c0ezt);
    }

    @Override // X.C0F4Z
    public final int LJ(int i) {
        final IntermediateLayoutModifierNode intermediateLayoutModifierNode;
        C0FI0 c0fi0 = this.H;
        if ((c0fi0 instanceof IntermediateLayoutModifierNode) && (intermediateLayoutModifierNode = (IntermediateLayoutModifierNode) c0fi0) != null) {
            NodeCoordinator nodeCoordinator = this.j;
            Intrinsics.checkNotNull(nodeCoordinator);
            return NodeMeasuringIntrinsics.LIZLLL(new InterfaceC391830FHu() { // from class: X.0FI4
                @Override // X.InterfaceC391830FHu
                public final InterfaceC387300F0j LIZ(C388130F3o c388130F3o, C391760FHn c391760FHn, long j) {
                    intermediateLayoutModifierNode.getClass();
                    intermediateLayoutModifierNode.getClass();
                    throw null;
                }
            }, this, nodeCoordinator, i);
        }
        NodeCoordinator nodeCoordinator2 = this.j;
        Intrinsics.checkNotNull(nodeCoordinator2);
        return c0fi0.LJLIIL(this, nodeCoordinator2, i);
    }

    @Override // X.C0F4Z
    public final int LJIIIIZZ(int i) {
        final IntermediateLayoutModifierNode intermediateLayoutModifierNode;
        C0FI0 c0fi0 = this.H;
        if ((c0fi0 instanceof IntermediateLayoutModifierNode) && (intermediateLayoutModifierNode = (IntermediateLayoutModifierNode) c0fi0) != null) {
            NodeCoordinator nodeCoordinator = this.j;
            Intrinsics.checkNotNull(nodeCoordinator);
            return NodeMeasuringIntrinsics.LIZ(new InterfaceC391830FHu() { // from class: X.0FI1
                @Override // X.InterfaceC391830FHu
                public final InterfaceC387300F0j LIZ(C388130F3o c388130F3o, C391760FHn c391760FHn, long j) {
                    intermediateLayoutModifierNode.getClass();
                    intermediateLayoutModifierNode.getClass();
                    throw null;
                }
            }, this, nodeCoordinator, i);
        }
        NodeCoordinator nodeCoordinator2 = this.j;
        Intrinsics.checkNotNull(nodeCoordinator2);
        return c0fi0.LJJJZ(this, nodeCoordinator2, i);
    }

    @Override // X.C0F4Z
    public final int LJIILJJIL(int i) {
        final IntermediateLayoutModifierNode intermediateLayoutModifierNode;
        C0FI0 c0fi0 = this.H;
        if ((c0fi0 instanceof IntermediateLayoutModifierNode) && (intermediateLayoutModifierNode = (IntermediateLayoutModifierNode) c0fi0) != null) {
            NodeCoordinator nodeCoordinator = this.j;
            Intrinsics.checkNotNull(nodeCoordinator);
            return NodeMeasuringIntrinsics.LIZJ(new InterfaceC391830FHu() { // from class: X.0FI3
                @Override // X.InterfaceC391830FHu
                public final InterfaceC387300F0j LIZ(C388130F3o c388130F3o, C391760FHn c391760FHn, long j) {
                    intermediateLayoutModifierNode.getClass();
                    intermediateLayoutModifierNode.getClass();
                    throw null;
                }
            }, this, nodeCoordinator, i);
        }
        NodeCoordinator nodeCoordinator2 = this.j;
        Intrinsics.checkNotNull(nodeCoordinator2);
        return c0fi0.LJLILLLLZI(this, nodeCoordinator2, i);
    }

    @Override // X.C0F4Z
    public final int LJIILL(int i) {
        final IntermediateLayoutModifierNode intermediateLayoutModifierNode;
        C0FI0 c0fi0 = this.H;
        if ((c0fi0 instanceof IntermediateLayoutModifierNode) && (intermediateLayoutModifierNode = (IntermediateLayoutModifierNode) c0fi0) != null) {
            NodeCoordinator nodeCoordinator = this.j;
            Intrinsics.checkNotNull(nodeCoordinator);
            return NodeMeasuringIntrinsics.LIZIZ(new InterfaceC391830FHu() { // from class: X.0FI2
                @Override // X.InterfaceC391830FHu
                public final InterfaceC387300F0j LIZ(C388130F3o c388130F3o, C391760FHn c391760FHn, long j) {
                    intermediateLayoutModifierNode.getClass();
                    intermediateLayoutModifierNode.getClass();
                    throw null;
                }
            }, this, nodeCoordinator, i);
        }
        NodeCoordinator nodeCoordinator2 = this.j;
        Intrinsics.checkNotNull(nodeCoordinator2);
        return c0fi0.LJJLJ(this, nodeCoordinator2, i);
    }

    @Override // X.C0F3U
    public final C0FCX LJJI(long j) {
        LJJJJZI(j);
        C0FI0 c0fi0 = this.H;
        if (!(c0fi0 instanceof IntermediateLayoutModifierNode)) {
            NodeCoordinator nodeCoordinator = this.j;
            Intrinsics.checkNotNull(nodeCoordinator);
            LLFII(c0fi0.LJ(this, nodeCoordinator, j));
            LL();
            return this;
        }
        Intrinsics.checkNotNull(this.j);
        C0FHG c0fhg = this.f1545J;
        Intrinsics.checkNotNull(c0fhg);
        InterfaceC387300F0j interfaceC387300F0jLJJLIIIIJ = c0fhg.LJJLIIIIJ();
        C386400Eyh.LIZ(interfaceC387300F0jLJJLIIIIJ.getWidth(), interfaceC387300F0jLJJLIIIIJ.getHeight());
        Intrinsics.checkNotNull(this.I);
        c0fi0.getClass();
        throw null;
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final void LLF(InterfaceC372460EcD interfaceC372460EcD) {
        NodeCoordinator nodeCoordinator = this.j;
        Intrinsics.checkNotNull(nodeCoordinator);
        nodeCoordinator.LJLIIL(interfaceC372460EcD);
        if (C0FBS.LIZ(this.i).getShowLayoutBounds()) {
            C0FJN c0fjn = K;
            long j = this.c;
            interfaceC372460EcD.LJIILL(new C370530EXw(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, C0F47.LIZIZ(j) - 0.5f), c0fjn);
        }
    }

    public C391870FHy(LayoutNode layoutNode, C0FI0 c0fi0) {
        C391880FHz c391880FHz;
        super(layoutNode);
        this.H = c0fi0;
        if (layoutNode.c != null) {
            c391880FHz = new C391880FHz(this);
        } else {
            c391880FHz = null;
        }
        this.f1545J = c391880FHz;
    }

    @Override // androidx.compose.ui.node.NodeCoordinator, X.C0FCX
    public final void LJJJJLL(long j, float f, Function1<? super InterfaceC389360F8h, Unit> function1) {
        LLFF(j, f, function1);
        if (this.f) {
            return;
        }
        LLD();
        LJJLIIIIJ().LJFF();
    }
}
