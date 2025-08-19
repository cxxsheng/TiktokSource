package androidx.compose.ui.node;

import X.AbstractC389240F7v;
import X.C0F3U;
import X.C0F43;
import X.C0F7S;
import X.C0F7T;
import X.C0FBS;
import X.C0FH2;
import X.C0FHE;
import X.C0FHF;
import X.C0FK2;
import X.C0FK3;
import X.C0FK5;
import X.C0FK7;
import X.C0FK8;
import X.C0FKA;
import X.C0FKD;
import X.C0FKE;
import X.C0FKI;
import X.C0FKO;
import X.C0FKQ;
import X.C0FKW;
import X.C0FKZ;
import X.C0FLM;
import X.C0FLO;
import X.C386940EzZ;
import X.C388890F6m;
import X.C391500FGn;
import X.C392230FJi;
import X.C392250FJk;
import X.C392280FJn;
import X.C392420FKb;
import X.C392820FLp;
import X.InterfaceC2386321IMx;
import X.InterfaceC371120Ea3;
import X.InterfaceC371430EaY;
import X.InterfaceC372170Ebk;
import X.InterfaceC372460EcD;
import X.InterfaceC373440Edn;
import X.InterfaceC385850Exo;
import X.InterfaceC387150Ezu;
import X.InterfaceC387190Ezy;
import X.InterfaceC392340FJt;
import X.InterfaceC392390FJy;
import X.InterfaceC392460FKf;
import X.InterfaceC392770FLk;
import Y.AComparatorS62S0000000_8;
import androidx.compose.ui.CombinedModifier;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.LayoutDirection;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes54.dex */
public final class LayoutNode implements InterfaceC2386321IMx, InterfaceC385850Exo, InterfaceC392770FLk, ComposeUiNode, InterfaceC392460FKf {
    public static final C0F7T F = new C0F7S() { // from class: X.0F7T
        @Override // X.C0FH2
        public final InterfaceC387300F0j LJ(InterfaceC387420F0v interfaceC387420F0v, List list, long j) {
            "Undefined measure and it is required".toString();
            throw new IllegalStateException("Undefined measure and it is required");
        }
    };
    public static final Function0<LayoutNode> G = AFLambdaS304S0000000_8.get$arr$(27);
    public static final C386940EzZ H = new InterfaceC371430EaY() { // from class: X.0EzZ
        @Override // X.InterfaceC371430EaY
        public final long LIZ() {
            return 300L;
        }

        @Override // X.InterfaceC371430EaY
        public final long LIZIZ() {
            return 400L;
        }

        @Override // X.InterfaceC371430EaY
        public final float LIZJ() {
            return 16.0f;
        }

        @Override // X.InterfaceC371430EaY
        public final /* synthetic */ float LJ() {
            return Float.MAX_VALUE;
        }

        @Override // X.InterfaceC371430EaY
        public final long LIZLLL() {
            int i = C386930EzY.LIZJ;
            return C386930EzY.LIZ;
        }
    };
    public static final AComparatorS62S0000000_8 I = new AComparatorS62S0000000_8(1);
    public NodeCoordinator A;
    public boolean B;
    public InterfaceC387190Ezy C;
    public boolean D;
    public boolean E;
    public final boolean a;
    public int b;
    public LayoutNode c;
    public int d;
    public final C0FKQ<LayoutNode> e;
    public C392820FLp<LayoutNode> f;
    public boolean g;
    public LayoutNode h;
    public C0FK8 i;
    public int j;
    public boolean k;
    public C0FLM l;

    /* renamed from: m, reason: collision with root package name */
    public final C392820FLp<LayoutNode> f5070m;
    public boolean n;
    public C0FH2 o;
    public final C392250FJk p;
    public InterfaceC371120Ea3 q;
    public LayoutDirection r;
    public InterfaceC371430EaY s;

    /* renamed from: t, reason: collision with root package name */
    public C0FKW f5071t;
    public UsageByParent u;
    public UsageByParent v;
    public boolean w;
    public final C0FK5 x;
    public final LayoutNodeLayoutDelegate y;
    public C391500FGn z;

    public enum LayoutState {
        Measuring,
        LookaheadMeasuring,
        LayingOut,
        LookaheadLayingOut,
        Idle
    }

    public enum UsageByParent {
        InMeasureBlock,
        InLayoutBlock,
        NotUsed
    }

    public LayoutNode() {
        this(false, 3, 0);
    }

    @Override // androidx.compose.ui.node.ComposeUiNode
    public final void LJIIIIZZ() {
    }

    @Override // X.InterfaceC392770FLk
    public final boolean LJJ() {
        return LJJIJIL();
    }

    public final int LJJIFFI() {
        return this.y.LJIILJJIL.h;
    }

    public final boolean LJJIJIL() {
        if (this.i != null) {
            return true;
        }
        return false;
    }

    public final boolean LJJIJL() {
        return this.y.LJIILJJIL.q;
    }

    public final List<C0F3U> LJIJ() {
        return this.y.LJIILJJIL.LJJJLL();
    }

    public final List<LayoutNode> LJIJI() {
        return LJJIII().LJ();
    }

    public final List<LayoutNode> LJIJJLI() {
        return this.e.LIZ.LJ();
    }

    public final UsageByParent LJIL() {
        UsageByParent usageByParent;
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = this.y.LJIILL;
        if (lookaheadPassDelegate == null || (usageByParent = lookaheadPassDelegate.i) == null) {
            return UsageByParent.NotUsed;
        }
        return usageByParent;
    }

    public final LayoutNode LJJI() {
        LayoutNode layoutNode = this.h;
        while (layoutNode != null && layoutNode.a) {
            layoutNode = layoutNode.h;
        }
        return layoutNode;
    }

    public final void LJJIJ() {
        if (this.c != null) {
            LJJJJJ(this, false, 3);
        } else {
            LJJJJL(this, false, 3);
        }
    }

    public final void LJJIJIIJI() {
        this.l = null;
        C0FBS.LIZ(this).LJIILJJIL();
    }

    public final Boolean LJJIJLIJ() {
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = this.y.LJIILL;
        if (lookaheadPassDelegate != null) {
            return Boolean.valueOf(lookaheadPassDelegate.o);
        }
        return null;
    }

    @Override // X.InterfaceC2386321IMx
    public final void LJIIIZ() {
        C391500FGn c391500FGn = this.z;
        if (c391500FGn != null) {
            c391500FGn.LIZJ(true);
        }
        this.E = true;
        LJJJJLL();
        if (LJJIJIL()) {
            LJJIJIIJI();
        }
    }

    public final C392820FLp<LayoutNode> LJJIII() {
        LJJJLIIL();
        if (this.d == 0) {
            return this.e.LIZ;
        }
        C392820FLp<LayoutNode> c392820FLp = this.f;
        Intrinsics.checkNotNull(c392820FLp);
        return c392820FLp;
    }

    public final void LJJIJIIJIL() {
        LayoutNode layoutNode;
        if (this.d > 0) {
            this.g = true;
        }
        if (this.a && (layoutNode = this.h) != null) {
            layoutNode.LJJIJIIJIL();
        }
    }

    public final void LJJJI() {
        if (this.a) {
            LayoutNode layoutNodeLJJI = LJJI();
            if (layoutNodeLJJI != null) {
                layoutNodeLJJI.LJJJI();
                return;
            }
            return;
        }
        this.n = true;
    }

    public final void LJJJJZ() {
        C392820FLp<LayoutNode> c392820FLpLJJIII = LJJIII();
        int i = c392820FLpLJJIII.c;
        if (i > 0) {
            LayoutNode[] layoutNodeArr = c392820FLpLJJIII.a;
            int i2 = 0;
            do {
                LayoutNode layoutNode = layoutNodeArr[i2];
                UsageByParent usageByParent = layoutNode.v;
                layoutNode.u = usageByParent;
                if (usageByParent != UsageByParent.NotUsed) {
                    layoutNode.LJJJJZ();
                }
                i2++;
            } while (i2 < i);
        }
    }

    @Override // X.InterfaceC385850Exo
    public final void LJFF() {
        if (this.c != null) {
            LJJJJJ(this, false, 1);
        } else {
            LJJJJL(this, false, 1);
        }
        LayoutNodeLayoutDelegate.MeasurePassDelegate measurePassDelegate = this.y.LJIILJJIL;
        if (measurePassDelegate.i) {
            C0F43 c0f43 = new C0F43(measurePassDelegate.d);
            C0FK8 c0fk8 = this.i;
            if (c0fk8 != null) {
                c0fk8.LIZ(this, c0f43.LIZ);
                return;
            }
            return;
        }
        C0FK8 c0fk82 = this.i;
        if (c0fk82 == null) {
            return;
        }
        c0fk82.LIZIZ(true);
    }

    public final void LJIIL() {
        this.v = this.u;
        this.u = UsageByParent.NotUsed;
        C392820FLp<LayoutNode> c392820FLpLJJIII = LJJIII();
        int i = c392820FLpLJJIII.c;
        if (i > 0) {
            LayoutNode[] layoutNodeArr = c392820FLpLJJIII.a;
            int i2 = 0;
            do {
                LayoutNode layoutNode = layoutNodeArr[i2];
                if (layoutNode.u != UsageByParent.NotUsed) {
                    layoutNode.LJIIL();
                }
                i2++;
            } while (i2 < i);
        }
    }

    public final void LJIILIIL() {
        this.v = this.u;
        this.u = UsageByParent.NotUsed;
        C392820FLp<LayoutNode> c392820FLpLJJIII = LJJIII();
        int i = c392820FLpLJJIII.c;
        if (i > 0) {
            LayoutNode[] layoutNodeArr = c392820FLpLJJIII.a;
            int i2 = 0;
            do {
                LayoutNode layoutNode = layoutNodeArr[i2];
                if (layoutNode.u == UsageByParent.InLayoutBlock) {
                    layoutNode.LJIILIIL();
                }
                i2++;
            } while (i2 < i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, X.0FLM] */
    public final C0FLM LJIJJ() {
        if (this.x.LIZJ(8) && this.l == null) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new C0FLM();
            OwnerSnapshotObserver snapshotObserver = C0FBS.LIZ(this).getSnapshotObserver();
            snapshotObserver.LIZIZ(this, snapshotObserver.LIZLLL, new ALambdaS533S0200000_8(this, (LayoutNode) objectRef, (Ref.ObjectRef<C0FLM>) 9));
            T t2 = objectRef.element;
            this.l = (C0FLM) t2;
            return (C0FLM) t2;
        }
        return this.l;
    }

    public final C392820FLp<LayoutNode> LJJII() {
        if (this.n) {
            this.f5070m.LJFF();
            C392820FLp<LayoutNode> c392820FLp = this.f5070m;
            c392820FLp.LIZJ(c392820FLp.c, LJJIII());
            C392820FLp<LayoutNode> c392820FLp2 = this.f5070m;
            ArraysKt___ArraysJvmKt.sortWith(c392820FLp2.a, I, 0, c392820FLp2.c);
            this.n = false;
        }
        return this.f5070m;
    }

    public final void LJJIIZI() {
        C0FK5 c0fk5 = this.x;
        C392230FJi c392230FJi = c0fk5.LIZIZ;
        for (NodeCoordinator nodeCoordinator = c0fk5.LIZJ; nodeCoordinator != c392230FJi; nodeCoordinator = nodeCoordinator.j) {
            Intrinsics.checkNotNull(nodeCoordinator, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            InterfaceC392340FJt interfaceC392340FJt = nodeCoordinator.A;
            if (interfaceC392340FJt != null) {
                interfaceC392340FJt.invalidate();
            }
        }
        InterfaceC392340FJt interfaceC392340FJt2 = this.x.LIZIZ.A;
        if (interfaceC392340FJt2 != null) {
            interfaceC392340FJt2.invalidate();
        }
    }

    public final void LJJJIL() {
        for (int i = this.e.LIZ.c - 1; -1 < i; i--) {
            LJJJ(this.e.LIZ.a[i]);
        }
        C0FKQ<LayoutNode> c0fkq = this.e;
        c0fkq.LIZ.LJFF();
        c0fkq.LIZIZ.invoke();
    }

    @Override // X.InterfaceC2386321IMx
    public final void onRelease() {
        C391500FGn c391500FGn = this.z;
        if (c391500FGn != null) {
            c391500FGn.onRelease();
        }
        C0FK5 c0fk5 = this.x;
        NodeCoordinator nodeCoordinator = c0fk5.LIZIZ.j;
        for (NodeCoordinator nodeCoordinator2 = c0fk5.LIZJ; !Intrinsics.areEqual(nodeCoordinator2, nodeCoordinator) && nodeCoordinator2 != null; nodeCoordinator2 = nodeCoordinator2.j) {
            nodeCoordinator2.l = true;
            nodeCoordinator2.y.invoke();
            if (nodeCoordinator2.A != null) {
                nodeCoordinator2.LLIFFJFJJ(null, false);
            }
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C0FLO.LIZ(this));
        sb.append(" children: ");
        sb.append(LJIJI().size());
        sb.append(" measurePolicy: ");
        sb.append(this.o);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [X.0FK7] */
    @Override // X.InterfaceC392460FKf
    public final void LIZIZ() {
        C0FK7 c0fk7;
        C392230FJi c392230FJi = this.x.LIZIZ;
        boolean zLJII = C0FK3.LJII(128);
        if (zLJII) {
            c0fk7 = c392230FJi.H;
        } else {
            c0fk7 = c392230FJi.H.e;
            if (c0fk7 == null) {
                return;
            }
        }
        for (C0FK7 c0fk7LJLLJ = c392230FJi.LJLLJ(zLJII); c0fk7LJLLJ != null && (c0fk7LJLLJ.d & 128) != 0; c0fk7LJLLJ = c0fk7LJLLJ.f) {
            if ((c0fk7LJLLJ.c & 128) != 0) {
                C0FKA c0fkaLIZJ = c0fk7LJLLJ;
                ?? c392820FLp = 0;
                do {
                    if (c0fkaLIZJ instanceof InterfaceC392390FJy) {
                        ((InterfaceC392390FJy) c0fkaLIZJ).LJJJLL(this.x.LIZIZ);
                    } else if ((c0fkaLIZJ.c & 128) != 0 && (c0fkaLIZJ instanceof C0FKA)) {
                        C0FK7 c0fk72 = c0fkaLIZJ.o;
                        int i = 0;
                        c392820FLp = c392820FLp;
                        c0fkaLIZJ = c0fkaLIZJ;
                        while (c0fk72 != null) {
                            if ((c0fk72.c & 128) != 0) {
                                i++;
                                c392820FLp = c392820FLp;
                                if (i == 1) {
                                    c0fkaLIZJ = c0fk72;
                                } else {
                                    if (c392820FLp == 0) {
                                        c392820FLp = new C392820FLp(new C0FK7[16]);
                                    }
                                    if (c0fkaLIZJ != 0) {
                                        c392820FLp.LIZIZ(c0fkaLIZJ);
                                        c0fkaLIZJ = 0;
                                    }
                                    c392820FLp.LIZIZ(c0fk72);
                                }
                            }
                            c0fk72 = c0fk72.f;
                            c392820FLp = c392820FLp;
                            c0fkaLIZJ = c0fkaLIZJ;
                        }
                        if (i == 1) {
                        }
                    }
                    c0fkaLIZJ = C0FK2.LIZJ(c392820FLp);
                } while (c0fkaLIZJ != 0);
            }
            if (c0fk7LJLLJ == c0fk7) {
                return;
            }
        }
    }

    @Override // X.InterfaceC2386321IMx
    public final void LJ() {
        if (LJJIJIL()) {
            C391500FGn c391500FGn = this.z;
            if (c391500FGn != null) {
                c391500FGn.LIZJ(false);
            }
            if (this.E) {
                this.E = false;
                LJJIJIIJI();
            } else {
                LJJJJLL();
            }
            this.b = C388890F6m.LIZ.addAndGet(1);
            for (C0FK7 c0fk7 = this.x.LJ; c0fk7 != null; c0fk7 = c0fk7.f) {
                c0fk7.LJLLLL();
            }
            this.x.LJ();
            LJJJJLI(this);
            return;
        }
        "onReuse is only expected on attached node".toString();
        throw new IllegalArgumentException("onReuse is only expected on attached node");
    }

    public final List<C0F3U> LJIIZILJ() {
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = this.y.LJIILL;
        Intrinsics.checkNotNull(lookaheadPassDelegate);
        LayoutNodeLayoutDelegate.this.LIZ.LJIJI();
        if (!lookaheadPassDelegate.r) {
            return lookaheadPassDelegate.q.LJ();
        }
        LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.LIZ;
        C392820FLp<LayoutNodeLayoutDelegate.LookaheadPassDelegate> c392820FLp = lookaheadPassDelegate.q;
        C392820FLp<LayoutNode> c392820FLpLJJIII = layoutNode.LJJIII();
        int i = c392820FLpLJJIII.c;
        if (i > 0) {
            LayoutNode[] layoutNodeArr = c392820FLpLJJIII.a;
            int i2 = 0;
            do {
                LayoutNode layoutNode2 = layoutNodeArr[i2];
                if (c392820FLp.c <= i2) {
                    LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate2 = layoutNode2.y.LJIILL;
                    Intrinsics.checkNotNull(lookaheadPassDelegate2);
                    c392820FLp.LIZIZ(lookaheadPassDelegate2);
                } else {
                    LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate3 = layoutNode2.y.LJIILL;
                    Intrinsics.checkNotNull(lookaheadPassDelegate3);
                    c392820FLp.LJIILJJIL(i2, lookaheadPassDelegate3);
                }
                i2++;
            } while (i2 < i);
        }
        c392820FLp.LJIILIIL(layoutNode.LJIJI().size(), c392820FLp.c);
        lookaheadPassDelegate.r = false;
        return lookaheadPassDelegate.q.LJ();
    }

    public final void LJJIIZ() {
        if (this.B) {
            C0FK5 c0fk5 = this.x;
            NodeCoordinator nodeCoordinator = c0fk5.LIZIZ;
            NodeCoordinator nodeCoordinator2 = c0fk5.LIZJ.k;
            this.A = null;
            while (true) {
                if (Intrinsics.areEqual(nodeCoordinator, nodeCoordinator2)) {
                    break;
                }
                if (nodeCoordinator != null) {
                    if (nodeCoordinator.A != null) {
                        this.A = nodeCoordinator;
                        break;
                    } else if (nodeCoordinator != null) {
                        nodeCoordinator = nodeCoordinator.k;
                    }
                }
                nodeCoordinator = null;
            }
        }
        NodeCoordinator nodeCoordinator3 = this.A;
        if (nodeCoordinator3 != null) {
            if (nodeCoordinator3.A != null) {
                nodeCoordinator3.LJZ();
                return;
            } else {
                "layer was not set".toString();
                throw new IllegalStateException("layer was not set");
            }
        }
        LayoutNode layoutNodeLJJI = LJJI();
        if (layoutNodeLJJI == null) {
            return;
        }
        layoutNodeLJJI.LJJIIZ();
    }

    public final void LJJIL() {
        LayoutNode layoutNodeLJJI;
        if (this.u == UsageByParent.NotUsed) {
            LJIILIIL();
        }
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = this.y.LJIILL;
        Intrinsics.checkNotNull(lookaheadPassDelegate);
        lookaheadPassDelegate.getClass();
        try {
            lookaheadPassDelegate.f = true;
            if (lookaheadPassDelegate.j) {
                lookaheadPassDelegate.v = false;
                boolean z = lookaheadPassDelegate.o;
                lookaheadPassDelegate.LJJJJLL(lookaheadPassDelegate.f5072m, 0.0f, null);
                if (z && !lookaheadPassDelegate.v && (layoutNodeLJJI = LayoutNodeLayoutDelegate.this.LIZ.LJJI()) != null) {
                    layoutNodeLJJI.LJJJJIZL(false);
                }
                return;
            }
            "replace() called on item that was not placed".toString();
            throw new IllegalStateException("replace() called on item that was not placed");
        } finally {
            lookaheadPassDelegate.f = false;
        }
    }

    public final void LJJJJI() {
        LayoutNode layoutNodeLJJI;
        if (this.u == UsageByParent.NotUsed) {
            LJIILIIL();
        }
        LayoutNodeLayoutDelegate.MeasurePassDelegate measurePassDelegate = this.y.LJIILJJIL;
        measurePassDelegate.getClass();
        try {
            measurePassDelegate.f = true;
            if (measurePassDelegate.j) {
                boolean z = measurePassDelegate.q;
                measurePassDelegate.LJJLIIIJLLLLLLLZ(measurePassDelegate.l, measurePassDelegate.n, measurePassDelegate.f5074m);
                if (z && !measurePassDelegate.y && (layoutNodeLJJI = LayoutNodeLayoutDelegate.this.LIZ.LJJI()) != null) {
                    layoutNodeLJJI.LJJJJJL(false);
                }
                return;
            }
            "replace called on unplaced item".toString();
            throw new IllegalStateException("replace called on unplaced item");
        } finally {
            measurePassDelegate.f = false;
        }
    }

    public final void LJJJJLL() {
        int i;
        C0FK5 c0fk5 = this.x;
        for (C0FK7 c0fk7 = c0fk5.LIZLLL; c0fk7 != null; c0fk7 = c0fk7.e) {
            if (c0fk7.f1548m) {
                c0fk7.LJZL();
            }
        }
        C392820FLp<InterfaceC387150Ezu> c392820FLp = c0fk5.LJFF;
        if (c392820FLp != null && (i = c392820FLp.c) > 0) {
            InterfaceC387150Ezu[] interfaceC387150EzuArr = c392820FLp.a;
            int i2 = 0;
            do {
                InterfaceC387150Ezu interfaceC387150Ezu = interfaceC387150EzuArr[i2];
                if (interfaceC387150Ezu instanceof SuspendPointerInputElement) {
                    c392820FLp.LJIILJJIL(i2, new ForceUpdateElement((AbstractC389240F7v) interfaceC387150Ezu));
                }
                i2++;
            } while (i2 < i);
        }
        for (C0FK7 c0fk72 = c0fk5.LIZLLL; c0fk72 != null; c0fk72 = c0fk72.e) {
            if (c0fk72.f1548m) {
                c0fk72.LLD();
            }
        }
        for (C0FK7 c0fk73 = c0fk5.LIZLLL; c0fk73 != null; c0fk73 = c0fk73.e) {
            if (c0fk73.f1548m) {
                c0fk73.LJLLLLLL();
            }
        }
    }

    public final void LJJJLIIL() {
        if (this.d > 0 && this.g) {
            int i = 0;
            this.g = false;
            C392820FLp<LayoutNode> c392820FLp = this.f;
            if (c392820FLp == null) {
                c392820FLp = new C392820FLp<>(new LayoutNode[16]);
                this.f = c392820FLp;
            }
            c392820FLp.LJFF();
            C392820FLp<LayoutNode> c392820FLp2 = this.e.LIZ;
            int i2 = c392820FLp2.c;
            if (i2 > 0) {
                LayoutNode[] layoutNodeArr = c392820FLp2.a;
                do {
                    LayoutNode layoutNode = layoutNodeArr[i];
                    if (layoutNode.a) {
                        c392820FLp.LIZJ(c392820FLp.c, layoutNode.LJJIII());
                    } else {
                        c392820FLp.LIZIZ(layoutNode);
                    }
                    i++;
                } while (i < i2);
            }
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = this.y;
            layoutNodeLayoutDelegate.LJIILJJIL.u = true;
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate.LJIILL;
            if (lookaheadPassDelegate != null) {
                lookaheadPassDelegate.r = true;
            }
        }
    }

    public final void LJIILL() {
        C0FHE c0fhe;
        C0FK8 c0fk8 = this.i;
        String strLJIILJJIL = null;
        if (c0fk8 == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Cannot detach node that is already detached!  Tree: ");
            LayoutNode layoutNodeLJJI = LJJI();
            if (layoutNodeLJJI != null) {
                strLJIILJJIL = layoutNodeLJJI.LJIILJJIL(0);
            }
            sb.append(strLJIILJJIL);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        C0FK5 c0fk5 = this.x;
        if ((c0fk5.LJ.d & 1024) != 0) {
            for (C0FK7 c0fk7 = c0fk5.LIZLLL; c0fk7 != null; c0fk7 = c0fk7.e) {
                if ((c0fk7.c & 1024) != 0) {
                    C392820FLp c392820FLp = null;
                    C0FK7 c0fk7LIZJ = c0fk7;
                    do {
                        if (c0fk7LIZJ instanceof FocusTargetNode) {
                            FocusTargetNode focusTargetNode = (FocusTargetNode) c0fk7LIZJ;
                            if (focusTargetNode.LLFFF().isFocused()) {
                                C0FBS.LIZ(this).getFocusOwner().Wa(true, false);
                                focusTargetNode.LLFZ();
                            }
                        } else if ((c0fk7LIZJ.c & 1024) != 0 && (c0fk7LIZJ instanceof C0FKA)) {
                            int i = 0;
                            for (C0FK7 c0fk72 = ((C0FKA) c0fk7LIZJ).o; c0fk72 != null; c0fk72 = c0fk72.f) {
                                if ((c0fk72.c & 1024) != 0) {
                                    i++;
                                    if (i == 1) {
                                        c0fk7LIZJ = c0fk72;
                                    } else {
                                        if (c392820FLp == null) {
                                            c392820FLp = new C392820FLp(new C0FK7[16]);
                                        }
                                        if (c0fk7LIZJ != null) {
                                            c392820FLp.LIZIZ(c0fk7LIZJ);
                                            c0fk7LIZJ = null;
                                        }
                                        c392820FLp.LIZIZ(c0fk72);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        c0fk7LIZJ = C0FK2.LIZJ(c392820FLp);
                    } while (c0fk7LIZJ != null);
                }
            }
        }
        LayoutNode layoutNodeLJJI2 = LJJI();
        if (layoutNodeLJJI2 != null) {
            layoutNodeLJJI2.LJJIIZ();
            layoutNodeLJJI2.LJJIJ();
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = this.y;
            LayoutNodeLayoutDelegate.MeasurePassDelegate measurePassDelegate = layoutNodeLayoutDelegate.LJIILJJIL;
            UsageByParent usageByParent = UsageByParent.NotUsed;
            measurePassDelegate.k = usageByParent;
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate.LJIILL;
            if (lookaheadPassDelegate != null) {
                lookaheadPassDelegate.i = usageByParent;
            }
        }
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = this.y;
        C0FHF c0fhf = layoutNodeLayoutDelegate2.LJIILJJIL.s;
        c0fhf.LIZIZ = true;
        c0fhf.LIZJ = false;
        c0fhf.LJ = false;
        c0fhf.LIZLLL = false;
        c0fhf.LJFF = false;
        c0fhf.LJI = false;
        c0fhf.LJII = null;
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate2 = layoutNodeLayoutDelegate2.LJIILL;
        if (lookaheadPassDelegate2 != null && (c0fhe = lookaheadPassDelegate2.p) != null) {
            c0fhe.LIZIZ = true;
            c0fhe.LIZJ = false;
            c0fhe.LJ = false;
            c0fhe.LIZLLL = false;
            c0fhe.LJFF = false;
            c0fhe.LJI = false;
            c0fhe.LJII = null;
        }
        if (this.x.LIZJ(8)) {
            LJJIJIIJI();
        }
        for (C0FK7 c0fk73 = this.x.LIZLLL; c0fk73 != null; c0fk73 = c0fk73.e) {
            if (c0fk73.f1548m) {
                c0fk73.LLD();
            }
        }
        this.k = true;
        C392820FLp<LayoutNode> c392820FLp2 = this.e.LIZ;
        int i2 = c392820FLp2.c;
        if (i2 > 0) {
            LayoutNode[] layoutNodeArr = c392820FLp2.a;
            int i3 = 0;
            do {
                layoutNodeArr[i3].LJIILL();
                i3++;
            } while (i3 < i2);
        }
        this.k = false;
        for (C0FK7 c0fk74 = this.x.LIZLLL; c0fk74 != null; c0fk74 = c0fk74.e) {
            if (c0fk74.f1548m) {
                c0fk74.LJLLLLLL();
            }
        }
        c0fk8.LJIIJJI(this);
        this.i = null;
        LJJJJZI(null);
        this.j = 0;
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate3 = this.y;
        LayoutNodeLayoutDelegate.MeasurePassDelegate measurePassDelegate2 = layoutNodeLayoutDelegate3.LJIILJJIL;
        measurePassDelegate2.h = UserPublishActiveness.INVALID_VALUE;
        measurePassDelegate2.g = UserPublishActiveness.INVALID_VALUE;
        measurePassDelegate2.q = false;
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate3 = layoutNodeLayoutDelegate3.LJIILL;
        if (lookaheadPassDelegate3 != null) {
            lookaheadPassDelegate3.h = UserPublishActiveness.INVALID_VALUE;
            lookaheadPassDelegate3.g = UserPublishActiveness.INVALID_VALUE;
            lookaheadPassDelegate3.o = false;
        }
    }

    public final void LJIILLIIL(InterfaceC372460EcD interfaceC372460EcD) {
        this.x.LIZJ.LJLIIL(interfaceC372460EcD);
    }

    public final void LJJJJIZL(boolean z) {
        C0FK8 c0fk8;
        if (!this.a && (c0fk8 = this.i) != null) {
            c0fk8.LJIILLIIL(this, true, z);
        }
    }

    public final void LJJJJJL(boolean z) {
        C0FK8 c0fk8;
        if (!this.a && (c0fk8 = this.i) != null) {
            c0fk8.LJIILLIIL(this, false, z);
        }
    }

    @Override // androidx.compose.ui.node.ComposeUiNode
    public final void LIZ(LayoutDirection layoutDirection) {
        if (this.r != layoutDirection) {
            this.r = layoutDirection;
            LJJIJ();
            LayoutNode layoutNodeLJJI = LJJI();
            if (layoutNodeLJJI != null) {
                layoutNodeLJJI.LJJIIZ();
            }
            LJJIIZI();
        }
    }

    @Override // androidx.compose.ui.node.ComposeUiNode
    public final void LIZJ(C0FH2 c0fh2) {
        if (!Intrinsics.areEqual(this.o, c0fh2)) {
            this.o = c0fh2;
            this.p.LIZIZ.setValue(c0fh2);
            LJJIJ();
        }
    }

    public final void LJJJJZI(LayoutNode layoutNode) {
        if (!Intrinsics.areEqual(layoutNode, this.c)) {
            this.c = layoutNode;
            if (layoutNode != null) {
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = this.y;
                if (layoutNodeLayoutDelegate.LJIILL == null) {
                    layoutNodeLayoutDelegate.LJIILL = layoutNodeLayoutDelegate.new LookaheadPassDelegate();
                }
                C0FK5 c0fk5 = this.x;
                NodeCoordinator nodeCoordinator = c0fk5.LIZIZ.j;
                for (NodeCoordinator nodeCoordinator2 = c0fk5.LIZJ; !Intrinsics.areEqual(nodeCoordinator2, nodeCoordinator) && nodeCoordinator2 != null; nodeCoordinator2 = nodeCoordinator2.j) {
                    nodeCoordinator2.LJLILLLLZI();
                }
            }
            LJJIJ();
        }
    }

    public static void LJJJJLI(LayoutNode layoutNode) {
        if (C0FKI.LIZ[layoutNode.y.LIZJ.ordinal()] == 1) {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.y;
            if (layoutNodeLayoutDelegate.LJI) {
                LJJJJJ(layoutNode, true, 2);
                return;
            }
            if (layoutNodeLayoutDelegate.LJII) {
                layoutNode.LJJJJIZL(true);
            }
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = layoutNode.y;
            if (layoutNodeLayoutDelegate2.LIZLLL) {
                LJJJJL(layoutNode, true, 2);
                return;
            } else {
                if (!layoutNodeLayoutDelegate2.LJ) {
                    return;
                }
                layoutNode.LJJJJJL(true);
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unexpected state ");
        sb.append(layoutNode.y.LIZJ);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [X.0FK7] */
    @Override // androidx.compose.ui.node.ComposeUiNode
    public final void LJIIJ(InterfaceC371430EaY interfaceC371430EaY) {
        if (!Intrinsics.areEqual(this.s, interfaceC371430EaY)) {
            this.s = interfaceC371430EaY;
            C0FK7 c0fk7 = this.x.LJ;
            if ((c0fk7.d & 16) != 0) {
                do {
                    if ((c0fk7.c & 16) != 0) {
                        C0FKA c0fkaLIZJ = c0fk7;
                        ?? c392820FLp = 0;
                        do {
                            if (c0fkaLIZJ instanceof InterfaceC373440Edn) {
                                ((InterfaceC373440Edn) c0fkaLIZJ).LJIJI();
                            } else if ((c0fkaLIZJ.c & 16) != 0 && (c0fkaLIZJ instanceof C0FKA)) {
                                C0FK7 c0fk72 = c0fkaLIZJ.o;
                                int i = 0;
                                c392820FLp = c392820FLp;
                                c0fkaLIZJ = c0fkaLIZJ;
                                while (c0fk72 != null) {
                                    if ((c0fk72.c & 16) != 0) {
                                        i++;
                                        c392820FLp = c392820FLp;
                                        if (i == 1) {
                                            c0fkaLIZJ = c0fk72;
                                        } else {
                                            if (c392820FLp == 0) {
                                                c392820FLp = new C392820FLp(new C0FK7[16]);
                                            }
                                            if (c0fkaLIZJ != 0) {
                                                c392820FLp.LIZIZ(c0fkaLIZJ);
                                                c0fkaLIZJ = 0;
                                            }
                                            c392820FLp.LIZIZ(c0fk72);
                                        }
                                    }
                                    c0fk72 = c0fk72.f;
                                    c392820FLp = c392820FLp;
                                    c0fkaLIZJ = c0fkaLIZJ;
                                }
                                if (i == 1) {
                                }
                            }
                            c0fkaLIZJ = C0FK2.LIZJ(c392820FLp);
                        } while (c0fkaLIZJ != 0);
                    }
                    if ((c0fk7.d & 16) != 0) {
                        c0fk7 = c0fk7.f;
                    } else {
                        return;
                    }
                } while (c0fk7 != null);
            }
        }
    }

    public final String LJIILJJIL(int i) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
        sb.append("|-");
        sb.append(toString());
        sb.append('\n');
        C392820FLp<LayoutNode> c392820FLpLJJIII = LJJIII();
        int i3 = c392820FLpLJJIII.c;
        if (i3 > 0) {
            LayoutNode[] layoutNodeArr = c392820FLpLJJIII.a;
            int i4 = 0;
            do {
                sb.append(layoutNodeArr[i4].LJIILJJIL(i + 1));
                i4++;
            } while (i4 < i3);
        }
        String string = sb.toString();
        if (i == 0) {
            String strSubstring = string.substring(0, string.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        }
        return string;
    }

    public final void LJJJ(LayoutNode layoutNode) {
        if (layoutNode.y.LJIILIIL > 0) {
            this.y.LIZIZ(r1.LJIILIIL - 1);
        }
        if (this.i != null) {
            layoutNode.LJIILL();
        }
        layoutNode.h = null;
        layoutNode.x.LIZJ.k = null;
        if (layoutNode.a) {
            this.d--;
            C392820FLp<LayoutNode> c392820FLp = layoutNode.e.LIZ;
            int i = c392820FLp.c;
            if (i > 0) {
                LayoutNode[] layoutNodeArr = c392820FLp.a;
                int i2 = 0;
                do {
                    layoutNodeArr[i2].x.LIZJ.k = null;
                    i2++;
                } while (i2 < i);
            }
        }
        LJJIJIIJIL();
        LJJJI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [X.0FK7] */
    @Override // androidx.compose.ui.node.ComposeUiNode
    public final void LIZLLL(InterfaceC371120Ea3 interfaceC371120Ea3) {
        if (!Intrinsics.areEqual(this.q, interfaceC371120Ea3)) {
            this.q = interfaceC371120Ea3;
            LJJIJ();
            LayoutNode layoutNodeLJJI = LJJI();
            if (layoutNodeLJJI != null) {
                layoutNodeLJJI.LJJIIZ();
            }
            LJJIIZI();
            C0FK7 c0fk7 = this.x.LJ;
            if ((c0fk7.d & 16) != 0) {
                do {
                    if ((c0fk7.c & 16) != 0) {
                        C0FKA c0fkaLIZJ = c0fk7;
                        ?? c392820FLp = 0;
                        do {
                            if (c0fkaLIZJ instanceof InterfaceC373440Edn) {
                                ((InterfaceC373440Edn) c0fkaLIZJ).LJJIZ();
                            } else if ((c0fkaLIZJ.c & 16) != 0 && (c0fkaLIZJ instanceof C0FKA)) {
                                C0FK7 c0fk72 = c0fkaLIZJ.o;
                                int i = 0;
                                c392820FLp = c392820FLp;
                                c0fkaLIZJ = c0fkaLIZJ;
                                while (c0fk72 != null) {
                                    if ((c0fk72.c & 16) != 0) {
                                        i++;
                                        c392820FLp = c392820FLp;
                                        if (i == 1) {
                                            c0fkaLIZJ = c0fk72;
                                        } else {
                                            if (c392820FLp == 0) {
                                                c392820FLp = new C392820FLp(new C0FK7[16]);
                                            }
                                            if (c0fkaLIZJ != 0) {
                                                c392820FLp.LIZIZ(c0fkaLIZJ);
                                                c0fkaLIZJ = 0;
                                            }
                                            c392820FLp.LIZIZ(c0fk72);
                                        }
                                    }
                                    c0fk72 = c0fk72.f;
                                    c392820FLp = c392820FLp;
                                    c0fkaLIZJ = c0fkaLIZJ;
                                }
                                if (i == 1) {
                                }
                            }
                            c0fkaLIZJ = C0FK2.LIZJ(c392820FLp);
                        } while (c0fkaLIZJ != 0);
                    }
                    if ((c0fk7.d & 16) != 0) {
                        c0fk7 = c0fk7.f;
                    } else {
                        return;
                    }
                } while (c0fk7 != null);
            }
        }
    }

    @Override // androidx.compose.ui.node.ComposeUiNode
    public final void LJII(C0FKW c0fkw) {
        this.f5071t = c0fkw;
        LIZLLL((InterfaceC371120Ea3) c0fkw.LIZ(CompositionLocalsKt.LJ));
        LIZ((LayoutDirection) c0fkw.LIZ(CompositionLocalsKt.LJIIJ));
        LJIIJ((InterfaceC371430EaY) c0fkw.LIZ(CompositionLocalsKt.LJIILL));
        C0FK7 c0fk7 = this.x.LJ;
        if ((c0fk7.d & 32768) != 0) {
            do {
                if ((c0fk7.c & 32768) != 0) {
                    C0FK7 c0fk7LIZJ = c0fk7;
                    C392820FLp c392820FLp = null;
                    do {
                        if (c0fk7LIZJ instanceof InterfaceC372170Ebk) {
                            C0FK7 node = c0fk7LIZJ.getNode();
                            if (node.f1548m) {
                                C0FK3.LIZLLL(node);
                            } else {
                                node.j = true;
                            }
                        } else if ((c0fk7LIZJ.c & 32768) != 0 && (c0fk7LIZJ instanceof C0FKA)) {
                            int i = 0;
                            for (C0FK7 c0fk72 = ((C0FKA) c0fk7LIZJ).o; c0fk72 != null; c0fk72 = c0fk72.f) {
                                if ((c0fk72.c & 32768) != 0) {
                                    i++;
                                    if (i == 1) {
                                        c0fk7LIZJ = c0fk72;
                                    } else {
                                        if (c392820FLp == null) {
                                            c392820FLp = new C392820FLp(new C0FK7[16]);
                                        }
                                        if (c0fk7LIZJ != null) {
                                            c392820FLp.LIZIZ(c0fk7LIZJ);
                                            c0fk7LIZJ = null;
                                        }
                                        c392820FLp.LIZIZ(c0fk72);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        c0fk7LIZJ = C0FK2.LIZJ(c392820FLp);
                    } while (c0fk7LIZJ != null);
                }
                if ((c0fk7.d & 32768) != 0) {
                    c0fk7 = c0fk7.f;
                } else {
                    return;
                }
            } while (c0fk7 != null);
        }
    }

    @Override // androidx.compose.ui.node.ComposeUiNode
    public final void LJI(InterfaceC387190Ezy interfaceC387190Ezy) {
        int i;
        C392230FJi c392230FJi;
        boolean z;
        if (this.a && this.C != InterfaceC387190Ezy.LIZ) {
            "Modifiers are not supported on virtual LayoutNodes".toString();
            throw new IllegalArgumentException("Modifiers are not supported on virtual LayoutNodes");
        }
        if (!this.E) {
            this.C = interfaceC387190Ezy;
            C0FK5 c0fk5 = this.x;
            C0FK7 c0fk7 = c0fk5.LJ;
            C392420FKb c392420FKb = C0FKO.LIZ;
            if (c0fk7 != c392420FKb) {
                c0fk7.e = c392420FKb;
                c392420FKb.f = c0fk7;
                C392820FLp<InterfaceC387150Ezu> c392820FLp = c0fk5.LJFF;
                if (c392820FLp != null) {
                    i = c392820FLp.c;
                } else {
                    i = 0;
                }
                C392820FLp<InterfaceC387150Ezu> c392820FLp2 = c0fk5.LJI;
                if (c392820FLp2 == null) {
                    c392820FLp2 = new C392820FLp<>(new InterfaceC387150Ezu[16]);
                }
                C392820FLp c392820FLp3 = new C392820FLp(new InterfaceC387190Ezy[RangesKt___RangesKt.coerceAtLeast(c392820FLp2.c, 16)]);
                c392820FLp3.LIZIZ(interfaceC387190Ezy);
                ALambdaS892S0100000_8 aLambdaS892S0100000_8 = null;
                while (c392820FLp3.LJIIJ()) {
                    InterfaceC387190Ezy interfaceC387190Ezy2 = (InterfaceC387190Ezy) c392820FLp3.LJIIL(c392820FLp3.c - 1);
                    if (interfaceC387190Ezy2 instanceof CombinedModifier) {
                        CombinedModifier combinedModifier = (CombinedModifier) interfaceC387190Ezy2;
                        c392820FLp3.LIZIZ(combinedModifier.LIZJ);
                        c392820FLp3.LIZIZ(combinedModifier.LIZIZ);
                    } else if (interfaceC387190Ezy2 instanceof InterfaceC387150Ezu) {
                        c392820FLp2.LIZIZ(interfaceC387190Ezy2);
                    } else {
                        if (aLambdaS892S0100000_8 == null) {
                            aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(c392820FLp2, (C392820FLp<InterfaceC387150Ezu>) 72);
                        }
                        interfaceC387190Ezy2.LJIJI(aLambdaS892S0100000_8);
                    }
                }
                if (c392820FLp2.c == i) {
                    C0FK7 c0fk72 = c392420FKb.f;
                    int i2 = 0;
                    while (true) {
                        if (c0fk72 == null || i2 >= i) {
                            break;
                        }
                        if (c392820FLp != null) {
                            InterfaceC387150Ezu interfaceC387150Ezu = c392820FLp.a[i2];
                            InterfaceC387150Ezu interfaceC387150Ezu2 = c392820FLp2.a[i2];
                            int iLIZ = C0FKO.LIZ(interfaceC387150Ezu, interfaceC387150Ezu2);
                            if (iLIZ != 0) {
                                if (iLIZ == 1) {
                                    C0FK5.LJII(interfaceC387150Ezu, interfaceC387150Ezu2, c0fk72);
                                }
                                c0fk72 = c0fk72.f;
                                i2++;
                            } else {
                                c0fk72 = c0fk72.e;
                                break;
                            }
                        } else {
                            "expected prior modifier list to be non-empty".toString();
                            throw new IllegalStateException("expected prior modifier list to be non-empty");
                        }
                    }
                    if (i2 < i) {
                        if (c392820FLp != null) {
                            if (c0fk72 != null) {
                                c0fk5.LJFF(i2, c392820FLp, c392820FLp2, c0fk72, c0fk5.LIZ.LJJIJIL());
                                z = true;
                            } else {
                                "structuralUpdate requires a non-null tail".toString();
                                throw new IllegalStateException("structuralUpdate requires a non-null tail");
                            }
                        } else {
                            "expected prior modifier list to be non-empty".toString();
                            throw new IllegalStateException("expected prior modifier list to be non-empty");
                        }
                    }
                    z = false;
                } else {
                    if (!c0fk5.LIZ.LJJIJIL() && i == 0) {
                        C0FK7 c0fk7LIZ = c392420FKb;
                        for (int i3 = 0; i3 < c392820FLp2.c; i3++) {
                            c0fk7LIZ = C0FK5.LIZ(c392820FLp2.a[i3], c0fk7LIZ);
                        }
                        int i4 = 0;
                        for (C0FK7 c0fk73 = c0fk5.LIZLLL.e; c0fk73 != null && c0fk73 != C0FKO.LIZ; c0fk73 = c0fk73.e) {
                            i4 |= c0fk73.c;
                            c0fk73.d = i4;
                        }
                    } else if (c392820FLp2.c == 0) {
                        if (c392820FLp != null) {
                            C0FK7 c0fk74 = c392420FKb.f;
                            for (int i5 = 0; c0fk74 != null && i5 < c392820FLp.c; i5++) {
                                c0fk74 = C0FK5.LIZIZ(c0fk74).f;
                            }
                            C392230FJi c392230FJi2 = c0fk5.LIZIZ;
                            LayoutNode layoutNodeLJJI = c0fk5.LIZ.LJJI();
                            if (layoutNodeLJJI != null) {
                                c392230FJi = layoutNodeLJJI.x.LIZIZ;
                            } else {
                                c392230FJi = null;
                            }
                            c392230FJi2.k = c392230FJi;
                            c0fk5.LIZJ = c0fk5.LIZIZ;
                            z = false;
                        } else {
                            "expected prior modifier list to be non-empty".toString();
                            throw new IllegalStateException("expected prior modifier list to be non-empty");
                        }
                    } else {
                        if (c392820FLp == null) {
                            c392820FLp = new C392820FLp<>(new InterfaceC387150Ezu[16]);
                        }
                        c0fk5.LJFF(0, c392820FLp, c392820FLp2, c392420FKb, c0fk5.LIZ.LJJIJIL());
                    }
                    z = true;
                }
                c0fk5.LJFF = c392820FLp2;
                if (c392820FLp != null) {
                    c392820FLp.LJFF();
                } else {
                    c392820FLp = null;
                }
                c0fk5.LJI = c392820FLp;
                C392420FKb c392420FKb2 = C0FKO.LIZ;
                if (c392420FKb == c392420FKb2) {
                    C0FK7 c0fk75 = c392420FKb2.f;
                    if (c0fk75 == null) {
                        c0fk75 = c0fk5.LIZLLL;
                    }
                    c0fk75.e = null;
                    c392420FKb2.f = null;
                    c392420FKb2.d = -1;
                    c392420FKb2.h = null;
                    if (c0fk75 != c392420FKb2) {
                        c0fk5.LJ = c0fk75;
                        if (z) {
                            c0fk5.LJI();
                        }
                        this.y.LJ();
                        if (this.x.LIZJ(512) && this.c == null) {
                            LJJJJZI(this);
                            return;
                        }
                        return;
                    }
                    "trimChain did not update the head".toString();
                    throw new IllegalStateException("trimChain did not update the head");
                }
                "trimChain called on already trimmed chain".toString();
                throw new IllegalStateException("trimChain called on already trimmed chain");
            }
            "padChain called on already padded chain".toString();
            throw new IllegalStateException("padChain called on already padded chain");
        }
        "modifier is updated when deactivated".toString();
        throw new IllegalArgumentException("modifier is updated when deactivated");
    }

    public final void LJIIJJI(C0FK8 c0fk8) {
        boolean z;
        int i;
        LayoutNode layoutNode;
        boolean z2;
        boolean z3;
        boolean z4;
        C0FK8 c0fk82;
        if (this.i == null) {
            LayoutNode layoutNode2 = this.h;
            if (layoutNode2 != null && !Intrinsics.areEqual(layoutNode2.i, c0fk8)) {
                z = false;
            } else {
                z = true;
            }
            C392230FJi c392230FJi = null;
            String strLJIILJJIL = null;
            if (!z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Attaching to a different owner(");
                sb.append(c0fk8);
                sb.append(") than the parent's owner(");
                LayoutNode layoutNodeLJJI = LJJI();
                if (layoutNodeLJJI != null) {
                    c0fk82 = layoutNodeLJJI.i;
                } else {
                    c0fk82 = null;
                }
                sb.append(c0fk82);
                sb.append("). This tree: ");
                sb.append(LJIILJJIL(0));
                sb.append(" Parent tree: ");
                LayoutNode layoutNode3 = this.h;
                if (layoutNode3 != null) {
                    strLJIILJJIL = layoutNode3.LJIILJJIL(0);
                }
                sb.append(strLJIILJJIL);
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalStateException(strRelease);
            }
            LayoutNode layoutNodeLJJI2 = LJJI();
            if (layoutNodeLJJI2 == null) {
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = this.y;
                layoutNodeLayoutDelegate.LJIILJJIL.q = true;
                LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate.LJIILL;
                if (lookaheadPassDelegate != null) {
                    lookaheadPassDelegate.o = true;
                }
            }
            C0FK5 c0fk5 = this.x;
            NodeCoordinator nodeCoordinator = c0fk5.LIZJ;
            if (layoutNodeLJJI2 != null) {
                c392230FJi = layoutNodeLJJI2.x.LIZIZ;
            }
            nodeCoordinator.k = c392230FJi;
            this.i = c0fk8;
            if (layoutNodeLJJI2 != null) {
                i = layoutNodeLJJI2.j;
            } else {
                i = -1;
            }
            this.j = i + 1;
            if (c0fk5.LIZJ(8)) {
                LJJIJIIJI();
            }
            c0fk8.LJ();
            LayoutNode layoutNode4 = this.h;
            if (layoutNode4 == null || (layoutNode = layoutNode4.c) == null) {
                layoutNode = this.c;
            }
            LJJJJZI(layoutNode);
            if (!this.E) {
                for (C0FK7 c0fk7 = this.x.LJ; c0fk7 != null; c0fk7 = c0fk7.f) {
                    c0fk7.LJLLLL();
                }
            }
            C392820FLp<LayoutNode> c392820FLp = this.e.LIZ;
            int i2 = c392820FLp.c;
            if (i2 > 0) {
                LayoutNode[] layoutNodeArr = c392820FLp.a;
                int i3 = 0;
                do {
                    layoutNodeArr[i3].LJIIJJI(c0fk8);
                    i3++;
                } while (i3 < i2);
            }
            if (!this.E) {
                this.x.LJ();
            }
            LJJIJ();
            if (layoutNodeLJJI2 != null) {
                layoutNodeLJJI2.LJJIJ();
            }
            C0FK5 c0fk52 = this.x;
            NodeCoordinator nodeCoordinator2 = c0fk52.LIZIZ.j;
            for (NodeCoordinator nodeCoordinator3 = c0fk52.LIZJ; !Intrinsics.areEqual(nodeCoordinator3, nodeCoordinator2) && nodeCoordinator3 != null; nodeCoordinator3 = nodeCoordinator3.j) {
                nodeCoordinator3.LLIFFJFJJ(nodeCoordinator3.n, true);
                InterfaceC392340FJt interfaceC392340FJt = nodeCoordinator3.A;
                if (interfaceC392340FJt != null) {
                    interfaceC392340FJt.invalidate();
                }
            }
            this.y.LJ();
            if (!this.E) {
                C0FK7 c0fk72 = this.x.LJ;
                if ((c0fk72.d & 7168) != 0) {
                    do {
                        int i4 = c0fk72.c;
                        if ((i4 & 1024) != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if ((i4 & 2048) != 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        boolean z5 = z2 | z3;
                        if ((i4 & 4096) != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z4 | z5) {
                            C0FK3.LIZ(c0fk72);
                        }
                        c0fk72 = c0fk72.f;
                    } while (c0fk72 != null);
                    return;
                }
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Cannot attach ");
        sb2.append(this);
        sb2.append(" as it already is attached.  Tree: ");
        sb2.append(LJIILJJIL(0));
        String strRelease2 = StringBuilderCache.release(sb2);
        strRelease2.toString();
        throw new IllegalStateException(strRelease2);
    }

    public final void LJJJJ(int i, int i2) {
        if (i2 >= 0) {
            int i3 = (i2 + i) - 1;
            if (i > i3) {
                return;
            }
            while (true) {
                C0FKQ<LayoutNode> c0fkq = this.e;
                LayoutNode layoutNodeLJIIL = c0fkq.LIZ.LJIIL(i3);
                c0fkq.LIZIZ.invoke();
                LJJJ(layoutNodeLJIIL);
                if (i3 != i) {
                    i3--;
                } else {
                    return;
                }
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("count (");
            sb.append(i2);
            sb.append(") must be greater than 0");
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
    }

    public LayoutNode(boolean z, int i) {
        this.a = z;
        this.b = i;
        this.e = new C0FKQ<>(new C392820FLp(new LayoutNode[16]), new ALambdaS839S0100000_8(this, 48));
        this.f5070m = new C392820FLp<>(new LayoutNode[16]);
        this.n = true;
        this.o = F;
        this.p = new C392250FJk(this);
        this.q = C0FBS.LIZ;
        this.r = LayoutDirection.Ltr;
        this.s = H;
        C0FKW.LIZJ.getClass();
        this.f5071t = C0FKZ.LIZIZ;
        UsageByParent usageByParent = UsageByParent.NotUsed;
        this.u = usageByParent;
        this.v = usageByParent;
        this.x = new C0FK5(this);
        this.y = new LayoutNodeLayoutDelegate(this);
        this.B = true;
        this.C = InterfaceC387190Ezy.LIZ;
    }

    public final void LJJIIJZLJL(int i, LayoutNode layoutNode) {
        boolean z;
        String strLJIILJJIL;
        if (layoutNode.h == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Cannot insert ");
            sb.append(layoutNode);
            sb.append(" because it already has a parent. This tree: ");
            sb.append(LJIILJJIL(0));
            sb.append(" Other tree: ");
            LayoutNode layoutNode2 = layoutNode.h;
            if (layoutNode2 != null) {
                strLJIILJJIL = layoutNode2.LJIILJJIL(0);
            } else {
                strLJIILJJIL = null;
            }
            sb.append(strLJIILJJIL);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        if (layoutNode.i == null) {
            layoutNode.h = this;
            C0FKQ<LayoutNode> c0fkq = this.e;
            c0fkq.LIZ.LIZ(i, layoutNode);
            c0fkq.LIZIZ.invoke();
            LJJJI();
            if (layoutNode.a) {
                this.d++;
            }
            LJJIJIIJIL();
            C0FK8 c0fk8 = this.i;
            if (c0fk8 != null) {
                layoutNode.LJIIJJI(c0fk8);
            }
            if (layoutNode.y.LJIILIIL > 0) {
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = this.y;
                layoutNodeLayoutDelegate.LIZIZ(layoutNodeLayoutDelegate.LJIILIIL + 1);
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Cannot insert ");
        sb2.append(layoutNode);
        sb2.append(" because it already has an owner. This tree: ");
        sb2.append(LJIILJJIL(0));
        sb2.append(" Other tree: ");
        sb2.append(layoutNode.LJIILJJIL(0));
        String strRelease2 = StringBuilderCache.release(sb2);
        strRelease2.toString();
        throw new IllegalStateException(strRelease2);
    }

    public LayoutNode(boolean z, int i, int i2) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? C388890F6m.LIZ.addAndGet(1) : 0);
    }

    public final void LJJIZ(int i, int i2, int i3) {
        int i4;
        if (i == i2) {
            return;
        }
        for (int i5 = 0; i5 < i3; i5++) {
            if (i > i2) {
                i4 = i + i5;
            } else {
                i4 = i;
            }
            int i6 = i > i2 ? i2 + i5 : (i2 + i3) - 2;
            C0FKQ<LayoutNode> c0fkq = this.e;
            LayoutNode layoutNodeLJIIL = c0fkq.LIZ.LJIIL(i4);
            c0fkq.LIZIZ.invoke();
            C0FKQ<LayoutNode> c0fkq2 = this.e;
            c0fkq2.LIZ.LIZ(i6, layoutNodeLJIIL);
            c0fkq2.LIZIZ.invoke();
        }
        LJJJI();
        LJJIJIIJIL();
        LJJIJ();
    }

    public static void LJJJJL(LayoutNode layoutNode, boolean z, int i) {
        boolean z2;
        C0FK8 c0fk8;
        LayoutNode layoutNodeLJJI;
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!layoutNode.k && !layoutNode.a && (c0fk8 = layoutNode.i) != null) {
            c0fk8.LJFF(layoutNode, false, z, z2);
            LayoutNodeLayoutDelegate.MeasurePassDelegate measurePassDelegate = layoutNode.y.LJIILJJIL;
            LayoutNode layoutNodeLJJI2 = LayoutNodeLayoutDelegate.this.LIZ.LJJI();
            UsageByParent usageByParent = LayoutNodeLayoutDelegate.this.LIZ.u;
            if (layoutNodeLJJI2 != null && usageByParent != UsageByParent.NotUsed) {
                while (layoutNodeLJJI2.u == usageByParent && (layoutNodeLJJI = layoutNodeLJJI2.LJJI()) != null) {
                    layoutNodeLJJI2 = layoutNodeLJJI;
                }
                int i2 = C0FKE.LIZIZ[usageByParent.ordinal()];
                if (i2 != 1) {
                    if (i2 == 2) {
                        layoutNodeLJJI2.LJJJJJL(z);
                        return;
                    } else {
                        "Intrinsics isn't used by the parent".toString();
                        throw new IllegalStateException("Intrinsics isn't used by the parent");
                    }
                }
                LJJJJL(layoutNodeLJJI2, z, 2);
            }
        }
    }

    public static void LJJJJJ(LayoutNode layoutNode, boolean z, int i) {
        boolean z2;
        LayoutNode layoutNodeLJJI;
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (layoutNode.c != null) {
            C0FK8 c0fk8 = layoutNode.i;
            if (c0fk8 != null && !layoutNode.k && !layoutNode.a) {
                c0fk8.LJFF(layoutNode, true, z, z2);
                LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNode.y.LJIILL;
                Intrinsics.checkNotNull(lookaheadPassDelegate);
                LayoutNode layoutNodeLJJI2 = LayoutNodeLayoutDelegate.this.LIZ.LJJI();
                UsageByParent usageByParent = LayoutNodeLayoutDelegate.this.LIZ.u;
                if (layoutNodeLJJI2 != null && usageByParent != UsageByParent.NotUsed) {
                    while (layoutNodeLJJI2.u == usageByParent && (layoutNodeLJJI = layoutNodeLJJI2.LJJI()) != null) {
                        layoutNodeLJJI2 = layoutNodeLJJI;
                    }
                    int i2 = C0FKD.LIZIZ[usageByParent.ordinal()];
                    if (i2 != 1) {
                        if (i2 == 2) {
                            if (layoutNodeLJJI2.c != null) {
                                layoutNodeLJJI2.LJJJJIZL(z);
                                return;
                            } else {
                                layoutNodeLJJI2.LJJJJJL(z);
                                return;
                            }
                        }
                        "Intrinsics isn't used by the parent".toString();
                        throw new IllegalStateException("Intrinsics isn't used by the parent");
                    }
                    if (layoutNodeLJJI2.c != null) {
                        LJJJJJ(layoutNodeLJJI2, z, 2);
                        return;
                    } else {
                        LJJJJL(layoutNodeLJJI2, z, 2);
                        return;
                    }
                }
                return;
            }
            return;
        }
        "Lookahead measure cannot be requested on a node that is not a part of theLookaheadScope".toString();
        throw new IllegalStateException("Lookahead measure cannot be requested on a node that is not a part of theLookaheadScope");
    }

    public final void LJJIIJ(long j, C392280FJn c392280FJn, boolean z, boolean z2) {
        this.x.LIZJ.LJLLLLLL(NodeCoordinator.F, this.x.LIZJ.LJLJJI(j), c392280FJn, z, z2);
    }
}
