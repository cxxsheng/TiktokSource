package androidx.compose.ui.node;

import X.C0F3U;
import X.C0F42;
import X.C0F43;
import X.C0F45;
import X.C0F47;
import X.C0FBS;
import X.C0FCX;
import X.C0FHE;
import X.C0FHF;
import X.C0FHG;
import X.C0FK5;
import X.C0FK8;
import X.C0FKD;
import X.C0FKE;
import X.C0FKF;
import X.C0FKT;
import X.C371070EZy;
import X.C386400Eyh;
import X.C387380F0r;
import X.C392230FJi;
import X.C392820FLp;
import X.InterfaceC389360F8h;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.ALambdaS54S0200100_8;
import kotlin.jvm.internal.ALambdaS71S0100100_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class LayoutNodeLayoutDelegate {
    public final LayoutNode LIZ;
    public boolean LIZIZ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public int LJIILIIL;
    public LookaheadPassDelegate LJIILL;
    public LayoutNode.LayoutState LIZJ = LayoutNode.LayoutState.Idle;
    public final MeasurePassDelegate LJIILJJIL = new MeasurePassDelegate();
    public long LJIILLIIL = C0F42.LIZ(0, UserPublishActiveness.INVALID_VALUE, 0, UserPublishActiveness.INVALID_VALUE);
    public final Function0<Unit> LJIIZILJ = new ALambdaS839S0100000_8(this, 50);

    public final class LookaheadPassDelegate extends C0FCX implements C0F3U, C0FKF {
        public boolean f;
        public boolean j;
        public boolean k;
        public C0F43 l;
        public Function1<? super InterfaceC389360F8h, Unit> n;
        public boolean o;
        public boolean s;
        public Object u;
        public boolean v;
        public int g = UserPublishActiveness.INVALID_VALUE;
        public int h = UserPublishActiveness.INVALID_VALUE;
        public LayoutNode.UsageByParent i = LayoutNode.UsageByParent.NotUsed;

        /* renamed from: m, reason: collision with root package name */
        public long f5072m = C387380F0r.LIZIZ;
        public final C0FHE p = new AlignmentLines(this) { // from class: X.0FHE
            @Override // androidx.compose.ui.node.AlignmentLines
            public final Map<C0EZT, Integer> LIZJ(NodeCoordinator nodeCoordinator) {
                C0FHG c0fhgLJLJJL = nodeCoordinator.LJLJJL();
                Intrinsics.checkNotNull(c0fhgLJLJJL);
                return c0fhgLJLJJL.LJJLIIIIJ().LIZLLL();
            }

            @Override // androidx.compose.ui.node.AlignmentLines
            public final int LIZLLL(NodeCoordinator nodeCoordinator, C0EZT c0ezt) {
                C0FHG c0fhgLJLJJL = nodeCoordinator.LJLJJL();
                Intrinsics.checkNotNull(c0fhgLJLJJL);
                return c0fhgLJLJJL.LJJJLZIJ(c0ezt);
            }

            @Override // androidx.compose.ui.node.AlignmentLines
            public final long LIZIZ(NodeCoordinator nodeCoordinator, long j) {
                C0FHG c0fhgLJLJJL = nodeCoordinator.LJLJJL();
                Intrinsics.checkNotNull(c0fhgLJLJJL);
                long j2 = c0fhgLJLJJL.j;
                return C0EYM.LJII(C0EX3.LIZ((int) (j2 >> 32), C387380F0r.LIZJ(j2)), j);
            }
        };
        public final C392820FLp<LookaheadPassDelegate> q = new C392820FLp<>(new LookaheadPassDelegate[16]);
        public boolean r = true;

        /* renamed from: t, reason: collision with root package name */
        public boolean f5073t = true;

        @Override // X.C0FKF
        public final AlignmentLines LIZLLL() {
            return this.p;
        }

        @Override // X.C0FKF
        public final boolean LJIJJLI() {
            return this.o;
        }

        @Override // X.C0FCX, X.C0F4Z
        public final Object LJJJ() {
            return this.u;
        }

        @Override // X.C0FKF
        public final void LJJIIZ() {
            LayoutNode.LJJJJJ(LayoutNodeLayoutDelegate.this.LIZ, false, 3);
        }

        @Override // X.C0FKF
        public final C392230FJi LJJJJI() {
            return LayoutNodeLayoutDelegate.this.LIZ.x.LIZIZ;
        }

        @Override // X.C0FKF
        public final void requestLayout() {
            LayoutNodeLayoutDelegate.this.LIZ.LJJJJIZL(false);
        }

        @Override // X.C0FKF
        public final C0FKF LJJIJIIJI() {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate;
            LayoutNode layoutNodeLJJI = LayoutNodeLayoutDelegate.this.LIZ.LJJI();
            if (layoutNodeLJJI != null && (layoutNodeLayoutDelegate = layoutNodeLJJI.y) != null) {
                return layoutNodeLayoutDelegate.LJIILL;
            }
            return null;
        }

        @Override // X.C0FCX
        public final int LJJJJJL() {
            C0FHG c0fhgLJLJJL = LayoutNodeLayoutDelegate.this.LIZ().LJLJJL();
            Intrinsics.checkNotNull(c0fhgLJLJJL);
            return c0fhgLJLJJL.LJJJJJL();
        }

        @Override // X.C0FCX
        public final int LJJJJL() {
            C0FHG c0fhgLJLJJL = LayoutNodeLayoutDelegate.this.LIZ().LJLJJL();
            Intrinsics.checkNotNull(c0fhgLJLJJL);
            return c0fhgLJLJJL.LJJJJL();
        }

        public final void LJJJLZIJ() {
            if (this.o) {
                int i = 0;
                this.o = false;
                C392820FLp<LayoutNode> c392820FLpLJJIII = LayoutNodeLayoutDelegate.this.LIZ.LJJIII();
                int i2 = c392820FLpLJJIII.c;
                if (i2 > 0) {
                    LayoutNode[] layoutNodeArr = c392820FLpLJJIII.a;
                    do {
                        LookaheadPassDelegate lookaheadPassDelegate = layoutNodeArr[i].y.LJIILL;
                        Intrinsics.checkNotNull(lookaheadPassDelegate);
                        lookaheadPassDelegate.LJJJLZIJ();
                        i++;
                    } while (i < i2);
                }
            }
        }

        public final void LJJJZ() {
            C392820FLp<LayoutNode> c392820FLpLJJIII;
            int i;
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            if (layoutNodeLayoutDelegate.LJIILIIL > 0 && (i = (c392820FLpLJJIII = layoutNodeLayoutDelegate.LIZ.LJJIII()).c) > 0) {
                LayoutNode[] layoutNodeArr = c392820FLpLJJIII.a;
                int i2 = 0;
                do {
                    LayoutNode layoutNode = layoutNodeArr[i2];
                    LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = layoutNode.y;
                    if ((layoutNodeLayoutDelegate2.LJIIJJI || layoutNodeLayoutDelegate2.LJIIL) && !layoutNodeLayoutDelegate2.LJ) {
                        layoutNode.LJJJJIZL(false);
                    }
                    LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate2.LJIILL;
                    if (lookaheadPassDelegate != null) {
                        lookaheadPassDelegate.LJJJZ();
                    }
                    i2++;
                } while (i2 < i);
            }
        }

        public final void LJJLI() {
            LayoutNode.UsageByParent usageByParent;
            LayoutNode.LJJJJJ(LayoutNodeLayoutDelegate.this.LIZ, false, 3);
            LayoutNode layoutNodeLJJI = LayoutNodeLayoutDelegate.this.LIZ.LJJI();
            if (layoutNodeLJJI != null) {
                LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.LIZ;
                if (layoutNode.u == LayoutNode.UsageByParent.NotUsed) {
                    int i = C0FKD.LIZ[layoutNodeLJJI.y.LIZJ.ordinal()];
                    if (i != 2) {
                        if (i != 3) {
                            usageByParent = layoutNodeLJJI.u;
                        } else {
                            usageByParent = LayoutNode.UsageByParent.InLayoutBlock;
                        }
                    } else {
                        usageByParent = LayoutNode.UsageByParent.InMeasureBlock;
                    }
                    layoutNode.u = usageByParent;
                }
            }
        }

        public final void LJJJLL() {
            boolean z = this.o;
            this.o = true;
            if (!z) {
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
                if (layoutNodeLayoutDelegate.LJI) {
                    LayoutNode.LJJJJJ(layoutNodeLayoutDelegate.LIZ, true, 2);
                }
            }
            C392820FLp<LayoutNode> c392820FLpLJJIII = LayoutNodeLayoutDelegate.this.LIZ.LJJIII();
            int i = c392820FLpLJJIII.c;
            if (i > 0) {
                LayoutNode[] layoutNodeArr = c392820FLpLJJIII.a;
                int i2 = 0;
                do {
                    LayoutNode layoutNode = layoutNodeArr[i2];
                    if (layoutNode.LJJIFFI() != Integer.MAX_VALUE) {
                        LookaheadPassDelegate lookaheadPassDelegate = layoutNode.y.LJIILL;
                        Intrinsics.checkNotNull(lookaheadPassDelegate);
                        lookaheadPassDelegate.LJJJLL();
                        LayoutNode.LJJJJLI(layoutNode);
                    }
                    i2++;
                } while (i2 < i);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x003f  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LJJLIIIIJ() {
            /*
                r3 = this;
                r0 = 1
                r3.v = r0
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.this
                androidx.compose.ui.node.LayoutNode r0 = r0.LIZ
                androidx.compose.ui.node.LayoutNode r2 = r0.LJJI()
                boolean r0 = r3.o
                r1 = 0
                if (r0 != 0) goto L3f
                r3.LJJJLL()
                boolean r0 = r3.f
                if (r0 == 0) goto L3f
                if (r2 == 0) goto L42
                r2.LJJJJIZL(r1)
            L1c:
                boolean r0 = r3.f
                if (r0 != 0) goto L3b
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r2 = r2.y
                androidx.compose.ui.node.LayoutNode$LayoutState r1 = r2.LIZJ
                androidx.compose.ui.node.LayoutNode$LayoutState r0 = androidx.compose.ui.node.LayoutNode.LayoutState.LayingOut
                if (r1 == r0) goto L2c
                androidx.compose.ui.node.LayoutNode$LayoutState r0 = androidx.compose.ui.node.LayoutNode.LayoutState.LookaheadLayingOut
                if (r1 != r0) goto L3b
            L2c:
                int r1 = r3.h
                r0 = 2147483647(0x7fffffff, float:NaN)
                if (r1 != r0) goto L45
                int r0 = r2.LJIIIZ
                r3.h = r0
                int r0 = r0 + 1
                r2.LJIIIZ = r0
            L3b:
                r3.LJIJJ()
                return
            L3f:
                if (r2 == 0) goto L42
                goto L1c
            L42:
                r3.h = r1
                goto L3b
            L45:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "Place was called on a node which was placed already"
                r0.toString()
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate.LJJLIIIIJ():void");
        }

        @Override // X.C0FKF
        public final void LJIJJ() {
            C392820FLp<LayoutNode> c392820FLpLJJIII;
            int i;
            C0F43 c0f43;
            this.s = true;
            LJIIIIZZ();
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            if (layoutNodeLayoutDelegate.LJII && (i = (c392820FLpLJJIII = layoutNodeLayoutDelegate.LIZ.LJJIII()).c) > 0) {
                LayoutNode[] layoutNodeArr = c392820FLpLJJIII.a;
                int i2 = 0;
                do {
                    LayoutNode layoutNode = layoutNodeArr[i2];
                    if (layoutNode.y.LJI && layoutNode.LJIL() == LayoutNode.UsageByParent.InMeasureBlock) {
                        LookaheadPassDelegate lookaheadPassDelegate = layoutNode.y.LJIILL;
                        Intrinsics.checkNotNull(lookaheadPassDelegate);
                        LookaheadPassDelegate lookaheadPassDelegate2 = layoutNode.y.LJIILL;
                        if (lookaheadPassDelegate2 != null) {
                            c0f43 = lookaheadPassDelegate2.l;
                        } else {
                            c0f43 = null;
                        }
                        Intrinsics.checkNotNull(c0f43);
                        if (lookaheadPassDelegate.LJJLIIIJL(c0f43.LIZ)) {
                            LayoutNode.LJJJJJ(layoutNodeLayoutDelegate.LIZ, false, 3);
                        }
                    }
                    i2++;
                } while (i2 < i);
            }
            C0FHG c0fhg = LJJJJI().I;
            Intrinsics.checkNotNull(c0fhg);
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = LayoutNodeLayoutDelegate.this;
            if (layoutNodeLayoutDelegate2.LJIIIIZZ || (!c0fhg.g && layoutNodeLayoutDelegate2.LJII)) {
                layoutNodeLayoutDelegate2.LJII = false;
                LayoutNode.LayoutState layoutState = layoutNodeLayoutDelegate2.LIZJ;
                layoutNodeLayoutDelegate2.LIZJ = LayoutNode.LayoutState.LookaheadLayingOut;
                C0FK8 c0fk8LIZ = C0FBS.LIZ(layoutNodeLayoutDelegate2.LIZ);
                LayoutNodeLayoutDelegate.this.LIZLLL(false);
                OwnerSnapshotObserver snapshotObserver = c0fk8LIZ.getSnapshotObserver();
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate3 = LayoutNodeLayoutDelegate.this;
                LayoutNode layoutNode2 = layoutNodeLayoutDelegate3.LIZ;
                ALambdaS282S0300000_8 aLambdaS282S0300000_8 = new ALambdaS282S0300000_8(this, c0fhg, layoutNodeLayoutDelegate3, 2);
                snapshotObserver.getClass();
                if (layoutNode2.c != null) {
                    snapshotObserver.LIZIZ(layoutNode2, snapshotObserver.LJII, aLambdaS282S0300000_8);
                } else {
                    snapshotObserver.LIZIZ(layoutNode2, snapshotObserver.LJ, aLambdaS282S0300000_8);
                }
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate4 = LayoutNodeLayoutDelegate.this;
                layoutNodeLayoutDelegate4.LIZJ = layoutState;
                if (layoutNodeLayoutDelegate4.LJIIJJI && c0fhg.g) {
                    requestLayout();
                }
                LayoutNodeLayoutDelegate.this.LJIIIIZZ = false;
            }
            C0FHE c0fhe = this.p;
            if (c0fhe.LIZLLL) {
                c0fhe.LJ = true;
            }
            if (c0fhe.LIZIZ && c0fhe.LJFF()) {
                LJII();
            }
            this.s = false;
        }

        @Override // X.C0F4Z
        public final int LJ(int i) {
            LJJLI();
            C0FHG c0fhgLJLJJL = LayoutNodeLayoutDelegate.this.LIZ().LJLJJL();
            Intrinsics.checkNotNull(c0fhgLJLJJL);
            return c0fhgLJLJJL.LJ(i);
        }

        @Override // X.C0F4Z
        public final int LJIIIIZZ(int i) {
            LJJLI();
            C0FHG c0fhgLJLJJL = LayoutNodeLayoutDelegate.this.LIZ().LJLJJL();
            Intrinsics.checkNotNull(c0fhgLJLJJL);
            return c0fhgLJLJJL.LJIIIIZZ(i);
        }

        @Override // X.C0F4Z
        public final int LJIILJJIL(int i) {
            LJJLI();
            C0FHG c0fhgLJLJJL = LayoutNodeLayoutDelegate.this.LIZ().LJLJJL();
            Intrinsics.checkNotNull(c0fhgLJLJJL);
            return c0fhgLJLJJL.LJIILJJIL(i);
        }

        @Override // X.C0F4Z
        public final int LJIILL(int i) {
            LJJLI();
            C0FHG c0fhgLJLJJL = LayoutNodeLayoutDelegate.this.LIZ().LJLJJL();
            Intrinsics.checkNotNull(c0fhgLJLJJL);
            return c0fhgLJLJJL.LJIILL(i);
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [X.0FHE] */
        public LookaheadPassDelegate() {
            this.u = LayoutNodeLayoutDelegate.this.LJIILJJIL.p;
        }

        @Override // X.C0FKF
        public final void LJJIJL(Function1<? super C0FKF, Unit> function1) {
            C392820FLp<LayoutNode> c392820FLpLJJIII = LayoutNodeLayoutDelegate.this.LIZ.LJJIII();
            int i = c392820FLpLJJIII.c;
            if (i > 0) {
                LayoutNode[] layoutNodeArr = c392820FLpLJJIII.a;
                int i2 = 0;
                do {
                    LookaheadPassDelegate lookaheadPassDelegate = layoutNodeArr[i2].y.LJIILL;
                    Intrinsics.checkNotNull(lookaheadPassDelegate);
                    function1.invoke(lookaheadPassDelegate);
                    i2++;
                } while (i2 < i);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0026  */
        @Override // X.C0F3U
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final X.C0FCX LJJI(long r6) {
            /*
                r5 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.this
                androidx.compose.ui.node.LayoutNode r0 = r0.LIZ
                androidx.compose.ui.node.LayoutNode r0 = r0.LJJI()
                r3 = 0
                if (r0 == 0) goto L4a
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r0.y
                androidx.compose.ui.node.LayoutNode$LayoutState r2 = r0.LIZJ
            Lf:
                androidx.compose.ui.node.LayoutNode$LayoutState r0 = androidx.compose.ui.node.LayoutNode.LayoutState.LookaheadMeasuring
                r1 = 0
                if (r2 == r0) goto L26
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.this
                androidx.compose.ui.node.LayoutNode r0 = r0.LIZ
                androidx.compose.ui.node.LayoutNode r0 = r0.LJJI()
                if (r0 == 0) goto L22
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r0.y
                androidx.compose.ui.node.LayoutNode$LayoutState r3 = r0.LIZJ
            L22:
                androidx.compose.ui.node.LayoutNode$LayoutState r0 = androidx.compose.ui.node.LayoutNode.LayoutState.LookaheadLayingOut
                if (r3 != r0) goto L2a
            L26:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.this
                r0.LIZIZ = r1
            L2a:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.this
                androidx.compose.ui.node.LayoutNode r4 = r0.LIZ
                androidx.compose.ui.node.LayoutNode r3 = r4.LJJI()
                if (r3 == 0) goto L80
                androidx.compose.ui.node.LayoutNode$UsageByParent r1 = r5.i
                androidx.compose.ui.node.LayoutNode$UsageByParent r0 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
                r2 = 1
                if (r1 == r0) goto L4c
                boolean r0 = r4.w
                if (r0 != 0) goto L4c
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()"
                r0.toString()
                r1.<init>(r0)
                throw r1
            L4a:
                r2 = r3
                goto Lf
            L4c:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r3.y
                androidx.compose.ui.node.LayoutNode$LayoutState r0 = r0.LIZJ
                int[] r1 = X.C0FKD.LIZ
                int r0 = r0.ordinal()
                r1 = r1[r0]
                if (r1 == r2) goto L85
                r0 = 2
                if (r1 == r0) goto L85
                r0 = 3
                if (r1 == r0) goto L7d
                r0 = 4
                if (r1 == r0) goto L7d
                java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "Measurable could be only measured from the parent's measure or layout block. Parents state is "
                r1.append(r0)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r3.y
                androidx.compose.ui.node.LayoutNode$LayoutState r0 = r0.LIZJ
                r1.append(r0)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                r2.<init>(r0)
                throw r2
            L7d:
                androidx.compose.ui.node.LayoutNode$UsageByParent r0 = androidx.compose.ui.node.LayoutNode.UsageByParent.InLayoutBlock
                goto L87
            L80:
                androidx.compose.ui.node.LayoutNode$UsageByParent r0 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
                r5.i = r0
                goto L89
            L85:
                androidx.compose.ui.node.LayoutNode$UsageByParent r0 = androidx.compose.ui.node.LayoutNode.UsageByParent.InMeasureBlock
            L87:
                r5.i = r0
            L89:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.this
                androidx.compose.ui.node.LayoutNode r2 = r0.LIZ
                androidx.compose.ui.node.LayoutNode$UsageByParent r1 = r2.u
                androidx.compose.ui.node.LayoutNode$UsageByParent r0 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
                if (r1 != r0) goto L96
                r2.LJIIL()
            L96:
                r5.LJJLIIIJL(r6)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate.LJJI(long):X.0FCX");
        }

        public final boolean LJJLIIIJL(long j) {
            boolean z;
            long jLIZ;
            C0F43 c0f43;
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.LIZ;
            if (!layoutNode.E) {
                LayoutNode layoutNodeLJJI = layoutNode.LJJI();
                LayoutNode layoutNode2 = LayoutNodeLayoutDelegate.this.LIZ;
                if (layoutNode2.w || (layoutNodeLJJI != null && layoutNodeLJJI.w)) {
                    z = true;
                } else {
                    z = false;
                }
                layoutNode2.w = z;
                if (!layoutNode2.y.LJI && (c0f43 = this.l) != null && C0F43.LIZIZ(c0f43.LIZ, j)) {
                    LayoutNode layoutNode3 = LayoutNodeLayoutDelegate.this.LIZ;
                    C0FK8 c0fk8 = layoutNode3.i;
                    if (c0fk8 != null) {
                        c0fk8.LJIIIIZZ(layoutNode3, true);
                    }
                    LayoutNodeLayoutDelegate.this.LIZ.LJJJJZ();
                    return false;
                }
                this.l = new C0F43(j);
                LJJJJZI(j);
                this.p.LJFF = false;
                LJJIJL(AFLambdaS360S0000000_8.get$arr$(69));
                if (this.k) {
                    jLIZ = this.c;
                } else {
                    jLIZ = C386400Eyh.LIZ(Integer.MIN_VALUE, Integer.MIN_VALUE);
                }
                this.k = true;
                C0FHG c0fhgLJLJJL = LayoutNodeLayoutDelegate.this.LIZ().LJLJJL();
                if (c0fhgLJLJJL != null) {
                    LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
                    layoutNodeLayoutDelegate.getClass();
                    layoutNodeLayoutDelegate.LIZJ = LayoutNode.LayoutState.LookaheadMeasuring;
                    layoutNodeLayoutDelegate.LJI = false;
                    OwnerSnapshotObserver snapshotObserver = C0FBS.LIZ(layoutNodeLayoutDelegate.LIZ).getSnapshotObserver();
                    LayoutNode layoutNode4 = layoutNodeLayoutDelegate.LIZ;
                    ALambdaS71S0100100_8 aLambdaS71S0100100_8 = new ALambdaS71S0100100_8(layoutNodeLayoutDelegate, j, 0);
                    snapshotObserver.getClass();
                    if (layoutNode4.c != null) {
                        snapshotObserver.LIZIZ(layoutNode4, snapshotObserver.LIZIZ, aLambdaS71S0100100_8);
                    } else {
                        snapshotObserver.LIZIZ(layoutNode4, snapshotObserver.LIZJ, aLambdaS71S0100100_8);
                    }
                    layoutNodeLayoutDelegate.LJII = true;
                    layoutNodeLayoutDelegate.LJIIIIZZ = true;
                    if (C0FKT.LIZ(layoutNodeLayoutDelegate.LIZ)) {
                        layoutNodeLayoutDelegate.LJ = true;
                        layoutNodeLayoutDelegate.LJFF = true;
                    } else {
                        layoutNodeLayoutDelegate.LIZLLL = true;
                    }
                    layoutNodeLayoutDelegate.LIZJ = LayoutNode.LayoutState.Idle;
                    LJJJJZ(C386400Eyh.LIZ(c0fhgLJLJJL.a, c0fhgLJLJJL.b));
                    if (((int) (jLIZ >> 32)) != c0fhgLJLJJL.a || C0F47.LIZIZ(jLIZ) != c0fhgLJLJJL.b) {
                        return true;
                    }
                    return false;
                }
                "Lookahead result from lookaheadRemeasure cannot be null".toString();
                throw new IllegalStateException("Lookahead result from lookaheadRemeasure cannot be null");
            }
            "measure is called on a deactivated node".toString();
            throw new IllegalArgumentException("measure is called on a deactivated node");
        }

        @Override // X.C0FCX
        public final void LJJJJLL(long j, float f, Function1<? super InterfaceC389360F8h, Unit> function1) {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            if (!layoutNodeLayoutDelegate.LIZ.E) {
                layoutNodeLayoutDelegate.LIZJ = LayoutNode.LayoutState.LookaheadLayingOut;
                this.j = true;
                this.v = false;
                if (!C387380F0r.LIZIZ(j, this.f5072m)) {
                    LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = LayoutNodeLayoutDelegate.this;
                    if (layoutNodeLayoutDelegate2.LJIIL || layoutNodeLayoutDelegate2.LJIIJJI) {
                        layoutNodeLayoutDelegate2.LJII = true;
                    }
                    LJJJZ();
                }
                C0FK8 c0fk8LIZ = C0FBS.LIZ(LayoutNodeLayoutDelegate.this.LIZ);
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate3 = LayoutNodeLayoutDelegate.this;
                if (!layoutNodeLayoutDelegate3.LJII && this.o) {
                    C0FHG c0fhgLJLJJL = layoutNodeLayoutDelegate3.LIZ().LJLJJL();
                    Intrinsics.checkNotNull(c0fhgLJLJJL);
                    long j2 = c0fhgLJLJJL.e;
                    c0fhgLJLJJL.LJL(C371070EZy.LIZ(((int) (j >> 32)) + ((int) (j2 >> 32)), C387380F0r.LIZJ(j) + C387380F0r.LIZJ(j2)));
                    LJJLIIIIJ();
                } else {
                    layoutNodeLayoutDelegate3.LIZJ(false);
                    this.p.LJI = false;
                    OwnerSnapshotObserver snapshotObserver = c0fk8LIZ.getSnapshotObserver();
                    LayoutNodeLayoutDelegate layoutNodeLayoutDelegate4 = LayoutNodeLayoutDelegate.this;
                    LayoutNode layoutNode = layoutNodeLayoutDelegate4.LIZ;
                    ALambdaS54S0200100_8 aLambdaS54S0200100_8 = new ALambdaS54S0200100_8(layoutNodeLayoutDelegate4, c0fk8LIZ, j, 0);
                    snapshotObserver.getClass();
                    if (layoutNode.c != null) {
                        snapshotObserver.LIZIZ(layoutNode, snapshotObserver.LJI, aLambdaS54S0200100_8);
                    } else {
                        snapshotObserver.LIZIZ(layoutNode, snapshotObserver.LJFF, aLambdaS54S0200100_8);
                    }
                }
                this.f5072m = j;
                this.n = function1;
                LayoutNodeLayoutDelegate.this.LIZJ = LayoutNode.LayoutState.Idle;
                return;
            }
            "place is called on a deactivated node".toString();
            throw new IllegalArgumentException("place is called on a deactivated node");
        }
    }

    public final class MeasurePassDelegate extends C0FCX implements C0F3U, C0FKF {
        public long A;
        public float B;
        public final Function0<Unit> C;
        public boolean f;
        public boolean i;
        public boolean j;
        public long l;

        /* renamed from: m, reason: collision with root package name */
        public Function1<? super InterfaceC389360F8h, Unit> f5074m;
        public float n;
        public boolean o;
        public Object p;
        public boolean q;
        public boolean r;
        public final C0FHF s;

        /* renamed from: t, reason: collision with root package name */
        public final C392820FLp<MeasurePassDelegate> f5075t;
        public boolean u;
        public boolean v;
        public final Function0<Unit> w;
        public float x;
        public boolean y;
        public Function1<? super InterfaceC389360F8h, Unit> z;
        public int g = UserPublishActiveness.INVALID_VALUE;
        public int h = UserPublishActiveness.INVALID_VALUE;
        public LayoutNode.UsageByParent k = LayoutNode.UsageByParent.NotUsed;

        @Override // X.C0FKF
        public final AlignmentLines LIZLLL() {
            return this.s;
        }

        @Override // X.C0FKF
        public final boolean LJIJJLI() {
            return this.q;
        }

        @Override // X.C0FCX, X.C0F4Z
        public final Object LJJJ() {
            return this.p;
        }

        @Override // X.C0FKF
        public final void LJJIIZ() {
            LayoutNode.LJJJJL(LayoutNodeLayoutDelegate.this.LIZ, false, 3);
        }

        @Override // X.C0FKF
        public final C392230FJi LJJJJI() {
            return LayoutNodeLayoutDelegate.this.LIZ.x.LIZIZ;
        }

        @Override // X.C0FCX
        public final int LJJJJJL() {
            return LayoutNodeLayoutDelegate.this.LIZ().LJJJJJL();
        }

        @Override // X.C0FCX
        public final int LJJJJL() {
            return LayoutNodeLayoutDelegate.this.LIZ().LJJJJL();
        }

        @Override // X.C0FKF
        public final void requestLayout() {
            LayoutNodeLayoutDelegate.this.LIZ.LJJJJJL(false);
        }

        @Override // X.C0FKF
        public final C0FKF LJJIJIIJI() {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate;
            LayoutNode layoutNodeLJJI = LayoutNodeLayoutDelegate.this.LIZ.LJJI();
            if (layoutNodeLJJI != null && (layoutNodeLayoutDelegate = layoutNodeLJJI.y) != null) {
                return layoutNodeLayoutDelegate.LJIILJJIL;
            }
            return null;
        }

        public final void LJJJZ() {
            if (this.q) {
                int i = 0;
                this.q = false;
                C392820FLp<LayoutNode> c392820FLpLJJIII = LayoutNodeLayoutDelegate.this.LIZ.LJJIII();
                int i2 = c392820FLpLJJIII.c;
                if (i2 > 0) {
                    LayoutNode[] layoutNodeArr = c392820FLpLJJIII.a;
                    do {
                        layoutNodeArr[i].y.LJIILJJIL.LJJJZ();
                        i++;
                    } while (i < i2);
                }
            }
        }

        public final void LJJLI() {
            C392820FLp<LayoutNode> c392820FLpLJJIII;
            int i;
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            if (layoutNodeLayoutDelegate.LJIILIIL > 0 && (i = (c392820FLpLJJIII = layoutNodeLayoutDelegate.LIZ.LJJIII()).c) > 0) {
                LayoutNode[] layoutNodeArr = c392820FLpLJJIII.a;
                int i2 = 0;
                do {
                    LayoutNode layoutNode = layoutNodeArr[i2];
                    LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = layoutNode.y;
                    if ((layoutNodeLayoutDelegate2.LJIIJJI || layoutNodeLayoutDelegate2.LJIIL) && !layoutNodeLayoutDelegate2.LJ) {
                        layoutNode.LJJJJJL(false);
                    }
                    layoutNodeLayoutDelegate2.LJIILJJIL.LJJLI();
                    i2++;
                } while (i2 < i);
            }
        }

        public final void LJJLIIIIJ() {
            LayoutNode.UsageByParent usageByParent;
            LayoutNode.LJJJJL(LayoutNodeLayoutDelegate.this.LIZ, false, 3);
            LayoutNode layoutNodeLJJI = LayoutNodeLayoutDelegate.this.LIZ.LJJI();
            if (layoutNodeLJJI != null) {
                LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.LIZ;
                if (layoutNode.u == LayoutNode.UsageByParent.NotUsed) {
                    int i = C0FKE.LIZ[layoutNodeLJJI.y.LIZJ.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            usageByParent = layoutNodeLJJI.u;
                        } else {
                            usageByParent = LayoutNode.UsageByParent.InLayoutBlock;
                        }
                    } else {
                        usageByParent = LayoutNode.UsageByParent.InMeasureBlock;
                    }
                    layoutNode.u = usageByParent;
                }
            }
        }

        public final List<MeasurePassDelegate> LJJJLL() {
            LayoutNodeLayoutDelegate.this.LIZ.LJJJLIIL();
            if (!this.u) {
                return this.f5075t.LJ();
            }
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.LIZ;
            C392820FLp<MeasurePassDelegate> c392820FLp = this.f5075t;
            C392820FLp<LayoutNode> c392820FLpLJJIII = layoutNode.LJJIII();
            int i = c392820FLpLJJIII.c;
            if (i > 0) {
                LayoutNode[] layoutNodeArr = c392820FLpLJJIII.a;
                int i2 = 0;
                do {
                    LayoutNode layoutNode2 = layoutNodeArr[i2];
                    if (c392820FLp.c <= i2) {
                        c392820FLp.LIZIZ(layoutNode2.y.LJIILJJIL);
                    } else {
                        c392820FLp.LJIILJJIL(i2, layoutNode2.y.LJIILJJIL);
                    }
                    i2++;
                } while (i2 < i);
            }
            c392820FLp.LJIILIIL(layoutNode.LJIJI().size(), c392820FLp.c);
            this.u = false;
            return this.f5075t.LJ();
        }

        public final void LJJJLZIJ() {
            boolean z = this.q;
            this.q = true;
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.LIZ;
            if (!z) {
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.y;
                if (layoutNodeLayoutDelegate.LIZLLL) {
                    LayoutNode.LJJJJL(layoutNode, true, 2);
                } else if (layoutNodeLayoutDelegate.LJI) {
                    LayoutNode.LJJJJJ(layoutNode, true, 2);
                }
            }
            C0FK5 c0fk5 = layoutNode.x;
            NodeCoordinator nodeCoordinator = c0fk5.LIZIZ.j;
            for (NodeCoordinator nodeCoordinator2 = c0fk5.LIZJ; !Intrinsics.areEqual(nodeCoordinator2, nodeCoordinator) && nodeCoordinator2 != null; nodeCoordinator2 = nodeCoordinator2.j) {
                if (nodeCoordinator2.z) {
                    nodeCoordinator2.LJZ();
                }
            }
            C392820FLp<LayoutNode> c392820FLpLJJIII = layoutNode.LJJIII();
            int i = c392820FLpLJJIII.c;
            if (i > 0) {
                LayoutNode[] layoutNodeArr = c392820FLpLJJIII.a;
                int i2 = 0;
                do {
                    LayoutNode layoutNode2 = layoutNodeArr[i2];
                    if (layoutNode2.LJJIFFI() != Integer.MAX_VALUE) {
                        layoutNode2.y.LJIILJJIL.LJJJLZIJ();
                        LayoutNode.LJJJJLI(layoutNode2);
                    }
                    i2++;
                } while (i2 < i);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x006d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LJJLIIIJL() {
            /*
                r5 = this;
                r0 = 1
                r5.y = r0
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.this
                androidx.compose.ui.node.LayoutNode r0 = r0.LIZ
                androidx.compose.ui.node.LayoutNode r4 = r0.LJJI()
                X.0FJi r0 = r5.LJJJJI()
                float r3 = r0.u
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.this
                androidx.compose.ui.node.LayoutNode r0 = r0.LIZ
                X.0FK5 r0 = r0.x
                androidx.compose.ui.node.NodeCoordinator r2 = r0.LIZJ
                X.0FJi r1 = r0.LIZIZ
            L1b:
                if (r2 == r1) goto L28
                java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
                float r0 = r2.u
                float r3 = r3 + r0
                androidx.compose.ui.node.NodeCoordinator r2 = r2.j
                goto L1b
            L28:
                float r0 = r5.x
                int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                r1 = 0
                if (r0 == 0) goto L39
                r5.x = r3
                if (r4 == 0) goto L39
                r4.LJJJI()
                r4.LJJIIZ()
            L39:
                boolean r0 = r5.q
                if (r0 != 0) goto L6d
                if (r4 == 0) goto L42
                r4.LJJIIZ()
            L42:
                r5.LJJJLZIJ()
                boolean r0 = r5.f
                if (r0 == 0) goto L6d
                if (r4 == 0) goto L70
                r4.LJJJJJL(r1)
            L4e:
                boolean r0 = r5.f
                if (r0 != 0) goto L69
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r2 = r4.y
                androidx.compose.ui.node.LayoutNode$LayoutState r1 = r2.LIZJ
                androidx.compose.ui.node.LayoutNode$LayoutState r0 = androidx.compose.ui.node.LayoutNode.LayoutState.LayingOut
                if (r1 != r0) goto L69
                int r1 = r5.h
                r0 = 2147483647(0x7fffffff, float:NaN)
                if (r1 != r0) goto L73
                int r0 = r2.LJIIJ
                r5.h = r0
                int r0 = r0 + 1
                r2.LJIIJ = r0
            L69:
                r5.LJIJJ()
                return
            L6d:
                if (r4 == 0) goto L70
                goto L4e
            L70:
                r5.h = r1
                goto L69
            L73:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "Place was called on a node which was placed already"
                r0.toString()
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate.LJJLIIIJL():void");
        }

        @Override // X.C0FKF
        public final void LJIJJ() {
            C392820FLp<LayoutNode> c392820FLpLJJIII;
            int i;
            this.v = true;
            LJIIIIZZ();
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            if (layoutNodeLayoutDelegate.LJ && (i = (c392820FLpLJJIII = layoutNodeLayoutDelegate.LIZ.LJJIII()).c) > 0) {
                LayoutNode[] layoutNodeArr = c392820FLpLJJIII.a;
                int i2 = 0;
                do {
                    LayoutNode layoutNode = layoutNodeArr[i2];
                    LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = layoutNode.y;
                    if (layoutNodeLayoutDelegate2.LIZLLL) {
                        MeasurePassDelegate measurePassDelegate = layoutNodeLayoutDelegate2.LJIILJJIL;
                        if (measurePassDelegate.k == LayoutNode.UsageByParent.InMeasureBlock && measurePassDelegate.i) {
                            C0F43 c0f43 = new C0F43(measurePassDelegate.d);
                            if (layoutNode.u == LayoutNode.UsageByParent.NotUsed) {
                                layoutNode.LJIIL();
                            }
                            if (layoutNode.y.LJIILJJIL.LJJLJ(c0f43.LIZ)) {
                                LayoutNode.LJJJJL(layoutNodeLayoutDelegate.LIZ, false, 3);
                            }
                        }
                    }
                    i2++;
                } while (i2 < i);
            }
            if (LayoutNodeLayoutDelegate.this.LJFF || (!LJJJJI().g && LayoutNodeLayoutDelegate.this.LJ)) {
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate3 = LayoutNodeLayoutDelegate.this;
                layoutNodeLayoutDelegate3.LJ = false;
                LayoutNode.LayoutState layoutState = layoutNodeLayoutDelegate3.LIZJ;
                layoutNodeLayoutDelegate3.LIZJ = LayoutNode.LayoutState.LayingOut;
                layoutNodeLayoutDelegate3.LIZLLL(false);
                LayoutNode layoutNode2 = LayoutNodeLayoutDelegate.this.LIZ;
                OwnerSnapshotObserver snapshotObserver = C0FBS.LIZ(layoutNode2).getSnapshotObserver();
                snapshotObserver.LIZIZ(layoutNode2, snapshotObserver.LJ, this.w);
                LayoutNodeLayoutDelegate.this.LIZJ = layoutState;
                if (LJJJJI().g && LayoutNodeLayoutDelegate.this.LJIIJJI) {
                    requestLayout();
                }
                LayoutNodeLayoutDelegate.this.LJFF = false;
            }
            C0FHF c0fhf = this.s;
            if (c0fhf.LIZLLL) {
                c0fhf.LJ = true;
            }
            if (c0fhf.LIZIZ && c0fhf.LJFF()) {
                LJII();
            }
            this.v = false;
        }

        @Override // X.C0F4Z
        public final int LJ(int i) {
            LJJLIIIIJ();
            return LayoutNodeLayoutDelegate.this.LIZ().LJ(i);
        }

        @Override // X.C0F4Z
        public final int LJIIIIZZ(int i) {
            LJJLIIIIJ();
            return LayoutNodeLayoutDelegate.this.LIZ().LJIIIIZZ(i);
        }

        @Override // X.C0F4Z
        public final int LJIILJJIL(int i) {
            LJJLIIIIJ();
            return LayoutNodeLayoutDelegate.this.LIZ().LJIILJJIL(i);
        }

        @Override // X.C0F4Z
        public final int LJIILL(int i) {
            LJJLIIIIJ();
            return LayoutNodeLayoutDelegate.this.LIZ().LJIILL(i);
        }

        @Override // X.C0FKF
        public final void LJJIJL(Function1<? super C0FKF, Unit> function1) {
            C392820FLp<LayoutNode> c392820FLpLJJIII = LayoutNodeLayoutDelegate.this.LIZ.LJJIII();
            int i = c392820FLpLJJIII.c;
            if (i > 0) {
                LayoutNode[] layoutNodeArr = c392820FLpLJJIII.a;
                int i2 = 0;
                do {
                    function1.invoke(layoutNodeArr[i2].y.LJIILJJIL);
                    i2++;
                } while (i2 < i);
            }
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [X.0FHF] */
        public MeasurePassDelegate() {
            long j = C387380F0r.LIZIZ;
            this.l = j;
            this.o = true;
            this.s = new AlignmentLines(this) { // from class: X.0FHF
                @Override // androidx.compose.ui.node.AlignmentLines
                public final Map<C0EZT, Integer> LIZJ(NodeCoordinator nodeCoordinator) {
                    return nodeCoordinator.LJJLIIIIJ().LIZLLL();
                }

                @Override // androidx.compose.ui.node.AlignmentLines
                public final long LIZIZ(NodeCoordinator nodeCoordinator, long j2) {
                    return nodeCoordinator.LLI(j2);
                }

                @Override // androidx.compose.ui.node.AlignmentLines
                public final int LIZLLL(NodeCoordinator nodeCoordinator, C0EZT c0ezt) {
                    return nodeCoordinator.LJJJLZIJ(c0ezt);
                }
            };
            this.f5075t = new C392820FLp<>(new MeasurePassDelegate[16]);
            this.u = true;
            this.w = new ALambdaS839S0100000_8(this, 49);
            this.A = j;
            this.C = new ALambdaS533S0200000_8(LayoutNodeLayoutDelegate.this, this, 10);
        }

        @Override // X.C0F3U
        public final C0FCX LJJI(long j) {
            LayoutNode.UsageByParent usageByParent;
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.LIZ;
            LayoutNode.UsageByParent usageByParent2 = layoutNode.u;
            LayoutNode.UsageByParent usageByParent3 = LayoutNode.UsageByParent.NotUsed;
            if (usageByParent2 == usageByParent3) {
                layoutNode.LJIIL();
            }
            if (C0FKT.LIZ(LayoutNodeLayoutDelegate.this.LIZ)) {
                LookaheadPassDelegate lookaheadPassDelegate = LayoutNodeLayoutDelegate.this.LJIILL;
                Intrinsics.checkNotNull(lookaheadPassDelegate);
                lookaheadPassDelegate.i = usageByParent3;
                lookaheadPassDelegate.LJJI(j);
            }
            LayoutNode layoutNode2 = LayoutNodeLayoutDelegate.this.LIZ;
            LayoutNode layoutNodeLJJI = layoutNode2.LJJI();
            if (layoutNodeLJJI != null) {
                if (this.k != usageByParent3 && !layoutNode2.w) {
                    "measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()".toString();
                    throw new IllegalStateException("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
                }
                int i = C0FKE.LIZ[layoutNodeLJJI.y.LIZJ.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        usageByParent = LayoutNode.UsageByParent.InLayoutBlock;
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Measurable could be only measured from the parent's measure or layout block. Parents state is ");
                        sb.append(layoutNodeLJJI.y.LIZJ);
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }
                } else {
                    usageByParent = LayoutNode.UsageByParent.InMeasureBlock;
                }
                this.k = usageByParent;
            } else {
                this.k = usageByParent3;
            }
            LJJLJ(j);
            return this;
        }

        public final boolean LJJLJ(long j) {
            boolean z;
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.LIZ;
            boolean z2 = true;
            if (!layoutNode.E) {
                C0FK8 c0fk8LIZ = C0FBS.LIZ(layoutNode);
                LayoutNode layoutNodeLJJI = LayoutNodeLayoutDelegate.this.LIZ.LJJI();
                LayoutNode layoutNode2 = LayoutNodeLayoutDelegate.this.LIZ;
                if (layoutNode2.w || (layoutNodeLJJI != null && layoutNodeLJJI.w)) {
                    z = true;
                } else {
                    z = false;
                }
                layoutNode2.w = z;
                if (!layoutNode2.y.LIZLLL && C0F43.LIZIZ(this.d, j)) {
                    c0fk8LIZ.LJIIIIZZ(LayoutNodeLayoutDelegate.this.LIZ, false);
                    LayoutNodeLayoutDelegate.this.LIZ.LJJJJZ();
                    return false;
                }
                this.s.LJFF = false;
                LJJIJL(AFLambdaS360S0000000_8.get$arr$(72));
                this.i = true;
                long j2 = LayoutNodeLayoutDelegate.this.LIZ().c;
                LJJJJZI(j);
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
                LayoutNode.LayoutState layoutState = layoutNodeLayoutDelegate.LIZJ;
                LayoutNode.LayoutState layoutState2 = LayoutNode.LayoutState.Idle;
                if (layoutState == layoutState2) {
                    LayoutNode.LayoutState layoutState3 = LayoutNode.LayoutState.Measuring;
                    layoutNodeLayoutDelegate.LIZJ = layoutState3;
                    layoutNodeLayoutDelegate.LIZLLL = false;
                    layoutNodeLayoutDelegate.LJIILLIIL = j;
                    OwnerSnapshotObserver snapshotObserver = C0FBS.LIZ(layoutNodeLayoutDelegate.LIZ).getSnapshotObserver();
                    snapshotObserver.LIZIZ(layoutNodeLayoutDelegate.LIZ, snapshotObserver.LIZJ, layoutNodeLayoutDelegate.LJIIZILJ);
                    if (layoutNodeLayoutDelegate.LIZJ == layoutState3) {
                        layoutNodeLayoutDelegate.LJ = true;
                        layoutNodeLayoutDelegate.LJFF = true;
                        layoutNodeLayoutDelegate.LIZJ = layoutState2;
                    }
                    if (C0F47.LIZ(LayoutNodeLayoutDelegate.this.LIZ().c, j2) && LayoutNodeLayoutDelegate.this.LIZ().a == this.a && LayoutNodeLayoutDelegate.this.LIZ().b == this.b) {
                        z2 = false;
                    }
                    LJJJJZ(C386400Eyh.LIZ(LayoutNodeLayoutDelegate.this.LIZ().a, LayoutNodeLayoutDelegate.this.LIZ().b));
                    return z2;
                }
                "layout state is not idle before measure starts".toString();
                throw new IllegalStateException("layout state is not idle before measure starts");
            }
            "measure is called on a deactivated node".toString();
            throw new IllegalArgumentException("measure is called on a deactivated node");
        }

        @Override // X.C0FCX
        public final void LJJJJLL(long j, float f, Function1<? super InterfaceC389360F8h, Unit> function1) {
            C0F45 placementScope;
            this.r = true;
            if (!C387380F0r.LIZIZ(j, this.l)) {
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
                if (layoutNodeLayoutDelegate.LJIIL || layoutNodeLayoutDelegate.LJIIJJI) {
                    layoutNodeLayoutDelegate.LJ = true;
                }
                LJJLI();
            }
            if (C0FKT.LIZ(LayoutNodeLayoutDelegate.this.LIZ)) {
                NodeCoordinator nodeCoordinator = LayoutNodeLayoutDelegate.this.LIZ().k;
                if (nodeCoordinator == null || (placementScope = nodeCoordinator.h) == null) {
                    placementScope = C0FBS.LIZ(LayoutNodeLayoutDelegate.this.LIZ).getPlacementScope();
                }
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = LayoutNodeLayoutDelegate.this;
                LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate2.LJIILL;
                Intrinsics.checkNotNull(lookaheadPassDelegate);
                LayoutNode layoutNodeLJJI = layoutNodeLayoutDelegate2.LIZ.LJJI();
                if (layoutNodeLJJI != null) {
                    layoutNodeLJJI.y.LJIIIZ = 0;
                }
                lookaheadPassDelegate.h = UserPublishActiveness.INVALID_VALUE;
                int iLIZJ = C387380F0r.LIZJ(j);
                placementScope.getClass();
                C0F45.LIZJ(lookaheadPassDelegate, (int) (j >> 32), iLIZJ, 0.0f);
            }
            LookaheadPassDelegate lookaheadPassDelegate2 = LayoutNodeLayoutDelegate.this.LJIILL;
            if (lookaheadPassDelegate2 != null && !lookaheadPassDelegate2.j) {
                "Error: Placement happened before lookahead.".toString();
                throw new IllegalArgumentException("Error: Placement happened before lookahead.");
            }
            LJJLIIIJLLLLLLLZ(j, f, function1);
        }

        public final void LJJLIIIJLLLLLLLZ(long j, float f, Function1<? super InterfaceC389360F8h, Unit> function1) {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            LayoutNode layoutNode = layoutNodeLayoutDelegate.LIZ;
            if (!layoutNode.E) {
                layoutNodeLayoutDelegate.LIZJ = LayoutNode.LayoutState.LayingOut;
                this.l = j;
                this.n = f;
                this.f5074m = function1;
                this.j = true;
                this.y = false;
                C0FK8 c0fk8LIZ = C0FBS.LIZ(layoutNode);
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = LayoutNodeLayoutDelegate.this;
                if (!layoutNodeLayoutDelegate2.LJ && this.q) {
                    NodeCoordinator nodeCoordinatorLIZ = layoutNodeLayoutDelegate2.LIZ();
                    long j2 = nodeCoordinatorLIZ.e;
                    nodeCoordinatorLIZ.LLFF(C371070EZy.LIZ(((int) (j >> 32)) + ((int) (j2 >> 32)), C387380F0r.LIZJ(j) + C387380F0r.LIZJ(j2)), f, function1);
                    LJJLIIIJL();
                } else {
                    this.s.LJI = false;
                    layoutNodeLayoutDelegate2.LIZJ(false);
                    this.z = function1;
                    this.A = j;
                    this.B = f;
                    OwnerSnapshotObserver snapshotObserver = c0fk8LIZ.getSnapshotObserver();
                    snapshotObserver.LIZIZ(LayoutNodeLayoutDelegate.this.LIZ, snapshotObserver.LJFF, this.C);
                    this.z = null;
                }
                LayoutNodeLayoutDelegate.this.LIZJ = LayoutNode.LayoutState.Idle;
                return;
            }
            "place is called on a deactivated node".toString();
            throw new IllegalArgumentException("place is called on a deactivated node");
        }
    }

    public final NodeCoordinator LIZ() {
        return this.LIZ.x.LIZJ;
    }

    public final void LJ() {
        boolean z;
        LayoutNode layoutNodeLJJI;
        MeasurePassDelegate measurePassDelegate = this.LJIILJJIL;
        if ((measurePassDelegate.p == null && LayoutNodeLayoutDelegate.this.LIZ().LJJJ() == null) || !measurePassDelegate.o) {
            z = false;
        } else {
            measurePassDelegate.o = false;
            measurePassDelegate.p = LayoutNodeLayoutDelegate.this.LIZ().LJJJ();
            z = true;
        }
        if (z && (layoutNodeLJJI = this.LIZ.LJJI()) != null) {
            LayoutNode.LJJJJL(layoutNodeLJJI, false, 3);
        }
        LookaheadPassDelegate lookaheadPassDelegate = this.LJIILL;
        if (lookaheadPassDelegate != null) {
            if (lookaheadPassDelegate.u == null) {
                C0FHG c0fhgLJLJJL = LayoutNodeLayoutDelegate.this.LIZ().LJLJJL();
                Intrinsics.checkNotNull(c0fhgLJLJJL);
                if (c0fhgLJLJJL.LJJJ() == null) {
                    return;
                }
            }
            if (!lookaheadPassDelegate.f5073t) {
                return;
            }
            lookaheadPassDelegate.f5073t = false;
            C0FHG c0fhgLJLJJL2 = LayoutNodeLayoutDelegate.this.LIZ().LJLJJL();
            Intrinsics.checkNotNull(c0fhgLJLJJL2);
            lookaheadPassDelegate.u = c0fhgLJLJJL2.LJJJ();
            if (C0FKT.LIZ(this.LIZ)) {
                LayoutNode layoutNodeLJJI2 = this.LIZ.LJJI();
                if (layoutNodeLJJI2 == null) {
                    return;
                }
                LayoutNode.LJJJJL(layoutNodeLJJI2, false, 3);
                return;
            }
            LayoutNode layoutNodeLJJI3 = this.LIZ.LJJI();
            if (layoutNodeLJJI3 == null) {
                return;
            }
            LayoutNode.LJJJJJ(layoutNodeLJJI3, false, 3);
        }
    }

    public final void LIZJ(boolean z) {
        if (this.LJIIL != z) {
            this.LJIIL = z;
            if (z) {
                if (!this.LJIIJJI) {
                    LIZIZ(this.LJIILIIL + 1);
                }
            } else {
                if (this.LJIIJJI) {
                    return;
                }
                LIZIZ(this.LJIILIIL - 1);
            }
        }
    }

    public final void LIZLLL(boolean z) {
        if (this.LJIIJJI != z) {
            this.LJIIJJI = z;
            if (z) {
                if (!this.LJIIL) {
                    LIZIZ(this.LJIILIIL + 1);
                }
            } else {
                if (this.LJIIL) {
                    return;
                }
                LIZIZ(this.LJIILIIL - 1);
            }
        }
    }

    public LayoutNodeLayoutDelegate(LayoutNode layoutNode) {
        this.LIZ = layoutNode;
    }

    public final void LIZIZ(int i) {
        boolean z;
        LayoutNode layoutNodeLJJI;
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate;
        int i2 = this.LJIILIIL;
        this.LJIILIIL = i;
        boolean z2 = false;
        if (i2 == 0) {
            z = true;
        } else {
            z = false;
        }
        if (i == 0) {
            z2 = true;
        }
        if (z != z2 && (layoutNodeLJJI = this.LIZ.LJJI()) != null && (layoutNodeLayoutDelegate = layoutNodeLJJI.y) != null) {
            if (i == 0) {
                layoutNodeLayoutDelegate.LIZIZ(layoutNodeLayoutDelegate.LJIILIIL - 1);
            } else {
                layoutNodeLayoutDelegate.LIZIZ(layoutNodeLayoutDelegate.LJIILIIL + 1);
            }
        }
    }
}
