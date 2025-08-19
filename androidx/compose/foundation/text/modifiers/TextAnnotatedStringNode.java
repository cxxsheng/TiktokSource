package androidx.compose.foundation.text.modifiers;

import X.AbstractC390430FCk;
import X.C0EYM;
import X.C0EZT;
import X.C0F11;
import X.C0F22;
import X.C0F3P;
import X.C0F47;
import X.C0F4Z;
import X.C0FBA;
import X.C0FD6;
import X.C0FHL;
import X.C0FHP;
import X.C0FHQ;
import X.C0FHU;
import X.C0FI0;
import X.C0FI8;
import X.C0FI9;
import X.C0FIF;
import X.C0FIX;
import X.C0FK7;
import X.C0FKV;
import X.C0FLM;
import X.C0FLQ;
import X.C0FLS;
import X.C370530EXw;
import X.C372190Ebm;
import X.C385960Exz;
import X.C386410Eyi;
import X.C388910F6o;
import X.C390410FCi;
import X.C391690FHg;
import X.C391700FHh;
import X.C391850FHw;
import X.C391860FHx;
import X.C392750FLi;
import X.C392760FLj;
import X.InterfaceC370990EZq;
import X.InterfaceC371120Ea3;
import X.InterfaceC372460EcD;
import X.InterfaceC376370EiW;
import X.InterfaceC388360F4l;
import X.InterfaceC390010FAu;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.semantics.SemanticsProperties;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes54.dex */
public final class TextAnnotatedStringNode extends C0FK7 implements C0FI0, InterfaceC390010FAu, C0FKV {
    public C0FHL A;
    public Function1<? super List<C391700FHh>, Boolean> B;
    public final ParcelableSnapshotMutableState C;
    public C391850FHw n;
    public C0FI8 o;
    public InterfaceC376370EiW p;
    public Function1<? super C391700FHh, Unit> q;
    public int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f5066t;
    public int u;
    public List<C391860FHx<C0FIF>> v;
    public Function1<? super List<C370530EXw>, Unit> w;
    public SelectionController x;
    public C0FHU y;
    public Map<C0EZT, Integer> z;

    @Override // X.C0FKV
    public final /* synthetic */ boolean LJIILLIIL() {
        return false;
    }

    @Override // X.InterfaceC390010FAu
    public final /* synthetic */ void LJJI() {
    }

    @Override // X.C0FKV
    public final /* synthetic */ boolean LJLJLLL() {
        return false;
    }

    public final C0FHL LLFFF() {
        if (this.A == null) {
            this.A = new C0FHL(this.n, this.o, this.p, this.r, this.s, this.f5066t, this.u, this.v);
        }
        C0FHL c0fhl = this.A;
        Intrinsics.checkNotNull(c0fhl);
        return c0fhl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C0FHL LLFII(InterfaceC371120Ea3 interfaceC371120Ea3) {
        C0FHL c0fhl;
        C0FHP c0fhp = (C0FHP) this.C.getValue();
        if (c0fhp != null && c0fhp.LIZJ && (c0fhl = c0fhp.LIZLLL) != null) {
            c0fhl.LIZJ(interfaceC371120Ea3);
            return c0fhl;
        }
        C0FHL c0fhlLLFFF = LLFFF();
        c0fhlLLFFF.LIZJ(interfaceC371120Ea3);
        return c0fhlLLFFF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0FKV
    public final void LJJZZIII(C0FLM c0flm) {
        Function1 aLambdaS892S0100000_8 = this.B;
        if (aLambdaS892S0100000_8 == null) {
            aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(this, 37);
            this.B = aLambdaS892S0100000_8;
        }
        C391850FHw c391850FHw = this.n;
        KProperty<Object>[] kPropertyArr = C0FLS.LIZ;
        c0flm.LIZ(SemanticsProperties.LJIJJ, CollectionsKt__CollectionsJVMKt.listOf(c391850FHw));
        C0FHP c0fhp = (C0FHP) this.C.getValue();
        if (c0fhp != null) {
            C391850FHw c391850FHw2 = c0fhp.LIZIZ;
            C0FLQ<C391850FHw> c0flq = SemanticsProperties.LJIJJLI;
            KProperty<Object>[] kPropertyArr2 = C0FLS.LIZ;
            c0flq.getClass();
            c0flm.LIZ(c0flq, c391850FHw2);
            boolean z = c0fhp.LIZJ;
            C0FLQ<Boolean> c0flq2 = SemanticsProperties.LJIL;
            Boolean boolValueOf = Boolean.valueOf(z);
            c0flq2.getClass();
            c0flm.LIZ(c0flq2, boolValueOf);
        }
        c0flm.LIZ(C392760FLj.LJIIIIZZ, new C392750FLi(null, new ALambdaS892S0100000_8(this, 38)));
        c0flm.LIZ(C392760FLj.LJIIIZ, new C392750FLi(null, new ALambdaS892S0100000_8(this, 39)));
        c0flm.LIZ(C392760FLj.LJIIJ, new C392750FLi(null, new ALambdaS839S0100000_8(this, 32)));
        c0flm.LIZ(C392760FLj.LIZ, new C392750FLi(null, aLambdaS892S0100000_8));
    }

    @Override // X.InterfaceC390010FAu
    public final void LJIIIIZZ(InterfaceC370990EZq interfaceC370990EZq) {
        boolean z;
        long jLIZIZ;
        if (!this.f1548m) {
            return;
        }
        SelectionController selectionController = this.x;
        if (selectionController != null && selectionController.b.LIZLLL().get(Long.valueOf(selectionController.a)) != null) {
            throw null;
        }
        InterfaceC372460EcD canvas = interfaceC370990EZq.LJJIJ().getCanvas();
        C391700FHh c391700FHh = LLFII(interfaceC370990EZq).LJIILIIL;
        if (c391700FHh != null) {
            C391690FHg c391690FHg = c391700FHh.LIZIZ;
            if (c391700FHh.LIZ() && this.r != 3) {
                z = true;
                long j = c391700FHh.LIZJ;
                C370530EXw c370530EXwLIZ = C372190Ebm.LIZ(C0EYM.LIZIZ, C386410Eyi.LIZ((int) (j >> 32), C0F47.LIZIZ(j)));
                canvas.save();
                canvas.LJIIL(c370530EXwLIZ, 1);
            } else {
                z = false;
            }
            try {
                C0FI9 c0fi9 = this.o.LIZ;
                C0FIX c0fix = c0fi9.LJIIL;
                if (c0fix == null) {
                    c0fix = C0FIX.LIZIZ;
                }
                C0FD6 c0fd6 = c0fi9.LJIILIIL;
                if (c0fd6 == null) {
                    c0fd6 = C0FD6.LIZLLL;
                }
                AbstractC390430FCk abstractC390430FCk = c0fi9.LJIILJJIL;
                if (abstractC390430FCk == null) {
                    abstractC390430FCk = C390410FCi.LIZ;
                }
                C0F22 brush = c0fi9.LIZ.getBrush();
                if (brush != null) {
                    float alpha = this.o.LIZ.LIZ.getAlpha();
                    InterfaceC388360F4l.g4.getClass();
                    c391690FHg.LIZIZ(canvas, brush, alpha, c0fd6, c0fix, abstractC390430FCk, C0F3P.LIZIZ);
                } else {
                    C0FHU c0fhu = this.y;
                    if (c0fhu != null) {
                        jLIZIZ = c0fhu.LIZ();
                    } else {
                        jLIZIZ = C0FBA.LJII;
                    }
                    long j2 = C0FBA.LJII;
                    if (jLIZIZ == j2) {
                        if (this.o.LIZIZ() != j2) {
                            jLIZIZ = this.o.LIZIZ();
                        } else {
                            jLIZIZ = C0FBA.LIZIZ;
                        }
                    }
                    InterfaceC388360F4l.g4.getClass();
                    c391690FHg.LIZ(canvas, jLIZIZ, c0fd6, c0fix, abstractC390430FCk, C0F3P.LIZIZ);
                }
                List<C391860FHx<C0FIF>> list = this.v;
                if (list != null && !list.isEmpty()) {
                    interfaceC370990EZq.LJJJJIZL();
                    return;
                }
                return;
            } finally {
                if (z) {
                    canvas.restore();
                }
            }
        }
        throw new IllegalStateException("You must call layoutWithConstraints first");
    }

    @Override // X.C0FI0
    public final int LJJJZ(C0F11 c0f11, C0F4Z c0f4z, int i) {
        return LLFII(c0f11).LIZ(i, c0f11.getLayoutDirection());
    }

    @Override // X.C0FI0
    public final int LJLILLLLZI(C0F11 c0f11, C0F4Z c0f4z, int i) {
        return LLFII(c0f11).LIZ(i, c0f11.getLayoutDirection());
    }

    @Override // X.C0FI0
    public final int LJJLJ(C0F11 c0f11, C0F4Z c0f4z, int i) {
        return C0FHQ.LIZ(LLFII(c0f11).LIZLLL(c0f11.getLayoutDirection()).LIZJ());
    }

    @Override // X.C0FI0
    public final int LJLIIL(C0F11 c0f11, C0F4Z c0f4z, int i) {
        return C0FHQ.LIZ(LLFII(c0f11).LIZLLL(c0f11.getLayoutDirection()).LIZIZ());
    }

    public final boolean LLFZ(Function1<? super C391700FHh, Unit> function1, Function1<? super List<C370530EXw>, Unit> function12, SelectionController selectionController) {
        boolean z;
        if (!Intrinsics.areEqual(this.q, function1)) {
            this.q = function1;
            z = true;
        } else {
            z = false;
        }
        if (!Intrinsics.areEqual(this.w, function12)) {
            this.w = function12;
            z = true;
        }
        if (!Intrinsics.areEqual(this.x, selectionController)) {
            this.x = selectionController;
            return true;
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0060  */
    @Override // X.C0FI0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC387300F0j LJ(X.InterfaceC387420F0v r10, X.C0F3U r11, long r12) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode.LJ(X.0F0v, X.0F3U, long):X.0F0j");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLFF(boolean r10, boolean r11, boolean r12, boolean r13) {
        /*
            r9 = this;
            boolean r0 = r9.f1548m
            if (r0 != 0) goto L5
            return
        L5:
            if (r11 != 0) goto Ld
            if (r10 == 0) goto L16
            kotlin.jvm.functions.Function1<? super java.util.List<X.0FHh>, java.lang.Boolean> r0 = r9.B
            if (r0 == 0) goto L16
        Ld:
            androidx.compose.ui.node.LayoutNode r0 = X.C0FK2.LJ(r9)
            r0.LJJIJIIJI()
            if (r11 != 0) goto L1a
        L16:
            if (r12 != 0) goto L1a
            if (r13 == 0) goto L52
        L1a:
            X.0FHL r8 = r9.LLFFF()
            X.0FHw r7 = r9.n
            X.0FI8 r6 = r9.o
            X.0EiW r5 = r9.p
            int r4 = r9.r
            boolean r3 = r9.s
            int r2 = r9.f5066t
            int r1 = r9.u
            java.util.List<X.0FHx<X.0FIF>> r0 = r9.v
            r8.LIZ = r7
            r8.LIZIZ = r6
            r8.LIZJ = r5
            r8.LIZLLL = r4
            r8.LJ = r3
            r8.LJFF = r2
            r8.LJI = r1
            r8.LJII = r0
            r0 = 0
            r8.LJIIJJI = r0
            r8.LJIILIIL = r0
            r0 = -1
            r8.LJIILL = r0
            r8.LJIILJJIL = r0
            androidx.compose.ui.node.LayoutNode r0 = X.C0FK2.LJ(r9)
            r0.LJJIJ()
            X.C0FG0.LIZ(r9)
        L52:
            if (r10 == 0) goto L57
            X.C0FG0.LIZ(r9)
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode.LLFF(boolean, boolean, boolean, boolean):void");
    }

    public final boolean LLI(C0FI8 c0fi8, List<C391860FHx<C0FIF>> list, int i, int i2, boolean z, InterfaceC376370EiW interfaceC376370EiW, int i3) {
        boolean z2 = !this.o.LIZJ(c0fi8);
        this.o = c0fi8;
        if (!Intrinsics.areEqual(this.v, list)) {
            this.v = list;
            z2 = true;
        }
        if (this.u != i) {
            this.u = i;
            z2 = true;
        }
        if (this.f5066t != i2) {
            this.f5066t = i2;
            z2 = true;
        }
        if (this.s != z) {
            this.s = z;
            z2 = true;
        }
        if (!Intrinsics.areEqual(this.p, interfaceC376370EiW)) {
            this.p = interfaceC376370EiW;
            z2 = true;
        }
        if (this.r == i3) {
            return z2;
        }
        this.r = i3;
        return true;
    }

    public TextAnnotatedStringNode(C391850FHw c391850FHw, C0FI8 c0fi8, InterfaceC376370EiW interfaceC376370EiW, Function1 function1, int i, boolean z, int i2, int i3, List list, Function1 function12, SelectionController selectionController, C0FHU c0fhu) {
        this.n = c391850FHw;
        this.o = c0fi8;
        this.p = interfaceC376370EiW;
        this.q = function1;
        this.r = i;
        this.s = z;
        this.f5066t = i2;
        this.u = i3;
        this.v = list;
        this.w = function12;
        this.x = selectionController;
        this.y = c0fhu;
        C388910F6o.LJIILIIL();
        this.C = C388910F6o.LJ(null, C385960Exz.LIZ);
    }
}
