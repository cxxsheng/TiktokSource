package androidx.compose.ui.node;

import X.AbstractC372080Ebb;
import X.AbstractC372100Ebd;
import X.C0F08;
import X.C0F09;
import X.C0F11;
import X.C0F3U;
import X.C0F4Z;
import X.C0F8W;
import X.C0FBU;
import X.C0FG0;
import X.C0FI0;
import X.C0FK2;
import X.C0FK3;
import X.C0FK7;
import X.C0FKM;
import X.C0FKV;
import X.C0FKX;
import X.C0FKY;
import X.C0FLM;
import X.C0FLQ;
import X.C372060EbZ;
import X.C372070Eba;
import X.C373510Edu;
import X.C386400Eyh;
import X.C388280F4d;
import X.C391870FHy;
import X.C392750FLi;
import X.InterfaceC370990EZq;
import X.InterfaceC371120Ea3;
import X.InterfaceC371500Eaf;
import X.InterfaceC372140Ebh;
import X.InterfaceC372160Ebj;
import X.InterfaceC372210Ebo;
import X.InterfaceC372900Ecv;
import X.InterfaceC372910Ecw;
import X.InterfaceC373050EdA;
import X.InterfaceC373440Edn;
import X.InterfaceC387150Ezu;
import X.InterfaceC387260F0f;
import X.InterfaceC387300F0j;
import X.InterfaceC387420F0v;
import X.InterfaceC388290F4e;
import X.InterfaceC389080F7f;
import X.InterfaceC390010FAu;
import X.InterfaceC390440FCl;
import X.InterfaceC390450FCm;
import X.InterfaceC392340FJt;
import X.InterfaceC392390FJy;
import X.InterfaceC392440FKd;
import X.InterfaceC392450FKe;
import X.InterfaceC392460FKf;
import X.InterfaceC392500FKj;
import X.InterfaceC392510FKk;
import X.InterfaceC392520FKl;
import X.InterfaceC392560FKp;
import X.InterfaceC392770FLk;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.modifier.ModifierLocalManager;
import androidx.compose.ui.node.BackwardsCompatNode;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Function;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class BackwardsCompatNode extends C0FK7 implements C0FI0, InterfaceC390010FAu, C0FKV, InterfaceC373440Edn, InterfaceC372140Ebh, InterfaceC390440FCl, InterfaceC392390FJy, InterfaceC372910Ecw, InterfaceC392560FKp, InterfaceC372900Ecv, InterfaceC373050EdA, InterfaceC392770FLk, C0F8W {
    public InterfaceC387150Ezu n;
    public boolean o;
    public C388280F4d p;
    public final HashSet<AbstractC372080Ebb<?>> q;
    public InterfaceC372210Ebo r;

    @Override // X.C0FKV
    public final /* synthetic */ boolean LJIILLIIL() {
        return false;
    }

    @Override // X.C0FKV
    public final /* synthetic */ boolean LJLJLLL() {
        return false;
    }

    @Override // X.InterfaceC392770FLk
    public final boolean LJJ() {
        return this.f1548m;
    }

    @Override // X.C0FK7
    public final void LJZ() {
        LLFFF();
    }

    @Override // X.InterfaceC373440Edn
    public final void LJIJI() {
        LJJJJI();
        throw null;
    }

    @Override // X.InterfaceC372140Ebh
    public final AbstractC372100Ebd LJIJJLI() {
        C388280F4d c388280F4d = this.p;
        if (c388280F4d == null) {
            return C372060EbZ.LIZ;
        }
        return c388280F4d;
    }

    @Override // X.InterfaceC390010FAu
    public final void LJJI() {
        this.o = true;
        C0FG0.LIZ(this);
    }

    @Override // X.InterfaceC373440Edn
    public final void LJJIZ() {
        LJJJJI();
        throw null;
    }

    @Override // X.C0FK7
    public final void LJLZ() {
        LLFF(true);
    }

    @Override // X.C0F8W
    public final InterfaceC371120Ea3 getDensity() {
        return C0FK2.LJ(this).q;
    }

    @Override // X.C0F8W
    public final LayoutDirection getLayoutDirection() {
        return C0FK2.LJ(this).r;
    }

    public final String toString() {
        return this.n.toString();
    }

    @Override // X.C0F8W
    public final long LIZIZ() {
        return C386400Eyh.LIZIZ(C0FK2.LIZLLL(this, 128).c);
    }

    @Override // X.InterfaceC373440Edn
    public final void LJJJJI() {
        InterfaceC387150Ezu interfaceC387150Ezu = this.n;
        Intrinsics.checkNotNull(interfaceC387150Ezu, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((InterfaceC392450FKe) interfaceC387150Ezu).LJI();
        throw null;
    }

    @Override // X.InterfaceC373440Edn
    public final boolean LJJJJZ() {
        InterfaceC387150Ezu interfaceC387150Ezu = this.n;
        Intrinsics.checkNotNull(interfaceC387150Ezu, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((InterfaceC392450FKe) interfaceC387150Ezu).LJI();
        throw null;
    }

    @Override // X.InterfaceC373440Edn
    public final boolean LJLI() {
        InterfaceC387150Ezu interfaceC387150Ezu = this.n;
        Intrinsics.checkNotNull(interfaceC387150Ezu, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((InterfaceC392450FKe) interfaceC387150Ezu).LJI();
        throw null;
    }

    public final void LLFII() {
        if (this.f1548m) {
            this.q.clear();
            C0FK2.LJFF(this).getSnapshotObserver().LIZIZ(this, BackwardsCompatNodeKt.LIZIZ, new ALambdaS839S0100000_8(this, 47));
        }
    }

    public final void LLFFF() {
        if (this.f1548m) {
            InterfaceC387150Ezu interfaceC387150Ezu = this.n;
            if ((this.c & 32) != 0) {
                if (interfaceC387150Ezu instanceof InterfaceC388290F4e) {
                    ModifierLocalManager modifierLocalManager = C0FK2.LJFF(this).getModifierLocalManager();
                    C372070Eba key = ((InterfaceC388290F4e) interfaceC387150Ezu).getKey();
                    modifierLocalManager.LIZLLL.LIZIZ(C0FK2.LJ(this));
                    modifierLocalManager.LJ.LIZIZ(key);
                    modifierLocalManager.LIZ();
                }
                if (interfaceC387150Ezu instanceof InterfaceC392510FKk) {
                    ((InterfaceC392510FKk) interfaceC387150Ezu).LJIIJ();
                }
            }
            if ((this.c & 8) != 0) {
                C0FK2.LJFF(this).LJIILJJIL();
            }
            if (interfaceC387150Ezu instanceof C0FKY) {
                ((C0FKY) interfaceC387150Ezu).LJIIJJI().LIZ.LJIIJJI(this);
                return;
            }
            return;
        }
        "unInitializeModifier called on unattached node".toString();
        throw new IllegalStateException("unInitializeModifier called on unattached node");
    }

    @Override // X.InterfaceC392390FJy
    public final void LIZLLL(long j) {
        InterfaceC387150Ezu interfaceC387150Ezu = this.n;
        if (interfaceC387150Ezu instanceof C0F09) {
            ((C0F09) interfaceC387150Ezu).LIZLLL(j);
        }
    }

    @Override // X.InterfaceC372910Ecw
    public final void LJJIIZ(NodeCoordinator nodeCoordinator) {
        InterfaceC387150Ezu interfaceC387150Ezu = this.n;
        Intrinsics.checkNotNull(interfaceC387150Ezu, "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier");
        ((InterfaceC390450FCm) interfaceC387150Ezu).LJIILL();
    }

    @Override // X.InterfaceC392390FJy
    public final void LJJJLL(NodeCoordinator nodeCoordinator) {
        this.r = nodeCoordinator;
        InterfaceC387150Ezu interfaceC387150Ezu = this.n;
        if (interfaceC387150Ezu instanceof InterfaceC392500FKj) {
            ((InterfaceC392500FKj) interfaceC387150Ezu).LIZIZ();
        }
    }

    public BackwardsCompatNode(InterfaceC387150Ezu interfaceC387150Ezu) {
        this.c = C0FK3.LJ(interfaceC387150Ezu);
        this.n = interfaceC387150Ezu;
        this.o = true;
        this.q = new HashSet<>();
    }

    @Override // X.InterfaceC372900Ecv
    public final void LJLJJI(InterfaceC371500Eaf interfaceC371500Eaf) {
        InterfaceC387150Ezu interfaceC387150Ezu = this.n;
        if (interfaceC387150Ezu instanceof InterfaceC392440FKd) {
            ((InterfaceC392440FKd) interfaceC387150Ezu).LJII();
        } else {
            "applyFocusProperties called on wrong node".toString();
            throw new IllegalStateException("applyFocusProperties called on wrong node");
        }
    }

    @Override // X.InterfaceC392560FKp
    public void onFocusEvent(InterfaceC372160Ebj interfaceC372160Ebj) {
        InterfaceC387150Ezu interfaceC387150Ezu = this.n;
        if (interfaceC387150Ezu instanceof C0FKX) {
            ((C0FKX) interfaceC387150Ezu).onFocusEvent(interfaceC372160Ebj);
        } else {
            "onFocusEvent called on wrong node".toString();
            throw new IllegalStateException("onFocusEvent called on wrong node");
        }
    }

    @Override // X.InterfaceC390010FAu
    public final void LJIIIIZZ(InterfaceC370990EZq interfaceC370990EZq) {
        InterfaceC387150Ezu interfaceC387150Ezu = this.n;
        Intrinsics.checkNotNull(interfaceC387150Ezu, "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier");
        C0F08 c0f08 = (C0F08) interfaceC387150Ezu;
        if (this.o && (interfaceC387150Ezu instanceof InterfaceC392520FKl)) {
            InterfaceC387150Ezu interfaceC387150Ezu2 = this.n;
            if (interfaceC387150Ezu2 instanceof InterfaceC392520FKl) {
                C0FK2.LJFF(this).getSnapshotObserver().LIZIZ(this, BackwardsCompatNodeKt.LIZ, new ALambdaS533S0200000_8(interfaceC387150Ezu2, this, 8));
            }
            this.o = false;
        }
        c0f08.LJIIIIZZ(interfaceC370990EZq);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0FKV
    public final void LJJZZIII(C0FLM c0flm) {
        InterfaceC387150Ezu interfaceC387150Ezu = this.n;
        Intrinsics.checkNotNull(interfaceC387150Ezu, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier");
        C0FLM c0flmLIZJ = ((C0FBU) interfaceC387150Ezu).LIZJ();
        Intrinsics.checkNotNull(c0flm, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration");
        c0flm.getClass();
        if (c0flmLIZJ.b) {
            c0flm.b = true;
        }
        if (c0flmLIZJ.c) {
            c0flm.c = true;
        }
        for (Map.Entry entry : ((LinkedHashMap) c0flmLIZJ.a).entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (!c0flm.a.containsKey(key)) {
                c0flm.a.put(key, value);
            } else if (value instanceof C392750FLi) {
                Object obj = ((LinkedHashMap) c0flm.a).get(key);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                C392750FLi c392750FLi = (C392750FLi) obj;
                Map<C0FLQ<?>, Object> map = c0flm.a;
                String str = c392750FLi.LIZ;
                if (str == null) {
                    str = ((C392750FLi) value).LIZ;
                }
                Function function = c392750FLi.LIZIZ;
                if (function == null) {
                    function = ((C392750FLi) value).LIZIZ;
                }
                map.put(key, new C392750FLi(str, function));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0091, code lost:
    
        r7 = null;
     */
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
    @Override // X.InterfaceC372140Ebh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJLJJLL(X.C372070Eba r10) {
        /*
            r9 = this;
            java.util.HashSet<X.0Ebb<?>> r0 = r9.q
            r0.add(r10)
            X.0FK7 r1 = r9.a
            boolean r0 = r1.f1548m
            if (r0 == 0) goto L9b
            X.0FK7 r7 = r1.e
            androidx.compose.ui.node.LayoutNode r6 = X.C0FK2.LJ(r9)
        L11:
            if (r6 == 0) goto L94
        L13:
            X.0FK5 r0 = r6.x
            X.0FK7 r0 = r0.LJ
            int r0 = r0.d
            r0 = r0 & 32
            r8 = 0
            if (r0 == 0) goto L84
        L1e:
            if (r7 == 0) goto L84
            int r0 = r7.c
            r0 = r0 & 32
            if (r0 == 0) goto L81
            r5 = r7
            r4 = r8
        L28:
            boolean r0 = r5 instanceof X.InterfaceC372140Ebh
            if (r0 == 0) goto L41
            X.0Ebh r5 = (X.InterfaceC372140Ebh) r5
            X.0Ebd r0 = r5.LJIJJLI()
            boolean r0 = r0.LIZ(r10)
            if (r0 == 0) goto L77
            X.0Ebd r0 = r5.LJIJJLI()
            java.lang.Object r0 = r0.LIZIZ(r10)
            return r0
        L41:
            int r0 = r5.c
            r0 = r0 & 32
            r3 = 1
            if (r0 == 0) goto L77
            boolean r0 = r5 instanceof X.C0FKA
            if (r0 == 0) goto L77
            r0 = r5
            X.0FKA r0 = (X.C0FKA) r0
            X.0FK7 r2 = r0.o
            r1 = 0
        L52:
            if (r2 == 0) goto L7c
            int r0 = r2.c
            r0 = r0 & 32
            if (r0 == 0) goto L5f
            int r1 = r1 + 1
            if (r1 != r3) goto L62
            r5 = r2
        L5f:
            X.0FK7 r2 = r2.f
            goto L52
        L62:
            if (r4 != 0) goto L6d
            X.0FLp r4 = new X.0FLp
            r0 = 16
            X.0FK7[] r0 = new X.C0FK7[r0]
            r4.<init>(r0)
        L6d:
            if (r5 == 0) goto L73
            r4.LIZIZ(r5)
            r5 = r8
        L73:
            r4.LIZIZ(r2)
            goto L5f
        L77:
            X.0FK7 r5 = X.C0FK2.LIZJ(r4)
            goto L7e
        L7c:
            if (r1 != r3) goto L77
        L7e:
            if (r5 == 0) goto L81
            goto L28
        L81:
            X.0FK7 r7 = r7.e
            goto L1e
        L84:
            androidx.compose.ui.node.LayoutNode r6 = r6.LJJI()
            if (r6 == 0) goto L94
            X.0FK5 r0 = r6.x
            if (r0 == 0) goto L91
            X.0FJr r7 = r0.LIZLLL
            goto L13
        L91:
            r7 = r8
            goto L11
        L94:
            kotlin.jvm.functions.Function0<T> r0 = r10.LIZ
            java.lang.Object r0 = r0.invoke()
            return r0
        L9b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitAncestors called on an unattached node"
            r0.toString()
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.BackwardsCompatNode.LJLJJLL(X.0Eba):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v32, types: [X.0FKN] */
    public final void LLFF(boolean z) {
        boolean z2;
        boolean z3;
        if (this.f1548m) {
            InterfaceC387150Ezu interfaceC387150Ezu = this.n;
            if ((this.c & 32) != 0) {
                if (interfaceC387150Ezu instanceof InterfaceC392510FKk) {
                    C0FK2.LJFF(this).LJI(new ALambdaS839S0100000_8(this, 46));
                }
                if (interfaceC387150Ezu instanceof InterfaceC388290F4e) {
                    InterfaceC388290F4e<?> interfaceC388290F4e = (InterfaceC388290F4e) interfaceC387150Ezu;
                    C388280F4d c388280F4d = this.p;
                    if (c388280F4d != null && c388280F4d.LIZ(interfaceC388290F4e.getKey())) {
                        c388280F4d.LIZ = interfaceC388290F4e;
                        ModifierLocalManager modifierLocalManager = C0FK2.LJFF(this).getModifierLocalManager();
                        C372070Eba<?> key = interfaceC388290F4e.getKey();
                        modifierLocalManager.LIZIZ.LIZIZ(this);
                        modifierLocalManager.LIZJ.LIZIZ(key);
                        modifierLocalManager.LIZ();
                    } else {
                        this.p = new C388280F4d(interfaceC388290F4e);
                        if (BackwardsCompatNodeKt.LIZ(this)) {
                            ModifierLocalManager modifierLocalManager2 = C0FK2.LJFF(this).getModifierLocalManager();
                            C372070Eba<?> key2 = interfaceC388290F4e.getKey();
                            modifierLocalManager2.LIZIZ.LIZIZ(this);
                            modifierLocalManager2.LIZJ.LIZIZ(key2);
                            modifierLocalManager2.LIZ();
                        }
                    }
                }
            }
            if ((this.c & 4) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                if (interfaceC387150Ezu instanceof InterfaceC392520FKl) {
                    this.o = true;
                }
                if (!z) {
                    C0FK2.LIZLLL(this, 2).LJZ();
                }
            }
            if ((this.c & 2) != 0) {
                if (BackwardsCompatNodeKt.LIZ(this)) {
                    NodeCoordinator nodeCoordinator = this.h;
                    Intrinsics.checkNotNull(nodeCoordinator);
                    ((C391870FHy) nodeCoordinator).H = this;
                    InterfaceC392340FJt interfaceC392340FJt = nodeCoordinator.A;
                    if (interfaceC392340FJt != null) {
                        interfaceC392340FJt.invalidate();
                    }
                }
                if (!z) {
                    C0FK2.LIZLLL(this, 2).LJZ();
                    C0FK2.LJ(this).LJJIJ();
                }
            }
            if (interfaceC387150Ezu instanceof InterfaceC387260F0f) {
                ((InterfaceC387260F0f) interfaceC387150Ezu).LJIIZILJ(C0FK2.LJ(this));
            }
            if ((this.c & 128) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                if ((interfaceC387150Ezu instanceof C0F09) && BackwardsCompatNodeKt.LIZ(this)) {
                    C0FK2.LJ(this).LJJIJ();
                }
                if (interfaceC387150Ezu instanceof InterfaceC392500FKj) {
                    this.r = null;
                    if (BackwardsCompatNodeKt.LIZ(this)) {
                        C0FK2.LJFF(this).LIZJ(new InterfaceC392460FKf() { // from class: X.0FKN
                            @Override // X.InterfaceC392460FKf
                            public final void LIZIZ() {
                                BackwardsCompatNode backwardsCompatNode = this.a;
                                if (backwardsCompatNode.r == null) {
                                    backwardsCompatNode.LJJJLL(C0FK2.LIZLLL(backwardsCompatNode, 128));
                                }
                            }
                        });
                    }
                }
            }
            if ((this.c & 256) != 0 && (interfaceC387150Ezu instanceof InterfaceC390450FCm) && BackwardsCompatNodeKt.LIZ(this)) {
                C0FK2.LJ(this).LJJIJ();
            }
            if (interfaceC387150Ezu instanceof C0FKY) {
                ((C0FKY) interfaceC387150Ezu).LJIIJJI().LIZ.LIZIZ(this);
            }
            int i = this.c;
            if ((i & 16) != 0 && (interfaceC387150Ezu instanceof InterfaceC392450FKe)) {
                ((InterfaceC392450FKe) interfaceC387150Ezu).LJI();
                throw null;
            }
            if ((i & 8) != 0) {
                C0FK2.LJFF(this).LJIILJJIL();
                return;
            }
            return;
        }
        "initializeModifier called on unattached node".toString();
        throw new IllegalStateException("initializeModifier called on unattached node");
    }

    @Override // X.InterfaceC390440FCl
    public final Object LJJIJLIJ(InterfaceC371120Ea3 interfaceC371120Ea3, Object obj) {
        InterfaceC387150Ezu interfaceC387150Ezu = this.n;
        Intrinsics.checkNotNull(interfaceC387150Ezu, "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier");
        return ((InterfaceC389080F7f) interfaceC387150Ezu).LJIIL();
    }

    @Override // X.C0FI0
    public final InterfaceC387300F0j LJ(InterfaceC387420F0v interfaceC387420F0v, C0F3U c0f3u, long j) {
        InterfaceC387150Ezu interfaceC387150Ezu = this.n;
        Intrinsics.checkNotNull(interfaceC387150Ezu, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((C0FKM) interfaceC387150Ezu).LJ(interfaceC387420F0v, c0f3u, j);
    }

    @Override // X.C0FI0
    public final int LJJJZ(C0F11 c0f11, C0F4Z c0f4z, int i) {
        InterfaceC387150Ezu interfaceC387150Ezu = this.n;
        Intrinsics.checkNotNull(interfaceC387150Ezu, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((C0FKM) interfaceC387150Ezu).LJIJJ(c0f4z, i);
    }

    @Override // X.InterfaceC373440Edn
    public final void LJJLI(C373510Edu c373510Edu, PointerEventPass pointerEventPass, long j) {
        InterfaceC387150Ezu interfaceC387150Ezu = this.n;
        Intrinsics.checkNotNull(interfaceC387150Ezu, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((InterfaceC392450FKe) interfaceC387150Ezu).LJI();
        throw null;
    }

    @Override // X.C0FI0
    public final int LJJLJ(C0F11 c0f11, C0F4Z c0f4z, int i) {
        InterfaceC387150Ezu interfaceC387150Ezu = this.n;
        Intrinsics.checkNotNull(interfaceC387150Ezu, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((C0FKM) interfaceC387150Ezu).LJIILIIL(c0f4z, i);
    }

    @Override // X.C0FI0
    public final int LJLIIL(C0F11 c0f11, C0F4Z c0f4z, int i) {
        InterfaceC387150Ezu interfaceC387150Ezu = this.n;
        Intrinsics.checkNotNull(interfaceC387150Ezu, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((C0FKM) interfaceC387150Ezu).LJIJ(c0f4z, i);
    }

    @Override // X.C0FI0
    public final int LJLILLLLZI(C0F11 c0f11, C0F4Z c0f4z, int i) {
        InterfaceC387150Ezu interfaceC387150Ezu = this.n;
        Intrinsics.checkNotNull(interfaceC387150Ezu, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((C0FKM) interfaceC387150Ezu).LJIILLIIL(c0f4z, i);
    }
}
