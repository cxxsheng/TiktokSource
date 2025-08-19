package androidx.compose.foundation.text.modifiers;

import X.AbstractC390430FCk;
import X.C0EYM;
import X.C0EZT;
import X.C0F11;
import X.C0F22;
import X.C0F3P;
import X.C0F3U;
import X.C0F42;
import X.C0F43;
import X.C0F47;
import X.C0F4Z;
import X.C0FBA;
import X.C0FCX;
import X.C0FD6;
import X.C0FHN;
import X.C0FHQ;
import X.C0FHU;
import X.C0FHY;
import X.C0FHZ;
import X.C0FI0;
import X.C0FI8;
import X.C0FI9;
import X.C0FIX;
import X.C0FK2;
import X.C0FK7;
import X.C0FKV;
import X.C0FLM;
import X.C0FLQ;
import X.C0FLS;
import X.C370530EXw;
import X.C372190Ebm;
import X.C385960Exz;
import X.C386400Eyh;
import X.C386410Eyi;
import X.C388910F6o;
import X.C390410FCi;
import X.C391630FHa;
import X.C391640FHb;
import X.C391700FHh;
import X.C391850FHw;
import X.C392750FLi;
import X.C392760FLj;
import X.InterfaceC370990EZq;
import X.InterfaceC371120Ea3;
import X.InterfaceC372460EcD;
import X.InterfaceC376370EiW;
import X.InterfaceC387300F0j;
import X.InterfaceC387420F0v;
import X.InterfaceC388360F4l;
import X.InterfaceC390010FAu;
import X.InterfaceC391670FHe;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.text.AndroidParagraph;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;

/* loaded from: classes54.dex */
public final class TextStringSimpleNode extends C0FK7 implements C0FI0, InterfaceC390010FAu, C0FKV {
    public String n;
    public C0FI8 o;
    public InterfaceC376370EiW p;
    public int q;
    public boolean r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f5067t;
    public C0FHU u;
    public Map<C0EZT, Integer> v;
    public C0FHY w;
    public Function1<? super List<C391700FHh>, Boolean> x;
    public final ParcelableSnapshotMutableState y;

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

    public final C0FHY LLFF() {
        if (this.w == null) {
            this.w = new C0FHY(this.n, this.o, this.p, this.q, this.r, this.s, this.f5067t);
        }
        C0FHY c0fhy = this.w;
        Intrinsics.checkNotNull(c0fhy);
        return c0fhy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C0FHY LLFFF(InterfaceC371120Ea3 interfaceC371120Ea3) {
        C0FHY c0fhy;
        C0FHZ c0fhz = (C0FHZ) this.y.getValue();
        if (c0fhz != null && c0fhz.LIZJ && (c0fhy = c0fhz.LIZLLL) != null) {
            c0fhy.LIZLLL(interfaceC371120Ea3);
            return c0fhy;
        }
        C0FHY c0fhyLLFF = LLFF();
        c0fhyLLFF.LIZLLL(interfaceC371120Ea3);
        return c0fhyLLFF;
    }

    @Override // X.InterfaceC390010FAu
    public final void LJIIIIZZ(InterfaceC370990EZq interfaceC370990EZq) {
        long jLIZIZ;
        if (!this.f1548m) {
            return;
        }
        AndroidParagraph androidParagraph = LLFF().LJIIIZ;
        if (androidParagraph != null) {
            InterfaceC372460EcD canvas = interfaceC370990EZq.LJJIJ().getCanvas();
            boolean z = LLFF().LJIIJ;
            if (z) {
                C370530EXw c370530EXwLIZ = C372190Ebm.LIZ(C0EYM.LIZIZ, C386410Eyi.LIZ((int) (LLFF().LJIIJJI >> 32), C0F47.LIZIZ(LLFF().LJIIJJI)));
                canvas.save();
                canvas.LJIIL(c370530EXwLIZ, 1);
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
                    androidParagraph.LJ(canvas, brush, alpha, c0fd6, c0fix, abstractC390430FCk, C0F3P.LIZIZ);
                } else {
                    C0FHU c0fhu = this.u;
                    if (c0fhu != null) {
                        jLIZIZ = c0fhu.LIZ();
                    } else {
                        jLIZIZ = C0FBA.LJII;
                    }
                    long j = C0FBA.LJII;
                    if (jLIZIZ == j) {
                        if (this.o.LIZIZ() != j) {
                            jLIZIZ = this.o.LIZIZ();
                        } else {
                            jLIZIZ = C0FBA.LIZIZ;
                        }
                    }
                    InterfaceC388360F4l.g4.getClass();
                    androidParagraph.LJII(canvas, jLIZIZ, c0fd6, c0fix, abstractC390430FCk, C0F3P.LIZIZ);
                }
                if (z) {
                    return;
                } else {
                    return;
                }
            } finally {
                if (z) {
                    canvas.restore();
                }
            }
        }
        "no paragraph".toString();
        throw new IllegalArgumentException("no paragraph");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0FKV
    public final void LJJZZIII(C0FLM c0flm) {
        Function1 aLambdaS892S0100000_8 = this.x;
        if (aLambdaS892S0100000_8 == null) {
            aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(this, 41);
            this.x = aLambdaS892S0100000_8;
        }
        C391850FHw c391850FHw = new C391850FHw(this.n);
        KProperty<Object>[] kPropertyArr = C0FLS.LIZ;
        c0flm.LIZ(SemanticsProperties.LJIJJ, CollectionsKt__CollectionsJVMKt.listOf(c391850FHw));
        C0FHZ c0fhz = (C0FHZ) this.y.getValue();
        if (c0fhz != null) {
            boolean z = c0fhz.LIZJ;
            C0FLQ<Boolean> c0flq = SemanticsProperties.LJIL;
            KProperty<Object>[] kPropertyArr2 = C0FLS.LIZ;
            Boolean boolValueOf = Boolean.valueOf(z);
            c0flq.getClass();
            c0flm.LIZ(c0flq, boolValueOf);
            C391850FHw c391850FHw2 = new C391850FHw(c0fhz.LIZIZ);
            C0FLQ<C391850FHw> c0flq2 = SemanticsProperties.LJIJJLI;
            c0flq2.getClass();
            c0flm.LIZ(c0flq2, c391850FHw2);
        }
        c0flm.LIZ(C392760FLj.LJIIIIZZ, new C392750FLi(null, new ALambdaS892S0100000_8(this, 42)));
        c0flm.LIZ(C392760FLj.LJIIIZ, new C392750FLi(null, new ALambdaS892S0100000_8(this, 43)));
        c0flm.LIZ(C392760FLj.LJIIJ, new C392750FLi(null, new ALambdaS839S0100000_8(this, 33)));
        c0flm.LIZ(C392760FLj.LIZ, new C392750FLi(null, aLambdaS892S0100000_8));
    }

    @Override // X.C0FI0
    public final int LJJJZ(C0F11 c0f11, C0F4Z c0f4z, int i) {
        return LLFFF(c0f11).LIZ(i, c0f11.getLayoutDirection());
    }

    @Override // X.C0FI0
    public final int LJLILLLLZI(C0F11 c0f11, C0F4Z c0f4z, int i) {
        return LLFFF(c0f11).LIZ(i, c0f11.getLayoutDirection());
    }

    @Override // X.C0FI0
    public final int LJJLJ(C0F11 c0f11, C0F4Z c0f4z, int i) {
        return C0FHQ.LIZ(LLFFF(c0f11).LJ(c0f11.getLayoutDirection()).LIZJ());
    }

    @Override // X.C0FI0
    public final int LJLIIL(C0F11 c0f11, C0F4Z c0f4z, int i) {
        return C0FHQ.LIZ(LLFFF(c0f11).LJ(c0f11.getLayoutDirection()).LIZIZ());
    }

    @Override // X.C0FI0
    public final InterfaceC387300F0j LJ(InterfaceC387420F0v interfaceC387420F0v, C0F3U c0f3u, long j) {
        boolean z;
        boolean z2;
        InterfaceC391670FHe interfaceC391670FHe;
        C0FHY c0fhyLLFFF = LLFFF(interfaceC387420F0v);
        LayoutDirection layoutDirection = interfaceC387420F0v.getLayoutDirection();
        boolean z3 = true;
        if (c0fhyLLFFF.LJI > 1) {
            C391640FHb c391640FHb = c0fhyLLFFF.LJIIL;
            C0FI8 c0fi8 = c0fhyLLFFF.LIZIZ;
            InterfaceC371120Ea3 interfaceC371120Ea3 = c0fhyLLFFF.LJIIIIZZ;
            Intrinsics.checkNotNull(interfaceC371120Ea3);
            C391640FHb c391640FHbLIZ = C391630FHa.LIZ(c391640FHb, layoutDirection, c0fi8, interfaceC371120Ea3, c0fhyLLFFF.LIZJ);
            c0fhyLLFFF.LJIIL = c391640FHbLIZ;
            j = c391640FHbLIZ.LIZ(c0fhyLLFFF.LJI, j);
        }
        AndroidParagraph androidParagraph = c0fhyLLFFF.LJIIIZ;
        if (androidParagraph == null || (interfaceC391670FHe = c0fhyLLFFF.LJIILIIL) == null || interfaceC391670FHe.LIZ() || layoutDirection != c0fhyLLFFF.LJIILJJIL || (!C0F43.LIZIZ(j, c0fhyLLFFF.LJIILL) && (C0F43.LJII(j) != C0F43.LJII(c0fhyLLFFF.LJIILL) || C0F43.LJI(j) < androidParagraph.getHeight() || androidParagraph.LIZLLL.LIZJ))) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (!C0F43.LIZIZ(j, c0fhyLLFFF.LJIILL)) {
                AndroidParagraph androidParagraph2 = c0fhyLLFFF.LJIIIZ;
                Intrinsics.checkNotNull(androidParagraph2);
                c0fhyLLFFF.LJIIJJI = C0F42.LIZJ(j, C386400Eyh.LIZ(C0FHQ.LIZ(Math.min(androidParagraph2.LJIILJJIL(), androidParagraph2.getWidth())), C0FHQ.LIZ(androidParagraph2.getHeight())));
                if (c0fhyLLFFF.LIZLLL == 3 || (((int) (r0 >> 32)) >= androidParagraph2.getWidth() && C0F47.LIZIZ(r0) >= androidParagraph2.getHeight())) {
                    z3 = false;
                }
                c0fhyLLFFF.LJIIJ = z3;
                c0fhyLLFFF.LJIILL = j;
            }
            z3 = false;
        } else {
            AndroidParagraph androidParagraphLIZIZ = c0fhyLLFFF.LIZIZ(j, layoutDirection);
            c0fhyLLFFF.LJIILL = j;
            c0fhyLLFFF.LJIIJJI = C0F42.LIZJ(j, C386400Eyh.LIZ(C0FHQ.LIZ(androidParagraphLIZIZ.getWidth()), C0FHQ.LIZ(androidParagraphLIZIZ.getHeight())));
            if (c0fhyLLFFF.LIZLLL != 3 && (((int) (r3 >> 32)) < androidParagraphLIZIZ.getWidth() || C0F47.LIZIZ(r3) < androidParagraphLIZIZ.getHeight())) {
                z2 = true;
            } else {
                z2 = false;
            }
            c0fhyLLFFF.LJIIJ = z2;
            c0fhyLLFFF.LJIIIZ = androidParagraphLIZIZ;
        }
        InterfaceC391670FHe interfaceC391670FHe2 = c0fhyLLFFF.LJIILIIL;
        if (interfaceC391670FHe2 != null) {
            interfaceC391670FHe2.LIZ();
        }
        AndroidParagraph androidParagraph3 = c0fhyLLFFF.LJIIIZ;
        Intrinsics.checkNotNull(androidParagraph3);
        long j2 = c0fhyLLFFF.LJIIJJI;
        if (z3) {
            C0FK2.LIZLLL(this, 2).LJZ();
            Map<C0EZT, Integer> linkedHashMap = this.v;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap<>(2);
            }
            linkedHashMap.put(AlignmentLineKt.LIZ, Integer.valueOf(MathKt__MathJVMKt.roundToInt(androidParagraph3.LIZLLL.LIZIZ(0))));
            linkedHashMap.put(AlignmentLineKt.LIZIZ, Integer.valueOf(MathKt__MathJVMKt.roundToInt(androidParagraph3.LJFF())));
            this.v = linkedHashMap;
        }
        int i = (int) (j2 >> 32);
        C0FCX c0fcxLJJI = c0f3u.LJJI(C0FHN.LIZIZ(i, C0F47.LIZIZ(j2)));
        int iLIZIZ = C0F47.LIZIZ(j2);
        Map<C0EZT, Integer> map = this.v;
        Intrinsics.checkNotNull(map);
        return interfaceC387420F0v.LJJIL(i, iLIZIZ, map, new ALambdaS892S0100000_8(c0fcxLJJI, 44));
    }

    public TextStringSimpleNode(String str, C0FI8 c0fi8, InterfaceC376370EiW interfaceC376370EiW, int i, boolean z, int i2, int i3, C0FHU c0fhu) {
        this.n = str;
        this.o = c0fi8;
        this.p = interfaceC376370EiW;
        this.q = i;
        this.r = z;
        this.s = i2;
        this.f5067t = i3;
        this.u = c0fhu;
        C388910F6o.LJIILIIL();
        this.y = C388910F6o.LJ(null, C385960Exz.LIZ);
    }
}
