package androidx.compose.ui.node;

import X.C0EUX;
import X.C0EUY;
import X.C0EX3;
import X.C0EYM;
import X.C0EZT;
import X.C0F3U;
import X.C0F40;
import X.C0F47;
import X.C0F5Q;
import X.C0F73;
import X.C0FBS;
import X.C0FH0;
import X.C0FHG;
import X.C0FHH;
import X.C0FK2;
import X.C0FK3;
import X.C0FK5;
import X.C0FK7;
import X.C0FK8;
import X.C0FKA;
import X.C369590EUg;
import X.C370530EXw;
import X.C373560Edz;
import X.C386400Eyh;
import X.C386410Eyi;
import X.C387000Ezf;
import X.C387380F0r;
import X.C389970FAq;
import X.C392270FJm;
import X.C392280FJn;
import X.C392330FJs;
import X.C392350FJu;
import X.C392370FJw;
import X.C392380FJx;
import X.C392820FLp;
import X.InterfaceC371120Ea3;
import X.InterfaceC372210Ebo;
import X.InterfaceC372460EcD;
import X.InterfaceC387300F0j;
import X.InterfaceC389360F8h;
import X.InterfaceC390010FAu;
import X.InterfaceC390440FCl;
import X.InterfaceC392260FJl;
import X.InterfaceC392340FJt;
import X.InterfaceC392390FJy;
import X.InterfaceC392770FLk;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.unit.LayoutDirection;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS0S0420101_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes54.dex */
public abstract class NodeCoordinator extends C0FH0 implements C0F3U, InterfaceC372210Ebo, InterfaceC392770FLk {
    public static final Function1<NodeCoordinator, Unit> B = AFLambdaS360S0000000_8.get$arr$(74);
    public static final Function1<NodeCoordinator, Unit> C = AFLambdaS360S0000000_8.get$arr$(73);
    public static final C392330FJs D = new C392330FJs();
    public static final C392350FJu E = new C392350FJu();
    public static final C373560Edz F;
    public static final C392370FJw G;
    public InterfaceC392340FJt A;
    public final LayoutNode i;
    public NodeCoordinator j;
    public NodeCoordinator k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5076m;
    public Function1<? super InterfaceC389360F8h, Unit> n;
    public InterfaceC371120Ea3 o;
    public LayoutDirection p;
    public InterfaceC387300F0j r;
    public Map<C0EZT, Integer> s;
    public float u;
    public C369590EUg v;
    public C392350FJu w;
    public boolean z;
    public float q = 0.8f;

    /* renamed from: t, reason: collision with root package name */
    public long f5077t = C387380F0r.LIZIZ;
    public final Function1<InterfaceC372460EcD, Unit> x = new ALambdaS892S0100000_8(this, 73);
    public final Function0<Unit> y = new ALambdaS839S0100000_8(this, 51);

    public abstract void LJLILLLLZI();

    public abstract C0FHG LJLJJL();

    public abstract C0FK7 LJLJLLL();

    @Override // X.InterfaceC372210Ebo
    public final long LIZ() {
        return this.c;
    }

    @Override // X.C0FH0
    public final C0FH0 LJJJZ() {
        return this.j;
    }

    @Override // X.C0FH0
    public final long LJJLIIIJL() {
        return this.f5077t;
    }

    @Override // X.C0FH0
    public final boolean LJJLI() {
        if (this.r != null) {
            return true;
        }
        return false;
    }

    @Override // X.C0F11
    public final LayoutDirection getLayoutDirection() {
        return this.i.r;
    }

    @Override // X.InterfaceC372210Ebo
    public final boolean isAttached() {
        return LJLJLLL().f1548m;
    }

    @Override // X.C0FH0
    public final InterfaceC387300F0j LJJLIIIIJ() {
        InterfaceC387300F0j interfaceC387300F0j = this.r;
        if (interfaceC387300F0j != null) {
            return interfaceC387300F0j;
        }
        "Asking for measurement result of unmeasured layout modifier".toString();
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier");
    }

    @Override // X.C0FH0
    public final void LJJLJ() {
        LJJJJLL(this.f5077t, this.u, this.n);
    }

    public final long LJLJJLL() {
        return this.o.LJJII(this.i.s.LIZLLL());
    }

    public final void LJZ() {
        InterfaceC392340FJt interfaceC392340FJt = this.A;
        if (interfaceC392340FJt != null) {
            interfaceC392340FJt.invalidate();
            return;
        }
        NodeCoordinator nodeCoordinator = this.k;
        if (nodeCoordinator == null) {
            return;
        }
        nodeCoordinator.LJZ();
    }

    @Override // X.InterfaceC371120Ea3
    public final float getDensity() {
        return this.i.q.getDensity();
    }

    @Override // X.InterfaceC371130Ea4
    public final float getFontScale() {
        return this.i.q.getFontScale();
    }

    @Override // X.InterfaceC372210Ebo
    public final InterfaceC372210Ebo LJIILLIIL() {
        if (isAttached()) {
            LJZL();
            return this.i.x.LIZJ.k;
        }
        "LayoutCoordinate operations are only valid when isAttached is true".toString();
        throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
    }

    @Override // X.InterfaceC392770FLk
    public final boolean LJJ() {
        if (this.A != null && !this.l && this.i.LJJIJIL()) {
            return true;
        }
        return false;
    }

    public final boolean LJZI() {
        if (this.A != null && this.q <= 0.0f) {
            return true;
        }
        NodeCoordinator nodeCoordinator = this.k;
        if (nodeCoordinator != null) {
            return nodeCoordinator.LJZI();
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0Edz] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0FJw] */
    static {
        C0EUY.LIZ();
        F = new InterfaceC392260FJl() { // from class: X.0Edz
            @Override // X.InterfaceC392260FJl
            public final int LIZ() {
                return 16;
            }

            @Override // X.InterfaceC392260FJl
            public final boolean LIZLLL(LayoutNode layoutNode) {
                return true;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v0 */
            /* JADX WARN: Type inference failed for: r5v1 */
            /* JADX WARN: Type inference failed for: r5v10 */
            /* JADX WARN: Type inference failed for: r5v11 */
            /* JADX WARN: Type inference failed for: r5v2 */
            /* JADX WARN: Type inference failed for: r5v3, types: [X.0FLp] */
            /* JADX WARN: Type inference failed for: r5v4 */
            /* JADX WARN: Type inference failed for: r5v5 */
            /* JADX WARN: Type inference failed for: r5v6, types: [X.0FLp] */
            /* JADX WARN: Type inference failed for: r5v8 */
            /* JADX WARN: Type inference failed for: r5v9 */
            /* JADX WARN: Type inference failed for: r8v0, types: [X.0FK7] */
            /* JADX WARN: Type inference failed for: r8v1, types: [X.0FK7] */
            /* JADX WARN: Type inference failed for: r8v10 */
            /* JADX WARN: Type inference failed for: r8v11 */
            /* JADX WARN: Type inference failed for: r8v3 */
            /* JADX WARN: Type inference failed for: r8v4, types: [X.0FK7] */
            /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r8v6 */
            /* JADX WARN: Type inference failed for: r8v7 */
            /* JADX WARN: Type inference failed for: r8v8 */
            /* JADX WARN: Type inference failed for: r8v9 */
            @Override // X.InterfaceC392260FJl
            public final boolean LIZJ(C0FK7 c0fk7) {
                ?? c392820FLp = 0;
                while (c0fk7 != 0) {
                    if (c0fk7 instanceof InterfaceC373440Edn) {
                        if (((InterfaceC373440Edn) c0fk7).LJJJJZ()) {
                            return true;
                        }
                    } else if ((c0fk7.c & 16) != 0 && (c0fk7 instanceof C0FKA)) {
                        C0FK7 c0fk72 = c0fk7.o;
                        int i = 0;
                        c392820FLp = c392820FLp;
                        c0fk7 = c0fk7;
                        while (c0fk72 != null) {
                            if ((c0fk72.c & 16) != 0) {
                                i++;
                                c392820FLp = c392820FLp;
                                if (i == 1) {
                                    c0fk7 = c0fk72;
                                } else {
                                    if (c392820FLp == 0) {
                                        c392820FLp = new C392820FLp(new C0FK7[16]);
                                    }
                                    if (c0fk7 != 0) {
                                        c392820FLp.LIZIZ(c0fk7);
                                        c0fk7 = 0;
                                    }
                                    c392820FLp.LIZIZ(c0fk72);
                                }
                            }
                            c0fk72 = c0fk72.f;
                            c392820FLp = c392820FLp;
                            c0fk7 = c0fk7;
                        }
                        if (i == 1) {
                        }
                    }
                    c0fk7 = C0FK2.LIZJ(c392820FLp);
                }
                return false;
            }

            @Override // X.InterfaceC392260FJl
            public final void LIZIZ(LayoutNode layoutNode, long j, C392280FJn c392280FJn, boolean z, boolean z2) {
                layoutNode.LJJIIJ(j, c392280FJn, z, z2);
            }
        };
        G = new InterfaceC392260FJl() { // from class: X.0FJw
            @Override // X.InterfaceC392260FJl
            public final int LIZ() {
                return 8;
            }

            @Override // X.InterfaceC392260FJl
            public final boolean LIZJ(C0FK7 c0fk7) {
                return false;
            }

            @Override // X.InterfaceC392260FJl
            public final boolean LIZLLL(LayoutNode layoutNode) {
                boolean z;
                C0FLM c0flmLJIJJ = layoutNode.LJIJJ();
                if (c0flmLJIJJ != null && c0flmLJIJJ.c) {
                    z = true;
                } else {
                    z = false;
                }
                return !z;
            }

            @Override // X.InterfaceC392260FJl
            public final void LIZIZ(LayoutNode layoutNode, long j, C392280FJn c392280FJn, boolean z, boolean z2) {
                layoutNode.x.LIZJ.LJLLLLLL(NodeCoordinator.G, layoutNode.x.LIZJ.LJLJJI(j), c392280FJn, true, z2);
            }
        };
    }

    public final void LJZL() {
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = this.i.y;
        LayoutNode.LayoutState layoutState = layoutNodeLayoutDelegate.LIZ.y.LIZJ;
        if (layoutState == LayoutNode.LayoutState.LayingOut || layoutState == LayoutNode.LayoutState.LookaheadLayingOut) {
            if (layoutNodeLayoutDelegate.LJIILJJIL.v) {
                layoutNodeLayoutDelegate.LIZLLL(true);
            } else {
                layoutNodeLayoutDelegate.LIZJ(true);
            }
        }
        if (layoutState == LayoutNode.LayoutState.LookaheadLayingOut) {
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate.LJIILL;
            if (lookaheadPassDelegate != null && lookaheadPassDelegate.s) {
                layoutNodeLayoutDelegate.LIZLLL(true);
            } else {
                layoutNodeLayoutDelegate.LIZJ(true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [T, java.lang.Object] */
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
    @Override // X.C0FCX, X.C0F4Z
    public final Object LJJJ() {
        if (!this.i.x.LIZJ(64)) {
            return null;
        }
        LJLJLLL();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        for (C0FK7 c0fk7 = this.i.x.LIZLLL; c0fk7 != null; c0fk7 = c0fk7.e) {
            if ((c0fk7.c & 64) != 0) {
                ?? c392820FLp = 0;
                C0FKA c0fkaLIZJ = c0fk7;
                do {
                    if (c0fkaLIZJ instanceof InterfaceC390440FCl) {
                        objectRef.element = ((InterfaceC390440FCl) c0fkaLIZJ).LJJIJLIJ(this.i.q, objectRef.element);
                    } else if ((c0fkaLIZJ.c & 64) != 0 && (c0fkaLIZJ instanceof C0FKA)) {
                        C0FK7 c0fk72 = c0fkaLIZJ.o;
                        int i = 0;
                        c392820FLp = c392820FLp;
                        c0fkaLIZJ = c0fkaLIZJ;
                        while (c0fk72 != null) {
                            if ((c0fk72.c & 64) != 0) {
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
        }
        return objectRef.element;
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
    public final void LLD() {
        boolean zLJII = C0FK3.LJII(128);
        C0FK7 c0fk7LJLJLLL = LJLJLLL();
        if (!zLJII && (c0fk7LJLJLLL = c0fk7LJLJLLL.e) == null) {
            return;
        }
        for (C0FK7 c0fk7LJLLJ = LJLLJ(zLJII); c0fk7LJLLJ != null && (c0fk7LJLLJ.d & 128) != 0; c0fk7LJLLJ = c0fk7LJLLJ.f) {
            if ((c0fk7LJLLJ.c & 128) != 0) {
                C0FKA c0fkaLIZJ = c0fk7LJLLJ;
                ?? c392820FLp = 0;
                do {
                    if (c0fkaLIZJ instanceof InterfaceC392390FJy) {
                        ((InterfaceC392390FJy) c0fkaLIZJ).LJJJLL(this);
                    } else if ((c0fkaLIZJ.c & 128) != 0 && (c0fkaLIZJ instanceof C0FKA)) {
                        C0FK7 c0fk7 = c0fkaLIZJ.o;
                        int i = 0;
                        c392820FLp = c392820FLp;
                        c0fkaLIZJ = c0fkaLIZJ;
                        while (c0fk7 != null) {
                            if ((c0fk7.c & 128) != 0) {
                                i++;
                                c392820FLp = c392820FLp;
                                if (i == 1) {
                                    c0fkaLIZJ = c0fk7;
                                } else {
                                    if (c392820FLp == 0) {
                                        c392820FLp = new C392820FLp(new C0FK7[16]);
                                    }
                                    if (c0fkaLIZJ != 0) {
                                        c392820FLp.LIZIZ(c0fkaLIZJ);
                                        c0fkaLIZJ = 0;
                                    }
                                    c392820FLp.LIZIZ(c0fk7);
                                }
                            }
                            c0fk7 = c0fk7.f;
                            c392820FLp = c392820FLp;
                            c0fkaLIZJ = c0fkaLIZJ;
                        }
                        if (i == 1) {
                        }
                    }
                    c0fkaLIZJ = C0FK2.LIZJ(c392820FLp);
                } while (c0fkaLIZJ != 0);
            }
            if (c0fk7LJLLJ == c0fk7LJLJLLL) {
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0086 A[LOOP:1: B:21:0x003f->B:44:0x0086, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0087 A[EDGE_INSN: B:62:0x0087->B:45:0x0087 BREAK  A[LOOP:1: B:21:0x003f->B:44:0x0086], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LL() {
        /*
            r12 = this;
            r11 = 128(0x80, float:1.794E-43)
            boolean r1 = X.C0FK3.LJII(r11)
            X.0FK7 r0 = r12.LJLLJ(r1)
            r7 = 1
            if (r0 == 0) goto L9d
            X.0FK7 r0 = r0.a
            int r0 = r0.d
            r0 = r0 & r11
            if (r0 == 0) goto L9d
            X.0FR4 r10 = X.C0FQP.LIZ()
            X.0FR4 r9 = r10.LJIIIZ()     // Catch: java.lang.Throwable -> L95
            if (r1 == 0) goto L1f
            goto L28
        L1f:
            X.0FK7 r0 = r12.LJLJLLL()     // Catch: java.lang.Throwable -> L90
            X.0FK7 r6 = r0.e     // Catch: java.lang.Throwable -> L90
            if (r6 != 0) goto L2c
            goto L8c
        L28:
            X.0FK7 r6 = r12.LJLJLLL()     // Catch: java.lang.Throwable -> L90
        L2c:
            X.0FK7 r5 = r12.LJLLJ(r1)     // Catch: java.lang.Throwable -> L90
        L30:
            if (r5 == 0) goto L8c
            int r0 = r5.d     // Catch: java.lang.Throwable -> L90
            r0 = r0 & r11
            if (r0 == 0) goto L8c
            int r0 = r5.c     // Catch: java.lang.Throwable -> L90
            r0 = r0 & r11
            if (r0 == 0) goto L87
            r8 = 0
            r4 = r5
            r3 = r8
        L3f:
            boolean r0 = r4 instanceof X.InterfaceC392390FJy     // Catch: java.lang.Throwable -> L90
            if (r0 == 0) goto L4f
            X.0FJy r4 = (X.InterfaceC392390FJy) r4     // Catch: java.lang.Throwable -> L90
            long r0 = r12.c     // Catch: java.lang.Throwable -> L90
            r4.LIZLLL(r0)     // Catch: java.lang.Throwable -> L90
        L4a:
            X.0FK7 r4 = X.C0FK2.LIZJ(r3)     // Catch: java.lang.Throwable -> L90
            goto L84
        L4f:
            int r0 = r4.c     // Catch: java.lang.Throwable -> L90
            r0 = r0 & r11
            if (r0 == 0) goto L4a
            boolean r0 = r4 instanceof X.C0FKA     // Catch: java.lang.Throwable -> L90
            if (r0 == 0) goto L4a
            r0 = r4
            X.0FKA r0 = (X.C0FKA) r0     // Catch: java.lang.Throwable -> L90
            X.0FK7 r2 = r0.o     // Catch: java.lang.Throwable -> L90
            r1 = 0
        L5e:
            if (r2 == 0) goto L82
            int r0 = r2.c     // Catch: java.lang.Throwable -> L90
            r0 = r0 & r11
            if (r0 == 0) goto L7f
            int r1 = r1 + 1
            if (r1 != r7) goto L6b
            r4 = r2
            goto L7f
        L6b:
            if (r3 != 0) goto L76
            X.0FLp r3 = new X.0FLp     // Catch: java.lang.Throwable -> L90
            r0 = 16
            X.0FK7[] r0 = new X.C0FK7[r0]     // Catch: java.lang.Throwable -> L90
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L90
        L76:
            if (r4 == 0) goto L7c
            r3.LIZIZ(r4)     // Catch: java.lang.Throwable -> L90
            r4 = r8
        L7c:
            r3.LIZIZ(r2)     // Catch: java.lang.Throwable -> L90
        L7f:
            X.0FK7 r2 = r2.f     // Catch: java.lang.Throwable -> L90
            goto L5e
        L82:
            if (r1 != r7) goto L4a
        L84:
            if (r4 == 0) goto L87
            goto L3f
        L87:
            if (r5 == r6) goto L8c
            X.0FK7 r5 = r5.f     // Catch: java.lang.Throwable -> L90
            goto L30
        L8c:
            X.C0FR4.LJIILL(r9)     // Catch: java.lang.Throwable -> L95
            goto L9a
        L90:
            r0 = move-exception
            X.C0FR4.LJIILL(r9)     // Catch: java.lang.Throwable -> L95
            throw r0     // Catch: java.lang.Throwable -> L95
        L95:
            r0 = move-exception
            r10.LIZJ()
            throw r0
        L9a:
            r10.LIZJ()
        L9d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.NodeCoordinator.LL():void");
    }

    public void LLF(InterfaceC372460EcD interfaceC372460EcD) {
        NodeCoordinator nodeCoordinator = this.j;
        if (nodeCoordinator != null) {
            nodeCoordinator.LJLIIL(interfaceC372460EcD);
        }
    }

    @Override // X.InterfaceC372210Ebo
    public final long LJJIZ(long j) {
        return C0FBS.LIZ(this.i).LJIILIIL(LJIJI(j));
    }

    @Override // X.InterfaceC372210Ebo
    public final long LJIJI(long j) {
        if (isAttached()) {
            LJZL();
            NodeCoordinator nodeCoordinator = this;
            do {
                j = nodeCoordinator.LLI(j);
                nodeCoordinator = nodeCoordinator.k;
            } while (nodeCoordinator != null);
            return j;
        }
        "LayoutCoordinate operations are only valid when isAttached is true".toString();
        throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
    }

    public NodeCoordinator(LayoutNode layoutNode) {
        this.i = layoutNode;
        this.o = layoutNode.q;
        this.p = layoutNode.r;
    }

    public final long LJLI(long j) {
        return C386410Eyi.LIZ(Math.max(0.0f, (C387000Ezf.LIZLLL(j) - LJJJJL()) / 2.0f), Math.max(0.0f, (C387000Ezf.LIZIZ(j) - LJJJJJL()) / 2.0f));
    }

    public final void LJLIIL(InterfaceC372460EcD interfaceC372460EcD) {
        InterfaceC392340FJt interfaceC392340FJt = this.A;
        if (interfaceC392340FJt != null) {
            interfaceC392340FJt.LIZLLL(interfaceC372460EcD);
            return;
        }
        long j = this.f5077t;
        float f = (int) (j >> 32);
        float fLIZJ = C387380F0r.LIZJ(j);
        interfaceC372460EcD.LJII(f, fLIZJ);
        LJLIL(interfaceC372460EcD);
        interfaceC372460EcD.LJII(-f, -fLIZJ);
    }

    public final long LJLJJI(long j) {
        long j2 = this.f5077t;
        long jLIZ = C0EX3.LIZ(C0EYM.LIZLLL(j) - ((int) (j2 >> 32)), C0EYM.LJ(j) - C387380F0r.LIZJ(j2));
        InterfaceC392340FJt interfaceC392340FJt = this.A;
        if (interfaceC392340FJt != null) {
            return interfaceC392340FJt.LIZIZ(jLIZ, true);
        }
        return jLIZ;
    }

    public final C0FK7 LJLLI(int i) {
        boolean zLJII = C0FK3.LJII(i);
        C0FK7 c0fk7LJLJLLL = LJLJLLL();
        if (!zLJII && (c0fk7LJLJLLL = c0fk7LJLJLLL.e) == null) {
            return null;
        }
        for (C0FK7 c0fk7LJLLJ = LJLLJ(zLJII); c0fk7LJLLJ != null && (c0fk7LJLLJ.d & i) != 0; c0fk7LJLLJ = c0fk7LJLLJ.f) {
            if ((c0fk7LJLLJ.c & i) != 0) {
                return c0fk7LJLLJ;
            }
            if (c0fk7LJLLJ == c0fk7LJLJLLL) {
                return null;
            }
        }
        return null;
    }

    public final C0FK7 LJLLJ(boolean z) {
        C0FK7 c0fk7LJLJLLL;
        C0FK5 c0fk5 = this.i.x;
        if (c0fk5.LIZJ == this) {
            return c0fk5.LJ;
        }
        if (z) {
            NodeCoordinator nodeCoordinator = this.k;
            if (nodeCoordinator == null || (c0fk7LJLJLLL = nodeCoordinator.LJLJLLL()) == null) {
                return null;
            }
            return c0fk7LJLJLLL.f;
        }
        NodeCoordinator nodeCoordinator2 = this.k;
        if (nodeCoordinator2 == null) {
            return null;
        }
        return nodeCoordinator2.LJLJLLL();
    }

    public final long LLI(long j) {
        InterfaceC392340FJt interfaceC392340FJt = this.A;
        if (interfaceC392340FJt != null) {
            j = interfaceC392340FJt.LIZIZ(j, false);
        }
        long j2 = this.f5077t;
        return C0EX3.LIZ(C0EYM.LIZLLL(j) + ((int) (j2 >> 32)), C0EYM.LJ(j) + C387380F0r.LIZJ(j2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r11v1, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public final void LJLIL(InterfaceC372460EcD interfaceC372460EcD) {
        C0FKA c0fkaLJLLI = LJLLI(4);
        if (c0fkaLJLLI == 0) {
            LLF(interfaceC372460EcD);
            return;
        }
        LayoutNode layoutNode = this.i;
        layoutNode.getClass();
        C389970FAq sharedDrawScope = C0FBS.LIZ(layoutNode).getSharedDrawScope();
        long jLIZIZ = C386400Eyh.LIZIZ(this.c);
        sharedDrawScope.getClass();
        ?? c392820FLp = 0;
        do {
            if (c0fkaLJLLI instanceof InterfaceC390010FAu) {
                sharedDrawScope.LIZLLL(interfaceC372460EcD, jLIZIZ, this, (InterfaceC390010FAu) c0fkaLJLLI);
            } else if ((c0fkaLJLLI.c & 4) != 0 && (c0fkaLJLLI instanceof C0FKA)) {
                C0FK7 c0fk7 = c0fkaLJLLI.o;
                int i = 0;
                c392820FLp = c392820FLp;
                c0fkaLJLLI = c0fkaLJLLI;
                while (c0fk7 != null) {
                    if ((c0fk7.c & 4) != 0) {
                        i++;
                        c392820FLp = c392820FLp;
                        if (i == 1) {
                            c0fkaLJLLI = c0fk7;
                        } else {
                            if (c392820FLp == 0) {
                                c392820FLp = new C392820FLp(new C0FK7[16]);
                            }
                            if (c0fkaLJLLI != 0) {
                                c392820FLp.LIZIZ(c0fkaLJLLI);
                                c0fkaLJLLI = 0;
                            }
                            c392820FLp.LIZIZ(c0fk7);
                        }
                    }
                    c0fk7 = c0fk7.f;
                    c392820FLp = c392820FLp;
                    c0fkaLJLLI = c0fkaLJLLI;
                }
                if (i == 1) {
                }
            }
            c0fkaLJLLI = C0FK2.LIZJ(c392820FLp);
        } while (c0fkaLJLLI != 0);
    }

    public final NodeCoordinator LJLJI(NodeCoordinator nodeCoordinator) {
        LayoutNode layoutNodeLJJI = nodeCoordinator.i;
        LayoutNode layoutNodeLJJI2 = this.i;
        if (layoutNodeLJJI == layoutNodeLJJI2) {
            C0FK7 c0fk7LJLJLLL = nodeCoordinator.LJLJLLL();
            C0FK7 c0fk7LJLJLLL2 = LJLJLLL();
            if (c0fk7LJLJLLL2.getNode().f1548m) {
                for (C0FK7 c0fk7 = c0fk7LJLJLLL2.getNode().e; c0fk7 != null; c0fk7 = c0fk7.e) {
                    if ((c0fk7.c & 2) != 0 && c0fk7 == c0fk7LJLJLLL) {
                        return nodeCoordinator;
                    }
                }
                return this;
            }
            "visitLocalAncestors called on an unattached node".toString();
            throw new IllegalStateException("visitLocalAncestors called on an unattached node");
        }
        while (layoutNodeLJJI.j > layoutNodeLJJI2.j) {
            layoutNodeLJJI = layoutNodeLJJI.LJJI();
            Intrinsics.checkNotNull(layoutNodeLJJI);
        }
        while (layoutNodeLJJI2.j > layoutNodeLJJI.j) {
            layoutNodeLJJI2 = layoutNodeLJJI2.LJJI();
            Intrinsics.checkNotNull(layoutNodeLJJI2);
        }
        while (layoutNodeLJJI != layoutNodeLJJI2) {
            layoutNodeLJJI = layoutNodeLJJI.LJJI();
            layoutNodeLJJI2 = layoutNodeLJJI2.LJJI();
            if (layoutNodeLJJI == null || layoutNodeLJJI2 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        if (layoutNodeLJJI2 == this.i) {
            return this;
        }
        if (layoutNodeLJJI != nodeCoordinator.i) {
            return layoutNodeLJJI.x.LIZIZ;
        }
        return nodeCoordinator;
    }

    public final void LLII(boolean z) {
        LayoutNode layoutNode;
        C0FK8 c0fk8;
        InterfaceC392340FJt interfaceC392340FJt = this.A;
        if (interfaceC392340FJt != null) {
            Function1<? super InterfaceC389360F8h, Unit> function1 = this.n;
            if (function1 != null) {
                C392330FJs c392330FJs = D;
                c392330FJs.setScaleX(1.0f);
                c392330FJs.setScaleY(1.0f);
                c392330FJs.setAlpha(1.0f);
                c392330FJs.setTranslationX(0.0f);
                c392330FJs.setTranslationY(0.0f);
                c392330FJs.LJJJLIIL(0.0f);
                long j = C0F5Q.LIZ;
                c392330FJs.LJJLIIIJ(j);
                c392330FJs.LJIIZILJ(j);
                c392330FJs.LJFF(0.0f);
                c392330FJs.LJI(0.0f);
                c392330FJs.LJII(0.0f);
                c392330FJs.LJIIJ(8.0f);
                c392330FJs.LJIL(C0F73.LIZIZ);
                c392330FJs.LJJIFFI(C0F40.LIZ);
                c392330FJs.LJIILIIL(false);
                c392330FJs.LJIIIZ(null);
                c392330FJs.LIZJ(0);
                int i = C387000Ezf.LIZLLL;
                c392330FJs.a = 0;
                c392330FJs.r = this.i.q;
                C386400Eyh.LIZIZ(this.c);
                C0FBS.LIZ(this.i).getSnapshotObserver().LIZIZ(this, B, new ALambdaS839S0100000_8(function1, (Function1<? super InterfaceC389360F8h, Unit>) 52));
                C392350FJu c392350FJu = this.w;
                if (c392350FJu == null) {
                    c392350FJu = new C392350FJu();
                    this.w = c392350FJu;
                }
                c392350FJu.LIZ = c392330FJs.b;
                c392350FJu.LIZIZ = c392330FJs.c;
                c392350FJu.LIZJ = c392330FJs.e;
                c392350FJu.LIZLLL = c392330FJs.f;
                c392350FJu.LJ = c392330FJs.j;
                c392350FJu.LJFF = c392330FJs.k;
                c392350FJu.LJI = c392330FJs.l;
                c392350FJu.LJII = c392330FJs.f1547m;
                c392350FJu.LJIIIIZZ = c392330FJs.n;
                LayoutNode layoutNode2 = this.i;
                interfaceC392340FJt.LJFF(c392330FJs, layoutNode2.r, layoutNode2.q);
                this.f5076m = c392330FJs.p;
                this.q = c392330FJs.d;
                if (z && (c0fk8 = (layoutNode = this.i).i) != null) {
                    c0fk8.LJIIJ(layoutNode);
                    return;
                }
                return;
            }
            "updateLayerParameters requires a non-null layerBlock".toString();
            throw new IllegalStateException("updateLayerParameters requires a non-null layerBlock");
        }
        if (this.n == null) {
            return;
        }
        "null layer with a non-null layerBlock".toString();
        throw new IllegalStateException("null layer with a non-null layerBlock");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [X.0FK7] */
    public final void LLFII(InterfaceC387300F0j interfaceC387300F0j) {
        InterfaceC387300F0j interfaceC387300F0j2 = this.r;
        if (interfaceC387300F0j != interfaceC387300F0j2) {
            this.r = interfaceC387300F0j;
            if (interfaceC387300F0j2 == null || interfaceC387300F0j.getWidth() != interfaceC387300F0j2.getWidth() || interfaceC387300F0j.getHeight() != interfaceC387300F0j2.getHeight()) {
                int width = interfaceC387300F0j.getWidth();
                int height = interfaceC387300F0j.getHeight();
                InterfaceC392340FJt interfaceC392340FJt = this.A;
                if (interfaceC392340FJt != null) {
                    interfaceC392340FJt.LJII(C386400Eyh.LIZ(width, height));
                } else {
                    NodeCoordinator nodeCoordinator = this.k;
                    if (nodeCoordinator != null) {
                        nodeCoordinator.LJZ();
                    }
                }
                LJJJJZ(C386400Eyh.LIZ(width, height));
                LLII(false);
                boolean zLJII = C0FK3.LJII(4);
                C0FK7 c0fk7LJLJLLL = LJLJLLL();
                if (zLJII || (c0fk7LJLJLLL = c0fk7LJLJLLL.e) != null) {
                    for (C0FK7 c0fk7LJLLJ = LJLLJ(zLJII); c0fk7LJLLJ != null && (c0fk7LJLLJ.d & 4) != 0; c0fk7LJLLJ = c0fk7LJLLJ.f) {
                        if ((c0fk7LJLLJ.c & 4) != 0) {
                            C0FKA c0fkaLIZJ = c0fk7LJLLJ;
                            ?? c392820FLp = 0;
                            do {
                                if (c0fkaLIZJ instanceof InterfaceC390010FAu) {
                                    ((InterfaceC390010FAu) c0fkaLIZJ).LJJI();
                                } else if ((c0fkaLIZJ.c & 4) != 0 && (c0fkaLIZJ instanceof C0FKA)) {
                                    C0FK7 c0fk7 = c0fkaLIZJ.o;
                                    int i = 0;
                                    c392820FLp = c392820FLp;
                                    c0fkaLIZJ = c0fkaLIZJ;
                                    while (c0fk7 != null) {
                                        if ((c0fk7.c & 4) != 0) {
                                            i++;
                                            c392820FLp = c392820FLp;
                                            if (i == 1) {
                                                c0fkaLIZJ = c0fk7;
                                            } else {
                                                if (c392820FLp == 0) {
                                                    c392820FLp = new C392820FLp(new C0FK7[16]);
                                                }
                                                if (c0fkaLIZJ != 0) {
                                                    c392820FLp.LIZIZ(c0fkaLIZJ);
                                                    c0fkaLIZJ = 0;
                                                }
                                                c392820FLp.LIZIZ(c0fk7);
                                            }
                                        }
                                        c0fk7 = c0fk7.f;
                                        c392820FLp = c392820FLp;
                                        c0fkaLIZJ = c0fkaLIZJ;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                c0fkaLIZJ = C0FK2.LIZJ(c392820FLp);
                            } while (c0fkaLIZJ != 0);
                        }
                        if (c0fk7LJLLJ == c0fk7LJLJLLL) {
                            break;
                        }
                    }
                }
                LayoutNode layoutNode = this.i;
                C0FK8 c0fk8 = layoutNode.i;
                if (c0fk8 != null) {
                    c0fk8.LJIIJ(layoutNode);
                }
            }
            Map<C0EZT, Integer> map = this.s;
            if (((map != null && !map.isEmpty()) || (!interfaceC387300F0j.LIZLLL().isEmpty())) && !Intrinsics.areEqual(interfaceC387300F0j.LIZLLL(), this.s)) {
                LJI();
                Map linkedHashMap = this.s;
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                    this.s = linkedHashMap;
                }
                linkedHashMap.clear();
                linkedHashMap.putAll(interfaceC387300F0j.LIZLLL());
            }
        }
    }

    public final long LJL(NodeCoordinator nodeCoordinator, long j) {
        if (nodeCoordinator == this) {
            return j;
        }
        NodeCoordinator nodeCoordinator2 = this.k;
        if (nodeCoordinator2 != null && !Intrinsics.areEqual(nodeCoordinator, nodeCoordinator2)) {
            return LJLJJI(nodeCoordinator2.LJL(nodeCoordinator, j));
        }
        return LJLJJI(j);
    }

    @Override // X.InterfaceC372210Ebo
    public final long LJJIJLIJ(InterfaceC372210Ebo interfaceC372210Ebo, long j) {
        if (interfaceC372210Ebo instanceof C0FHH) {
            long jLJJIJLIJ = interfaceC372210Ebo.LJJIJLIJ(this, C0EX3.LIZ(-C0EYM.LIZLLL(j), -C0EYM.LJ(j)));
            return C0EX3.LIZ(-C0EYM.LIZLLL(jLJJIJLIJ), -C0EYM.LJ(jLJJIJLIJ));
        }
        Intrinsics.checkNotNull(interfaceC372210Ebo, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
        NodeCoordinator nodeCoordinator = (NodeCoordinator) interfaceC372210Ebo;
        nodeCoordinator.LJZL();
        NodeCoordinator nodeCoordinatorLJLJI = LJLJI(nodeCoordinator);
        while (nodeCoordinator != nodeCoordinatorLJLJI) {
            j = nodeCoordinator.LLI(j);
            nodeCoordinator = nodeCoordinator.k;
            Intrinsics.checkNotNull(nodeCoordinator);
        }
        return LJL(nodeCoordinatorLJLJI, j);
    }

    public final void LLIFFJFJJ(Function1<? super InterfaceC389360F8h, Unit> function1, boolean z) {
        boolean z2;
        C0FK8 c0fk8;
        LayoutNode layoutNode = this.i;
        if (!z && this.n == function1 && Intrinsics.areEqual(this.o, layoutNode.q) && this.p == layoutNode.r) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.n = function1;
        this.o = layoutNode.q;
        this.p = layoutNode.r;
        if (layoutNode.LJJIJIL() && function1 != null) {
            if (this.A == null) {
                InterfaceC392340FJt interfaceC392340FJtLJIILL = C0FBS.LIZ(layoutNode).LJIILL(this.y, this.x);
                interfaceC392340FJtLJIILL.LJII(this.c);
                interfaceC392340FJtLJIILL.LJ(this.f5077t);
                this.A = interfaceC392340FJtLJIILL;
                LLII(true);
                layoutNode.B = true;
                this.y.invoke();
                return;
            }
            if (!z2) {
                return;
            }
            LLII(true);
            return;
        }
        InterfaceC392340FJt interfaceC392340FJt = this.A;
        if (interfaceC392340FJt != null) {
            interfaceC392340FJt.destroy();
            layoutNode.B = true;
            this.y.invoke();
            if (isAttached() && (c0fk8 = layoutNode.i) != null) {
                c0fk8.LJIIJ(layoutNode);
            }
        }
        this.A = null;
        this.z = false;
    }

    @Override // X.InterfaceC372210Ebo
    public final C370530EXw LJJIIJ(InterfaceC372210Ebo interfaceC372210Ebo, boolean z) {
        NodeCoordinator nodeCoordinator;
        C0FHH c0fhh;
        if (isAttached()) {
            if (interfaceC372210Ebo.isAttached()) {
                if (!(interfaceC372210Ebo instanceof C0FHH) || (c0fhh = (C0FHH) interfaceC372210Ebo) == null || (nodeCoordinator = c0fhh.a.i) == null) {
                    Intrinsics.checkNotNull(interfaceC372210Ebo, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
                    nodeCoordinator = (NodeCoordinator) interfaceC372210Ebo;
                }
                nodeCoordinator.LJZL();
                NodeCoordinator nodeCoordinatorLJLJI = LJLJI(nodeCoordinator);
                C369590EUg c369590EUg = this.v;
                if (c369590EUg == null) {
                    c369590EUg = new C369590EUg();
                    this.v = c369590EUg;
                }
                c369590EUg.LIZ = 0.0f;
                c369590EUg.LIZIZ = 0.0f;
                c369590EUg.LIZJ = (int) (interfaceC372210Ebo.LIZ() >> 32);
                c369590EUg.LIZLLL = C0F47.LIZIZ(interfaceC372210Ebo.LIZ());
                while (nodeCoordinator != nodeCoordinatorLJLJI) {
                    nodeCoordinator.LLFFF(c369590EUg, z, false);
                    if (c369590EUg.LIZIZ()) {
                        return C370530EXw.LJ;
                    }
                    nodeCoordinator = nodeCoordinator.k;
                    Intrinsics.checkNotNull(nodeCoordinator);
                }
                LJJZZIII(nodeCoordinatorLJLJI, c369590EUg, z);
                return C0EUX.LIZ(c369590EUg);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LayoutCoordinates ");
            sb.append(interfaceC372210Ebo);
            sb.append(" is not attached!");
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        "LayoutCoordinate operations are only valid when isAttached is true".toString();
        throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
    }

    public final float LJLIIIL(long j, long j2) {
        float fLJJJJL;
        float fLJJJJJL;
        if (LJJJJL() >= C387000Ezf.LIZLLL(j2) && LJJJJJL() >= C387000Ezf.LIZIZ(j2)) {
            return Float.POSITIVE_INFINITY;
        }
        long jLJLI = LJLI(j2);
        float fLIZLLL = C387000Ezf.LIZLLL(jLJLI);
        float fLIZIZ = C387000Ezf.LIZIZ(jLJLI);
        float fLIZLLL2 = C0EYM.LIZLLL(j);
        if (fLIZLLL2 < 0.0f) {
            fLJJJJL = -fLIZLLL2;
        } else {
            fLJJJJL = fLIZLLL2 - LJJJJL();
        }
        float fMax = Math.max(0.0f, fLJJJJL);
        float fLJ = C0EYM.LJ(j);
        if (fLJ < 0.0f) {
            fLJJJJJL = -fLJ;
        } else {
            fLJJJJJL = fLJ - LJJJJJL();
        }
        long jLIZ = C0EX3.LIZ(fMax, Math.max(0.0f, fLJJJJJL));
        if ((fLIZLLL <= 0.0f && fLIZIZ <= 0.0f) || C0EYM.LIZLLL(jLIZ) > fLIZLLL || C0EYM.LJ(jLIZ) > fLIZIZ) {
            return Float.POSITIVE_INFINITY;
        }
        return (C0EYM.LIZLLL(jLIZ) * C0EYM.LIZLLL(jLIZ)) + (C0EYM.LJ(jLIZ) * C0EYM.LJ(jLIZ));
    }

    @Override // X.C0FCX
    public void LJJJJLL(long j, float f, Function1<? super InterfaceC389360F8h, Unit> function1) {
        LLFF(j, f, function1);
    }

    public final void LLFF(long j, float f, Function1<? super InterfaceC389360F8h, Unit> function1) {
        LLIFFJFJJ(function1, false);
        if (!C387380F0r.LIZIZ(this.f5077t, j)) {
            this.f5077t = j;
            this.i.y.LJIILJJIL.LJJLI();
            InterfaceC392340FJt interfaceC392340FJt = this.A;
            if (interfaceC392340FJt != null) {
                interfaceC392340FJt.LJ(j);
            } else {
                NodeCoordinator nodeCoordinator = this.k;
                if (nodeCoordinator != null) {
                    nodeCoordinator.LJZ();
                }
            }
            C0FH0.LJJLIIIJLLLLLLLZ(this);
            LayoutNode layoutNode = this.i;
            C0FK8 c0fk8 = layoutNode.i;
            if (c0fk8 != null) {
                c0fk8.LJIIJ(layoutNode);
            }
        }
        this.u = f;
    }

    public final void LJJZZIII(NodeCoordinator nodeCoordinator, C369590EUg c369590EUg, boolean z) {
        if (nodeCoordinator == this) {
            return;
        }
        NodeCoordinator nodeCoordinator2 = this.k;
        if (nodeCoordinator2 != null) {
            nodeCoordinator2.LJJZZIII(nodeCoordinator, c369590EUg, z);
        }
        long j = this.f5077t;
        float f = (int) (j >> 32);
        c369590EUg.LIZ -= f;
        c369590EUg.LIZJ -= f;
        float fLIZJ = C387380F0r.LIZJ(j);
        c369590EUg.LIZIZ -= fLIZJ;
        c369590EUg.LIZLLL -= fLIZJ;
        InterfaceC392340FJt interfaceC392340FJt = this.A;
        if (interfaceC392340FJt != null) {
            interfaceC392340FJt.LJI(c369590EUg, true);
            if (this.f5076m && z) {
                long j2 = this.c;
                c369590EUg.LIZ(0.0f, 0.0f, (int) (j2 >> 32), C0F47.LIZIZ(j2));
            }
        }
    }

    public final void LLFFF(C369590EUg c369590EUg, boolean z, boolean z2) {
        InterfaceC392340FJt interfaceC392340FJt = this.A;
        if (interfaceC392340FJt != null) {
            if (this.f5076m) {
                if (z2) {
                    long jLJLJJLL = LJLJJLL();
                    float fLIZLLL = C387000Ezf.LIZLLL(jLJLJJLL) / 2.0f;
                    float fLIZIZ = C387000Ezf.LIZIZ(jLJLJJLL) / 2.0f;
                    long j = this.c;
                    c369590EUg.LIZ(-fLIZLLL, -fLIZIZ, ((int) (j >> 32)) + fLIZLLL, C0F47.LIZIZ(j) + fLIZIZ);
                } else if (z) {
                    long j2 = this.c;
                    c369590EUg.LIZ(0.0f, 0.0f, (int) (j2 >> 32), C0F47.LIZIZ(j2));
                }
                if (c369590EUg.LIZIZ()) {
                    return;
                }
            }
            interfaceC392340FJt.LJI(c369590EUg, false);
        }
        long j3 = this.f5077t;
        float f = (int) (j3 >> 32);
        c369590EUg.LIZ += f;
        c369590EUg.LIZJ += f;
        float fLIZJ = C387380F0r.LIZJ(j3);
        c369590EUg.LIZIZ += fLIZJ;
        c369590EUg.LIZLLL += fLIZJ;
    }

    public void LJLZ(InterfaceC392260FJl interfaceC392260FJl, long j, C392280FJn c392280FJn, boolean z, boolean z2) {
        NodeCoordinator nodeCoordinator = this.j;
        if (nodeCoordinator != null) {
            nodeCoordinator.LJLLLLLL(interfaceC392260FJl, nodeCoordinator.LJLJJI(j), c392280FJn, z, z2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ae, code lost:
    
        if (X.C392270FJm.LIZ(r17.LIZ(), X.C392310FJq.LIZ(r12, r19)) > 0) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLLLLLL(X.InterfaceC392260FJl r14, long r15, X.C392280FJn r17, boolean r18, boolean r19) {
        /*
            r13 = this;
            r6 = r14
            int r0 = r6.LIZ()
            r4 = r13
            X.0FK7 r5 = r4.LJLLI(r0)
            r7 = r15
            boolean r0 = X.C0EX3.LIZIZ(r7)
            r2 = 0
            r9 = r17
            r10 = r18
            if (r0 == 0) goto L32
            X.0FJt r1 = r4.A
            if (r1 == 0) goto L24
            boolean r0 = r4.f5076m
            if (r0 == 0) goto L24
            boolean r0 = r1.LJIIIIZZ(r7)
            if (r0 == 0) goto L32
        L24:
            r11 = r19
            if (r5 != 0) goto L63
            r0 = r4
            r1 = r6
            r2 = r7
            r4 = r9
            r5 = r10
            r6 = r11
            r0.LJLZ(r1, r2, r4, r5, r6)
        L31:
            return
        L32:
            if (r10 == 0) goto L31
            long r0 = r4.LJLJJLL()
            float r12 = r4.LJLIIIL(r7, r0)
            boolean r0 = java.lang.Float.isInfinite(r12)
            if (r0 != 0) goto L31
            boolean r0 = java.lang.Float.isNaN(r12)
            if (r0 != 0) goto L31
            int r1 = r9.c
            int r0 = kotlin.collections.CollectionsKt.getLastIndex(r9)
            if (r1 == r0) goto L5e
            long r2 = X.C392310FJq.LIZ(r12, r2)
            long r0 = r9.LIZ()
            int r0 = X.C392270FJm.LIZ(r0, r2)
            if (r0 <= 0) goto L31
        L5e:
            r11 = 0
            r4.LJLLLL(r5, r6, r7, r9, r10, r11, r12)
            return
        L63:
            float r3 = X.C0EYM.LIZLLL(r7)
            float r2 = X.C0EYM.LJ(r7)
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto L8a
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 < 0) goto L8a
            int r0 = r4.LJJJJL()
            float r0 = (float) r0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 >= 0) goto L8a
            int r0 = r4.LJJJJJL()
            float r0 = (float) r0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L8a
            r4.LJLLL(r5, r6, r7, r9, r10, r11)
            return
        L8a:
            if (r10 != 0) goto Lb4
            r12 = 2139095040(0x7f800000, float:Infinity)
        L8e:
            boolean r0 = java.lang.Float.isInfinite(r12)
            if (r0 != 0) goto Lbd
            boolean r0 = java.lang.Float.isNaN(r12)
            if (r0 != 0) goto Lbd
            int r1 = r9.c
            int r0 = kotlin.collections.CollectionsKt.getLastIndex(r9)
            if (r1 == r0) goto Lb0
            long r2 = X.C392310FJq.LIZ(r12, r11)
            long r0 = r9.LIZ()
            int r0 = X.C392270FJm.LIZ(r0, r2)
            if (r0 <= 0) goto Lbd
        Lb0:
            r4.LJLLLL(r5, r6, r7, r9, r10, r11, r12)
            return
        Lb4:
            long r0 = r4.LJLJJLL()
            float r12 = r4.LJLIIIL(r7, r0)
            goto L8e
        Lbd:
            r4.LLFZ(r5, r6, r7, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.NodeCoordinator.LJLLLLLL(X.0FJl, long, X.0FJn, boolean, boolean):void");
    }

    public final void LJLLL(final C0FK7 c0fk7, final InterfaceC392260FJl interfaceC392260FJl, final long j, final C392280FJn c392280FJn, final boolean z, final boolean z2) {
        if (c0fk7 == null) {
            LJLZ(interfaceC392260FJl, j, c392280FJn, z, z2);
        } else {
            c392280FJn.LIZLLL(c0fk7, -1.0f, z2, new Function0<Unit>() { // from class: androidx.compose.ui.node.NodeCoordinator$hit$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    this.this$0.LJLLL(C392380FJx.LIZ(c0fk7, interfaceC392260FJl.LIZ()), interfaceC392260FJl, j, c392280FJn, z, z2);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public final void LJLLLL(C0FK7 c0fk7, InterfaceC392260FJl interfaceC392260FJl, long j, C392280FJn c392280FJn, boolean z, boolean z2, float f) {
        if (c0fk7 == null) {
            LJLZ(interfaceC392260FJl, j, c392280FJn, z, z2);
        } else {
            c392280FJn.LIZLLL(c0fk7, f, z2, new ALambdaS0S0420101_8(this, c0fk7, interfaceC392260FJl, j, c392280FJn, z, z2, f, 0));
        }
    }

    public final void LLFZ(C0FK7 c0fk7, InterfaceC392260FJl interfaceC392260FJl, long j, C392280FJn c392280FJn, boolean z, boolean z2, float f) {
        if (c0fk7 == null) {
            LJLZ(interfaceC392260FJl, j, c392280FJn, z, z2);
            return;
        }
        if (interfaceC392260FJl.LIZJ(c0fk7)) {
            ALambdaS0S0420101_8 aLambdaS0S0420101_8 = new ALambdaS0S0420101_8(this, c0fk7, interfaceC392260FJl, j, c392280FJn, z, z2, f, 1);
            if (c392280FJn.c == CollectionsKt__CollectionsKt.getLastIndex(c392280FJn)) {
                c392280FJn.LIZLLL(c0fk7, f, z2, aLambdaS0S0420101_8);
                if (c392280FJn.c + 1 != CollectionsKt__CollectionsKt.getLastIndex(c392280FJn)) {
                    return;
                }
                c392280FJn.LJ();
                return;
            }
            long jLIZ = c392280FJn.LIZ();
            int i = c392280FJn.c;
            c392280FJn.c = CollectionsKt__CollectionsKt.getLastIndex(c392280FJn);
            c392280FJn.LIZLLL(c0fk7, f, z2, aLambdaS0S0420101_8);
            if (c392280FJn.c + 1 < CollectionsKt__CollectionsKt.getLastIndex(c392280FJn) && C392270FJm.LIZ(jLIZ, c392280FJn.LIZ()) > 0) {
                int i2 = c392280FJn.c + 1;
                int i3 = i + 1;
                Object[] objArr = c392280FJn.a;
                ArraysKt.copyInto(objArr, objArr, i3, i2, c392280FJn.d);
                long[] jArr = c392280FJn.b;
                ArraysKt.copyInto(jArr, jArr, i3, i2, c392280FJn.d);
                c392280FJn.c = ((c392280FJn.d + i) - c392280FJn.c) - 1;
            }
            c392280FJn.LJ();
            c392280FJn.c = i;
            return;
        }
        LLFZ(C392380FJx.LIZ(c0fk7, interfaceC392260FJl.LIZ()), interfaceC392260FJl, j, c392280FJn, z, z2, f);
    }
}
