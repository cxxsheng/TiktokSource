package androidx.compose.runtime;

import X.AbstractC2386651IOe;
import X.AbstractC2386741IOn;
import X.C0F5S;
import X.C0F5X;
import X.C0FH9;
import X.C0FQQ;
import X.C0FQT;
import X.C0FRQ;
import X.C0FTN;
import X.C181X;
import X.C1992807kZ;
import X.C1GOJ;
import X.C1ION;
import X.C1IOS;
import X.C1IOU;
import X.C1IOV;
import X.C1IOX;
import X.C1IOZ;
import X.C1IP1;
import X.C1IP6;
import X.C1IP8;
import X.C1IPD;
import X.C1IPG;
import X.C1IPH;
import X.C1IPK;
import X.C1IPN;
import X.C1IPO;
import X.C1IPR;
import X.C1IPS;
import X.C1IPT;
import X.C1IPU;
import X.C1IPX;
import X.C212592181j;
import X.C21688619nd;
import X.C2236411CYi;
import X.C2236421CYj;
import X.C2305101F4n;
import X.C2355511H2k;
import X.C2386641IOd;
import X.C2386671IOg;
import X.C2386681IOh;
import X.C2386691IOi;
import X.C2386701IOj;
import X.C2386751IOo;
import X.C2386781IOr;
import X.C2386791IOs;
import X.C2386801IOt;
import X.C2386821IOv;
import X.C2386851IOy;
import X.C2386861IOz;
import X.C391600FGx;
import X.C393570FOm;
import X.InterfaceC2386311IMw;
import X.InterfaceC2386321IMx;
import X.InterfaceC394000FQd;
import androidx.collection.MutableIntIntMap;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.collection.IdentityArraySet;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.tooling.InspectionTablesKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS584S0200000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes49.dex */
public final class ComposerImpl implements C0F5S {
    public final C1IP8<?> LIZIZ;
    public final AbstractC2386651IOe LIZJ;
    public final C1IOS LIZLLL;
    public final Set<InterfaceC2386311IMw> LJ;
    public final C1IOX LJFF;
    public final C1IOX LJI;
    public final C0FQQ LJII;
    public Pending LJIIIZ;
    public int LJIIJ;
    public int LJIIL;
    public int[] LJIILJJIL;
    public MutableIntIntMap LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public C2355511H2k<C0FRQ> LJIJJLI;
    public boolean LJIL;
    public boolean LJJI;
    public int LJJII;
    public int LJJIII;
    public boolean LJJIIJ;
    public boolean LJJIIZI;
    public C2386681IOh LJJIJ;
    public C1IOS LJJIJIIJI;
    public C2386701IOj LJJIJIIJIL;
    public boolean LJJIJIL;
    public C0FRQ LJJIJL;
    public C1IOX LJJIJLIJ;
    public final C2386671IOg LJJIL;
    public C1GOJ LJJIZ;
    public C1IPS LJJJ;
    public boolean LJJJI;
    public int LJJJIL;
    public final C21688619nd<Pending> LJIIIIZZ = new C21688619nd<>();
    public final C1IPN LJIIJJI = new C1IPN();
    public final C1IPN LJIILIIL = new C1IPN();
    public final List<C1IPK> LJIJ = new ArrayList();
    public final C1IPN LJIJI = new C1IPN();
    public C0FRQ LJIJJ = C181X.d;
    public final C1IPN LJJ = new C1IPN();
    public int LJJIFFI = -1;
    public final C1IPU LJJIIJZLJL = new InterfaceC394000FQd() { // from class: X.1IPU
        @Override // X.InterfaceC394000FQd
        public final void done() {
            ComposerImpl composerImpl = this.LIZ;
            composerImpl.LJJII--;
        }

        @Override // X.InterfaceC394000FQd
        public final void start() {
            this.LIZ.LJJII++;
        }
    };
    public final C21688619nd<C1IOV> LJJIIZ = new C21688619nd<>();

    @Override // X.C0F5S
    public final boolean LJIIL() {
        return this.LJJJI;
    }

    @Override // X.C0F5S
    public final C1IP8<?> LJIL() {
        return this.LIZIZ;
    }

    @Override // X.C0F5S
    public final int LJJ() {
        return this.LJJJIL;
    }

    @Override // X.C0F5S
    public final C1IOS LJJIJ() {
        return this.LIZLLL;
    }

    @Override // X.C0F5S
    public final void LIZIZ() {
        this.LJIILLIIL = true;
        this.LJJIIJ = true;
    }

    @Override // X.C0F5S
    public final C1IOV LIZJ() {
        return LJJJJZI();
    }

    @Override // X.C0F5S
    public final C0FRQ LJIIIZ() {
        return LJJIZ();
    }

    @Override // X.C0F5S
    public final void LJIILL() {
        LJJJJ(false);
    }

    @Override // X.C0F5S
    public final void LJIJJ() {
        LJJJJ(true);
    }

    @Override // X.C0F5S
    public final CoroutineContext LJJIIZI() {
        return this.LIZJ.LJII();
    }

    @Override // X.C0F5S
    public final void LJJIJIIJI() {
        LJJJJ(false);
    }

    public final void LJJLIL() {
        LJJLIIJ(-127, null, 0, null);
    }

    @Override // X.C0F5S
    public final void LJIIJ() {
        LJJLIIJ(125, null, 2, null);
        this.LJIIZILJ = true;
    }

    public final C0FRQ LJJIZ() {
        C0FRQ c0frq = this.LJJIJL;
        if (c0frq != null) {
            return c0frq;
        }
        return LJJJ(this.LJJIJ.LJIIIIZZ);
    }

    public final int LJJJJZ() {
        if (this.LJJJI) {
            return -this.LJJIJIIJIL.LJIJI;
        }
        return this.LJJIJ.LJIIIIZZ;
    }

    @Override // X.C0F5S
    public final void LJI() {
        if (this.LJJI && this.LJJIJ.LJIIIIZZ == this.LJJIFFI) {
            this.LJJIFFI = -1;
            this.LJJI = false;
        }
        LJJJJ(false);
    }

    @Override // X.C0F5S
    public final boolean LJIIZILJ() {
        C1IOV c1iovLJJJJZI;
        if (this.LJJJI || this.LJJI || this.LJIL || (c1iovLJJJJZI = LJJJJZI()) == null || (c1iovLJJJJZI.LIZ & 8) != 0) {
            return false;
        }
        return true;
    }

    public final void LJJIL() {
        C2386691IOi.LJII(this.LJJIJIIJIL.LJIJJ);
        C1IOS c1ios = new C1IOS();
        this.LJJIJIIJI = c1ios;
        C2386701IOj c2386701IOjLJ = c1ios.LJ();
        c2386701IOjLJ.LIZLLL();
        this.LJJIJIIJIL = c2386701IOjLJ;
    }

    public final void LJJJJI() {
        LJJJJ(false);
        C1IOV c1iovLJJJJZI = LJJJJZI();
        if (c1iovLJJJJZI != null) {
            int i = c1iovLJJJJZI.LIZ;
            if ((i & 1) != 0) {
                c1iovLJJJJZI.LIZ = i | 2;
            }
        }
    }

    public final void LJJJJIZL() {
        boolean z = false;
        LJJJJ(false);
        LJJJJ(false);
        if (this.LJJ.LIZ() != 0) {
            z = true;
        }
        this.LJIL = z;
        this.LJJIJL = null;
    }

    public final void LJJJJJ() {
        boolean z = false;
        LJJJJ(false);
        LJJJJ(false);
        if (this.LJJ.LIZ() != 0) {
            z = true;
        }
        this.LJIL = z;
        this.LJJIJL = null;
    }

    public final boolean LJJJLIIL() {
        C1IOV c1iovLJJJJZI;
        if (!LJIIZILJ() || this.LJIL || ((c1iovLJJJJZI = LJJJJZI()) != null && (c1iovLJJJJZI.LIZ & 4) != 0)) {
            return true;
        }
        return false;
    }

    public final void LJJLIIIJLLLLLLLZ() {
        int iLJFF;
        C2386681IOh c2386681IOh = this.LJJIJ;
        int i = c2386681IOh.LJIIIIZZ;
        if (i >= 0) {
            iLJFF = C2386821IOv.LJFF(i, c2386681IOh.LIZIZ);
        } else {
            iLJFF = 0;
        }
        this.LJIIL = iLJFF;
        this.LJJIJ.LJIILLIIL();
    }

    public final void LJLJJI() {
        if (!this.LJIIZILJ) {
            return;
        }
        "A call to createNode(), emitNode() or useNode() expected".toString();
        C2386691IOi.LIZIZ("A call to createNode(), emitNode() or useNode() expected");
        throw null;
    }

    @Override // X.C0F5S
    public final Object LJII() {
        if (this.LJJJI) {
            LJLJJI();
            C0F5S.LIZ.getClass();
            return C0F5X.LIZIZ;
        }
        Object objLJIIIZ = this.LJJIJ.LJIIIZ();
        if (this.LJJI && !(objLJIIIZ instanceof C1IPX)) {
            C0F5S.LIZ.getClass();
            return C0F5X.LIZIZ;
        }
        if (!(objLJIIIZ instanceof C1IPT)) {
            return objLJIIIZ;
        }
        return ((C1IPT) objLJIIIZ).LIZ;
    }

    @Override // X.C0F5S
    public final void LJIJ() {
        if (this.LJIIL == 0) {
            C1IOV c1iovLJJJJZI = LJJJJZI();
            if (c1iovLJJJJZI != null) {
                c1iovLJJJJZI.LIZ |= 16;
            }
            if (((ArrayList) this.LJIJ).isEmpty()) {
                LJJLIIIJLLLLLLLZ();
                return;
            } else {
                LJJLIIIIJ();
                return;
            }
        }
        "No nodes can be emitted before calling skipAndEndGroup".toString();
        C2386691IOi.LIZIZ("No nodes can be emitted before calling skipAndEndGroup");
        throw null;
    }

    public final void LJJIJL() {
        this.LJIIIZ = null;
        this.LJIIJ = 0;
        this.LJIIL = 0;
        this.LJJJIL = 0;
        this.LJIIZILJ = false;
        C2386671IOg c2386671IOg = this.LJJIL;
        c2386671IOg.LIZJ = false;
        c2386671IOg.LIZLLL.LIZIZ = 0;
        c2386671IOg.LJFF = 0;
        this.LJJIIZ.LIZ.clear();
        this.LJIILJJIL = null;
        this.LJIILL = null;
    }

    public final C1IOV LJJJJZI() {
        C21688619nd<C1IOV> c21688619nd = this.LJJIIZ;
        if (this.LJJII == 0 && (!c21688619nd.LIZ.isEmpty())) {
            return c21688619nd.LIZ.get(r1.size() - 1);
        }
        return null;
    }

    public final Object LJJJZ() {
        if (this.LJJJI) {
            LJLJJI();
            C0F5S.LIZ.getClass();
            return C0F5X.LIZIZ;
        }
        Object objLJIIIZ = this.LJJIJ.LJIIIZ();
        if (!this.LJJI || (objLJIIIZ instanceof C1IPX)) {
            return objLJIIIZ;
        }
        C0F5S.LIZ.getClass();
        return C0F5X.LIZIZ;
    }

    public final void LJJLIIIJ() {
        LJJLIIIJJIZ(this.LJJIJ.LJI);
        C2386671IOg c2386671IOg = this.LJJIL;
        c2386671IOg.LJII(false);
        c2386671IOg.LJIIIIZZ();
        c2386671IOg.LIZIZ.LIZ.LJ(new AbstractC2386741IOn() { // from class: X.1IPM
            @Override // X.AbstractC2386741IOn
            public final void LIZ(C1IP2 c1ip2, C1IP8 c1ip8, C2386701IOj c2386701IOj, C2386301IMv c2386301IMv) {
                C2386691IOi.LJ(c2386701IOj, c2386301IMv);
            }
        });
        int i = c2386671IOg.LJFF;
        C2386681IOh c2386681IOh = c2386671IOg.LIZ.LJJIJ;
        c2386671IOg.LJFF = i + C2386821IOv.LIZJ(c2386681IOh.LJI, c2386681IOh.LIZIZ);
    }

    @Override // X.C0F5S
    public final void LJFF() {
        if (this.LJIIZILJ) {
            this.LJIIZILJ = false;
            if (!this.LJJJI) {
                C2386681IOh c2386681IOh = this.LJJIJ;
                Object objLJIIJ = c2386681IOh.LJIIJ(c2386681IOh.LJIIIIZZ);
                this.LJJIL.LJII.LIZ.add(objLJIIJ);
                if (this.LJJI && (objLJIIJ instanceof InterfaceC2386321IMx)) {
                    C2386671IOg c2386671IOg = this.LJJIL;
                    c2386671IOg.LJFF();
                    C1IOX c1iox = c2386671IOg.LIZIZ;
                    c1iox.getClass();
                    c1iox.LIZ.LJ(new AbstractC2386741IOn() { // from class: X.1IPC
                        @Override // X.AbstractC2386741IOn
                        public final void LIZ(C1IP2 c1ip2, C1IP8 c1ip8, C2386701IOj c2386701IOj, C2386301IMv c2386301IMv) {
                            Object current = c1ip8.getCurrent();
                            Intrinsics.checkNotNull(current, "null cannot be cast to non-null type androidx.compose.runtime.ComposeNodeLifecycleCallback");
                            ((InterfaceC2386321IMx) current).LJ();
                        }
                    });
                    return;
                }
                return;
            }
            "useNode() called while inserting".toString();
            C2386691IOi.LIZIZ("useNode() called while inserting");
            throw null;
        }
        "A call to createNode(), emitNode() or useNode() expected was not expected".toString();
        C2386691IOi.LIZIZ("A call to createNode(), emitNode() or useNode() expected was not expected");
        throw null;
    }

    public final void LJJIJIIJIL() {
        LJJIJL();
        this.LJIIIIZZ.LIZ.clear();
        this.LJIIJJI.LIZIZ = 0;
        this.LJIILIIL.LIZIZ = 0;
        this.LJIJI.LIZIZ = 0;
        this.LJJ.LIZIZ = 0;
        this.LJIJJLI = null;
        C2386681IOh c2386681IOh = this.LJJIJ;
        if (!c2386681IOh.LJFF) {
            c2386681IOh.LIZJ();
        }
        C2386701IOj c2386701IOj = this.LJJIJIIJIL;
        if (!c2386701IOj.LJIJJ) {
            c2386701IOj.LIZLLL();
        }
        C1IPS c1ips = this.LJJJ;
        c1ips.LIZIZ.LIZ();
        c1ips.LIZ.LIZ();
        LJJIL();
        this.LJJJIL = 0;
        this.LJJII = 0;
        this.LJIIZILJ = false;
        this.LJJJI = false;
        this.LJJI = false;
        this.LJJIIZI = false;
        this.LJJIFFI = -1;
    }

    public final C2386641IOd LJJIJIL() {
        C1IPR c1ipr;
        C1IOU c1iou;
        LJJLJ(206, C2386691IOi.LJ);
        if (this.LJJJI) {
            C2386701IOj.LJIJ(this.LJJIJIIJIL);
        }
        Object objLJJJZ = LJJJZ();
        C1IOZ c1ioz = null;
        if (!(objLJJJZ instanceof C1IPR) || (c1ipr = (C1IPR) objLJJJZ) == null) {
            int i = this.LJJJIL;
            boolean z = this.LJIILLIIL;
            boolean z2 = this.LJJIIJ;
            C0FQQ c0fqq = this.LJII;
            if ((c0fqq instanceof C1IOU) && (c1iou = (C1IOU) c0fqq) != null) {
                c1ioz = c1iou.q;
            }
            c1ipr = new C1IPR(new C2386641IOd(this, i, z, z2, c1ioz));
            LJLILLLLZI(c1ipr);
        }
        c1ipr.a.LJFF.setValue(LJJIZ());
        LJJJJ(false);
        return c1ipr.a;
    }

    public final void LJJJJL() {
        boolean z = false;
        LJJJJ(false);
        this.LIZJ.LIZJ();
        LJJJJ(false);
        C2386671IOg c2386671IOg = this.LJJIL;
        if (c2386671IOg.LIZJ) {
            c2386671IOg.LJII(false);
            c2386671IOg.LJII(false);
            c2386671IOg.LIZIZ.LIZ.LJ(C1IPO.LIZJ);
            c2386671IOg.LIZJ = false;
        }
        C2386671IOg c2386671IOg2 = this.LJJIL;
        c2386671IOg2.LJFF();
        if (c2386671IOg2.LIZLLL.LIZIZ == 0) {
            z = true;
        }
        if (z) {
            if (this.LJIIIIZZ.LIZ.isEmpty()) {
                LJJIJL();
                this.LJJIJ.LIZJ();
                return;
            } else {
                "Start/end imbalance".toString();
                C2386691IOi.LIZIZ("Start/end imbalance");
                throw null;
            }
        }
        "Missed recording an endGroup()".toString();
        C2386691IOi.LIZIZ("Missed recording an endGroup()");
        throw null;
    }

    public final void LJJLIIIJLJLI() {
        Object objLJIIL;
        if (((ArrayList) this.LJIJ).isEmpty()) {
            this.LJIIL += this.LJJIJ.LJIILL();
            return;
        }
        C2386681IOh c2386681IOh = this.LJJIJ;
        int iLJFF = c2386681IOh.LJFF();
        int i = c2386681IOh.LJI;
        if (i < c2386681IOh.LJII) {
            objLJIIL = c2386681IOh.LJIIL(i, c2386681IOh.LIZIZ);
        } else {
            objLJIIL = null;
        }
        Object objLJ = c2386681IOh.LJ();
        LJL(iLJFF, objLJIIL, objLJ);
        LJJZ(null, C2386821IOv.LIZLLL(c2386681IOh.LJI, c2386681IOh.LIZIZ));
        LJJLIIIIJ();
        c2386681IOh.LIZLLL();
        LJLI(iLJFF, objLJIIL, objLJ);
    }

    public final void LJJZZI() {
        this.LJJIJ = this.LIZLLL.LIZLLL();
        LJJLIIJ(100, null, 0, null);
        this.LIZJ.LJIILL();
        this.LJIJJ = this.LIZJ.LJFF();
        this.LJJ.LIZIZ(this.LJIL ? 1 : 0);
        this.LJIL = LJIIJJI(this.LJIJJ);
        this.LJJIJL = null;
        if (!this.LJIILLIIL) {
            this.LJIILLIIL = this.LIZJ.LIZLLL();
        }
        if (!this.LJJIIJ) {
            this.LJJIIJ = this.LIZJ.LJ();
        }
        Set<Object> set = (Set) C212592181j.LIZ(this.LJIJJ, InspectionTablesKt.LIZ);
        if (set != null) {
            set.add(this.LIZLLL);
            this.LIZJ.LJIIL(set);
        }
        LJJLIIJ(this.LIZJ.LJI(), null, 0, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1IOV LJJJJJL() {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.LJJJJJL():X.1IOV");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01c2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIIJ() {
        /*
            Method dump skipped, instructions count: 537
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.LJJLIIIIJ():void");
    }

    @Override // X.C0F5S
    public final void LJIILJJIL(int i) {
        LJJLIIJ(i, null, 0, null);
    }

    @Override // X.C0F5S
    public final void LIZ(C0FTN c0ftn) {
        C1IOV c1iov;
        if ((c0ftn instanceof C1IOV) && (c1iov = (C1IOV) c0ftn) != null) {
            c1iov.LIZ |= 1;
        }
    }

    @Override // X.C0F5S
    public final boolean LIZLLL(Object obj) {
        if (LJJJZ() != obj) {
            LJLILLLLZI(obj);
            return true;
        }
        return false;
    }

    @Override // X.C0F5S
    public final Object LJIILLIIL(C0FH9 c0fh9) {
        return C212592181j.LIZ(LJJIZ(), c0fh9);
    }

    public final void LJJLIIIJJIZ(int i) {
        LJJLIIIJL(this, i, false, 0);
        this.LJJIL.LJI();
    }

    @Override // X.C0F5S
    public final boolean LJIIJJI(Object obj) {
        if (!Intrinsics.areEqual(LJJJZ(), obj)) {
            LJLILLLLZI(obj);
            return true;
        }
        return false;
    }

    @Override // X.C0F5S
    public final boolean LJJII(boolean z) {
        Object objLJJJZ = LJJJZ();
        if ((objLJJJZ instanceof Boolean) && z == ((Boolean) objLJJJZ).booleanValue()) {
            return false;
        }
        LJLILLLLZI(Boolean.valueOf(z));
        return true;
    }

    @Override // X.C0F5S
    public final boolean LJJIII(float f) {
        Object objLJJJZ = LJJJZ();
        if ((objLJJJZ instanceof Float) && f == ((Number) objLJJJZ).floatValue()) {
            return false;
        }
        LJLILLLLZI(Float.valueOf(f));
        return true;
    }

    @Override // X.C0F5S
    public final boolean LJJIIJ(int i) {
        Object objLJJJZ = LJJJZ();
        if ((objLJJJZ instanceof Integer) && i == ((Number) objLJJJZ).intValue()) {
            return false;
        }
        LJLILLLLZI(Integer.valueOf(i));
        return true;
    }

    @Override // X.C0F5S
    public final boolean LJJIIJZLJL(long j) {
        Object objLJJJZ = LJJJZ();
        if ((objLJJJZ instanceof Long) && j == ((Number) objLJJJZ).longValue()) {
            return false;
        }
        LJLILLLLZI(Long.valueOf(j));
        return true;
    }

    public final void LJJLIIIJILLIZJL(C0FRQ c0frq) {
        C2355511H2k<C0FRQ> c2355511H2k = this.LJIJJLI;
        if (c2355511H2k == null) {
            c2355511H2k = new C2355511H2k<>(0);
            this.LJIJJLI = c2355511H2k;
        }
        c2355511H2k.LIZ.put(this.LJJIJ.LJI, c0frq);
    }

    @Override // X.C0F5S
    public final void LJIJI(boolean z) {
        if (this.LJIIL == 0) {
            if (!this.LJJJI) {
                if (!z) {
                    LJJLIIIJLLLLLLLZ();
                    return;
                }
                C2386681IOh c2386681IOh = this.LJJIJ;
                int i = c2386681IOh.LJI;
                int i2 = c2386681IOh.LJII;
                C2386671IOg c2386671IOg = this.LJJIL;
                c2386671IOg.LJII(false);
                c2386671IOg.LIZIZ.LIZ.LJ(new AbstractC2386741IOn() { // from class: X.1IPL
                    @Override // X.AbstractC2386741IOn
                    public final void LIZ(C1IP2 c1ip2, C1IP8 c1ip8, C2386701IOj c2386701IOj, C2386301IMv c2386301IMv) {
                        C2386691IOi.LIZJ(c2386701IOj, c2386301IMv);
                    }
                });
                C2386691IOi.LJI(i, i2, this.LJIJ);
                this.LJJIJ.LJIILLIIL();
                return;
            }
            return;
        }
        "No nodes can be emitted before calling dactivateToEndGroup".toString();
        C2386691IOi.LIZIZ("No nodes can be emitted before calling dactivateToEndGroup");
        throw null;
    }

    @Override // X.C0F5S
    public final void LJJIFFI(Object obj) {
        if (!this.LJJJI && this.LJJIJ.LJFF() == 207 && !Intrinsics.areEqual(this.LJJIJ.LJ(), obj) && this.LJJIFFI < 0) {
            this.LJJIFFI = this.LJJIJ.LJI;
            this.LJJI = true;
        }
        LJJLIIJ(207, null, 0, obj);
    }

    public final void LJJJJLI(int i) {
        if (i < 0) {
            int i2 = -i;
            C2386701IOj c2386701IOj = this.LJJIJIIJIL;
            while (true) {
                int i3 = c2386701IOj.LJIJI;
                if (i3 > i2) {
                    LJJJJ(c2386701IOj.LJIIZILJ(i3));
                } else {
                    return;
                }
            }
        } else {
            if (this.LJJJI) {
                C2386701IOj c2386701IOj2 = this.LJJIJIIJIL;
                while (this.LJJJI) {
                    LJJJJ(c2386701IOj2.LJIIZILJ(c2386701IOj2.LJIJI));
                }
            }
            C2386681IOh c2386681IOh = this.LJJIJ;
            while (true) {
                int i4 = c2386681IOh.LJIIIIZZ;
                if (i4 > i) {
                    LJJJJ(c2386681IOh.LJIIIIZZ(i4));
                } else {
                    return;
                }
            }
        }
    }

    public final boolean LJJL(C1ION<C1IOV, IdentityArraySet<Object>> c1ion) {
        if (this.LJFF.LIZIZ()) {
            if (c1ion.LIZJ <= 0 && !(!((ArrayList) this.LJIJ).isEmpty())) {
                return false;
            }
            LJJJI(c1ion, null);
            if (this.LJFF.LIZ.LIZIZ == 0) {
                return false;
            }
            return true;
        }
        "Expected applyChanges() to have been called".toString();
        C2386691IOi.LIZIZ("Expected applyChanges() to have been called");
        throw null;
    }

    public final int LJLJI(int i) {
        int i2;
        if (i < 0) {
            MutableIntIntMap mutableIntIntMap = this.LJIILL;
            if (mutableIntIntMap == null || !mutableIntIntMap.contains(i)) {
                return 0;
            }
            return mutableIntIntMap.get(i);
        }
        int[] iArr = this.LJIILJJIL;
        if (iArr != null && (i2 = iArr[i]) >= 0) {
            return i2;
        }
        return this.LJJIJ.LJIIJJI(i);
    }

    @Override // X.C0F5S
    public final void LJIILIIL(Object obj) {
        if (obj instanceof InterfaceC2386311IMw) {
            if (this.LJJJI) {
                C2386751IOo c2386751IOo = this.LJJIL.LIZIZ.LIZ;
                C1IPD c1ipd = new AbstractC2386741IOn() { // from class: X.1IPD
                    @Override // X.AbstractC2386741IOn
                    public final String LIZJ(int i) {
                        if (i == 0) {
                            return "value";
                        }
                        return super.LIZJ(i);
                    }

                    @Override // X.AbstractC2386741IOn
                    public final void LIZ(C1IP2 c1ip2, C1IP8 c1ip8, C2386701IOj c2386701IOj, C2386301IMv c2386301IMv) {
                        c2386301IMv.LJI((InterfaceC2386311IMw) c1ip2.LIZIZ(0));
                    }
                };
                c2386751IOo.LJFF(c1ipd);
                C2386801IOt.LIZIZ(c2386751IOo, 0, obj);
                if (c2386751IOo.LJI != C2386751IOo.LIZIZ(c1ipd.LIZ) || c2386751IOo.LJII != C2386751IOo.LIZIZ(c1ipd.LIZIZ)) {
                    StringBuilder sb = new StringBuilder();
                    int i = c1ipd.LIZ;
                    int i2 = 0;
                    for (int i3 = 0; i3 < i; i3++) {
                        if (((1 << i3) & c2386751IOo.LJI) != 0) {
                            if (i2 > 0) {
                                sb.append(", ");
                            }
                            sb.append(c1ipd.LIZIZ(i3));
                            i2++;
                        }
                    }
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb2 = new StringBuilder();
                    int i4 = c1ipd.LIZIZ;
                    int i5 = 0;
                    for (int i6 = 0; i6 < i4; i6++) {
                        if (((1 << i6) & c2386751IOo.LJII) != 0) {
                            if (i2 > 0) {
                                sb2.append(", ");
                            }
                            sb2.append(c1ipd.LIZJ(i6));
                            i5++;
                        }
                    }
                    String string2 = sb2.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Error while pushing ");
                    sb3.append(c1ipd);
                    sb3.append(". Not all arguments were provided. Missing ");
                    sb3.append(i2);
                    sb3.append(" int arguments (");
                    sb3.append(string);
                    sb3.append(") and ");
                    sb3.append(i5);
                    sb3.append(" object arguments (");
                    sb3.append(string2);
                    sb3.append(").");
                    String strRelease = StringBuilderCache.release(sb3);
                    strRelease.toString();
                    throw new IllegalStateException(strRelease);
                }
            }
            this.LJ.add(obj);
            obj = new C1IPT((InterfaceC2386311IMw) obj);
        }
        LJLILLLLZI(obj);
    }

    @Override // X.C0F5S
    public final ComposerImpl LJIJJLI(int i) {
        C1IOV c1iov;
        Object objRemove = null;
        LJJLIIJ(i, null, 0, null);
        if (this.LJJJI) {
            C0FQQ c0fqq = this.LJII;
            Intrinsics.checkNotNull(c0fqq, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
            C1IOV c1iov2 = new C1IOV((C1IOU) c0fqq);
            this.LJJIIZ.LIZ.add(c1iov2);
            LJLILLLLZI(c1iov2);
            c1iov2.LJ = this.LJJIII;
            c1iov2.LIZ &= -17;
            return this;
        }
        List<C1IPK> list = this.LJIJ;
        int iLIZLLL = C2386691IOi.LIZLLL(this.LJJIJ.LJIIIIZZ, list);
        if (iLIZLLL >= 0) {
            objRemove = ((ArrayList) list).remove(iLIZLLL);
        }
        Object objLJIIIZ = this.LJJIJ.LJIIIZ();
        C0F5S.LIZ.getClass();
        if (Intrinsics.areEqual(objLJIIIZ, C0F5X.LIZIZ)) {
            C0FQQ c0fqq2 = this.LJII;
            Intrinsics.checkNotNull(c0fqq2, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
            c1iov = new C1IOV((C1IOU) c0fqq2);
            LJLILLLLZI(c1iov);
        } else {
            Intrinsics.checkNotNull(objLJIIIZ, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
            c1iov = (C1IOV) objLJIIIZ;
        }
        if (objRemove == null) {
            int i2 = c1iov.LIZ;
            if ((i2 & 64) != 0) {
                c1iov.LIZ = i2 & (-65);
                c1iov.LIZ |= 8;
            } else {
                c1iov.LIZ &= -9;
            }
        } else {
            c1iov.LIZ |= 8;
        }
        this.LJJIIZ.LIZ.add(c1iov);
        c1iov.LJ = this.LJJIII;
        c1iov.LIZ &= -17;
        return this;
    }

    @Override // X.C0F5S
    public final void LJJIIZ(Function0<Unit> function0) {
        C2386751IOo c2386751IOo = this.LJJIL.LIZIZ.LIZ;
        C1IPG c1ipg = new AbstractC2386741IOn() { // from class: X.1IPG
            @Override // X.AbstractC2386741IOn
            public final String LIZJ(int i) {
                if (i == 0) {
                    return "effect";
                }
                return super.LIZJ(i);
            }

            @Override // X.AbstractC2386741IOn
            public final void LIZ(C1IP2 c1ip2, C1IP8 c1ip8, C2386701IOj c2386701IOj, C2386301IMv c2386301IMv) {
                c2386301IMv.LJII((Function0) c1ip2.LIZIZ(0));
            }
        };
        c2386751IOo.LJFF(c1ipg);
        C2386801IOt.LIZIZ(c2386751IOo, 0, function0);
        if (c2386751IOo.LJI == C2386751IOo.LIZIZ(c1ipg.LIZ) && c2386751IOo.LJII == C2386751IOo.LIZIZ(c1ipg.LIZIZ)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int i = c1ipg.LIZ;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (((1 << i3) & c2386751IOo.LJI) != 0) {
                if (i2 > 0) {
                    sb.append(", ");
                }
                sb.append(c1ipg.LIZIZ(i3));
                i2++;
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int i4 = c1ipg.LIZIZ;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            if (((1 << i6) & c2386751IOo.LJII) != 0) {
                if (i2 > 0) {
                    sb2.append(", ");
                }
                sb2.append(c1ipg.LIZJ(i6));
                i5++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Error while pushing ");
        sb3.append(c1ipg);
        sb3.append(". Not all arguments were provided. Missing ");
        sb3.append(i2);
        sb3.append(" int arguments (");
        sb3.append(string);
        sb3.append(") and ");
        sb3.append(i5);
        sb3.append(" object arguments (");
        sb3.append(string2);
        sb3.append(").");
        String strRelease = StringBuilderCache.release(sb3);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    public final C0FRQ LJJJ(int i) {
        C0FRQ c0frq;
        Object obj;
        if (this.LJJJI && this.LJJIJIL) {
            int iLJJI = this.LJJIJIIJIL.LJIJI;
            while (iLJJI > 0) {
                C2386701IOj c2386701IOj = this.LJJIJIIJIL;
                if (c2386701IOj.LIZIZ[c2386701IOj.LJIIL(iLJJI) * 5] == 202) {
                    C2386701IOj c2386701IOj2 = this.LJJIJIIJIL;
                    int iLJIIL = c2386701IOj2.LJIIL(iLJJI);
                    int[] iArr = c2386701IOj2.LIZIZ;
                    int i2 = iLJIIL * 5;
                    int i3 = iArr[i2 + 1];
                    if ((536870912 & i3) != 0) {
                        obj = c2386701IOj2.LIZJ[iArr[i2 + 4] + C2386821IOv.LIZIZ(i3 >> 30)];
                    } else {
                        obj = null;
                    }
                    if (Intrinsics.areEqual(obj, C2386691IOi.LIZJ)) {
                        Object objLJIIJJI = this.LJJIJIIJIL.LJIIJJI(iLJJI);
                        Intrinsics.checkNotNull(objLJIIJJI, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                        C0FRQ c0frq2 = (C0FRQ) objLJIIJJI;
                        this.LJJIJL = c0frq2;
                        return c0frq2;
                    }
                }
                iLJJI = this.LJJIJIIJIL.LJJI(iLJJI);
            }
        }
        if (this.LJJIJ.LIZJ > 0) {
            while (i > 0) {
                C2386681IOh c2386681IOh = this.LJJIJ;
                int[] iArr2 = c2386681IOh.LIZIZ;
                if (iArr2[i * 5] == 202 && Intrinsics.areEqual(c2386681IOh.LJIIL(i, iArr2), C2386691IOi.LIZJ)) {
                    C2355511H2k<C0FRQ> c2355511H2k = this.LJIJJLI;
                    if (c2355511H2k == null || (c0frq = c2355511H2k.LIZ.get(i)) == null) {
                        C2386681IOh c2386681IOh2 = this.LJJIJ;
                        Object objLIZIZ = c2386681IOh2.LIZIZ(i, c2386681IOh2.LIZIZ);
                        Intrinsics.checkNotNull(objLIZIZ, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                        c0frq = (C0FRQ) objLIZIZ;
                    }
                    this.LJJIJL = c0frq;
                    return c0frq;
                }
                i = this.LJJIJ.LJIILIIL(i);
            }
        }
        C0FRQ c0frq3 = this.LJIJJ;
        this.LJJIJL = c0frq3;
        return c0frq3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008d  */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.0FRQ] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLJLI(X.C393570FOm<?> r11) {
        /*
            r10 = this;
            X.0FRQ r6 = r10.LJJIZ()
            X.07kZ r1 = X.C2386691IOi.LIZIZ
            r0 = 201(0xc9, float:2.82E-43)
            r10.LJJLJ(r0, r1)
            java.lang.Object r1 = r10.LJII()
            X.0F5X r0 = X.C0F5S.LIZ
            r0.getClass()
            X.0F5Y r0 = X.C0F5X.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L8f
            r1 = 0
        L1d:
            X.181l<T> r7 = r11.LIZ
            java.lang.String r8 = "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r8)
            T r0 = r11.LIZIZ
            X.0EV9 r5 = r7.LIZ(r0, r1)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            r4 = 1
            r9 = r0 ^ 1
            if (r9 == 0) goto L36
            r10.LJIILIIL(r5)
        L36:
            boolean r0 = r10.LJJJI
            r3 = 0
            if (r0 == 0) goto L55
            X.181X r2 = r6.LJII(r7, r5)
            r10.LJJIJIL = r4
        L41:
            r4 = 0
        L42:
            X.1IPN r1 = r10.LJJ
            boolean r0 = r10.LJIL
            r1.LIZIZ(r0)
            r10.LJIL = r4
            r10.LJJIJL = r2
            X.07kZ r1 = X.C2386691IOi.LIZJ
            r0 = 202(0xca, float:2.83E-43)
            r10.LJJLIIJ(r0, r1, r3, r2)
            return
        L55:
            X.1IOh r2 = r10.LJJIJ
            int r1 = r2.LJI
            int[] r0 = r2.LIZIZ
            java.lang.Object r1 = r2.LIZIZ(r1, r0)
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            X.0FRQ r1 = (X.C0FRQ) r1
            boolean r0 = r10.LJIIZILJ()
            if (r0 == 0) goto L6e
            if (r9 == 0) goto L8d
        L6e:
            boolean r0 = r11.LIZJ
            if (r0 != 0) goto L7b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r8)
            boolean r0 = r6.containsKey(r7)
            if (r0 != 0) goto L8d
        L7b:
            X.181X r2 = r6.LJII(r7, r5)
        L7f:
            boolean r0 = r10.LJJI
            if (r0 != 0) goto L85
            if (r1 == r2) goto L41
        L85:
            boolean r0 = r10.LJJJI
            if (r0 != 0) goto L42
            r10.LJJLIIIJILLIZJL(r2)
            goto L42
        L8d:
            r2 = r1
            goto L7f
        L8f:
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.State<kotlin.Any?>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            X.0EV9 r1 = (X.C0EV9) r1
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.LJJLJLI(X.0FOm):void");
    }

    public final void LJJLL(C393570FOm<?>[] c393570FOmArr) {
        C0FRQ c0frqLJLIL;
        C0FRQ c0frqLJJIZ = LJJIZ();
        LJJLJ(201, C2386691IOi.LIZIZ);
        boolean z = true;
        if (this.LJJJI) {
            c0frqLJLIL = LJLIL(c0frqLJJIZ, C212592181j.LIZIZ(c393570FOmArr, c0frqLJJIZ, C181X.d));
            this.LJJIJIL = true;
        } else {
            C2386681IOh c2386681IOh = this.LJJIJ;
            Object objLJI = c2386681IOh.LJI(c2386681IOh.LJI, 0);
            Intrinsics.checkNotNull(objLJI, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            C0FRQ c0frq = (C0FRQ) objLJI;
            C2386681IOh c2386681IOh2 = this.LJJIJ;
            Object objLJI2 = c2386681IOh2.LJI(c2386681IOh2.LJI, 1);
            Intrinsics.checkNotNull(objLJI2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            C0FRQ c0frq2 = (C0FRQ) objLJI2;
            C0FRQ c0frqLIZIZ = C212592181j.LIZIZ(c393570FOmArr, c0frqLJJIZ, c0frq2);
            if (LJIIZILJ() && !this.LJJI && Intrinsics.areEqual(c0frq2, c0frqLIZIZ)) {
                this.LJIIL += this.LJJIJ.LJIILL();
                c0frqLJLIL = c0frq;
            } else {
                c0frqLJLIL = LJLIL(c0frqLJJIZ, c0frqLIZIZ);
                if (this.LJJI || !Intrinsics.areEqual(c0frqLJLIL, c0frq)) {
                    if (!this.LJJJI) {
                        LJJLIIIJILLIZJL(c0frqLJLIL);
                    }
                }
                this.LJJ.LIZIZ(this.LJIL ? 1 : 0);
                this.LJIL = z;
                this.LJJIJL = c0frqLJLIL;
                LJJLIIJ(202, C2386691IOi.LIZJ, 0, c0frqLJLIL);
            }
        }
        z = false;
        this.LJJ.LIZIZ(this.LJIL ? 1 : 0);
        this.LJIL = z;
        this.LJJIJL = c0frqLJLIL;
        LJJLIIJ(202, C2386691IOi.LIZJ, 0, c0frqLJLIL);
    }

    public final void LJLILLLLZI(Object obj) {
        if (this.LJJJI) {
            this.LJJIJIIJIL.LJJIL(obj);
            return;
        }
        C2386681IOh c2386681IOh = this.LJJIJ;
        int i = 1;
        int iLJII = (c2386681IOh.LJIIJ - C2386821IOv.LJII(c2386681IOh.LJIIIIZZ, c2386681IOh.LIZIZ)) - 1;
        C2386671IOg c2386671IOg = this.LJJIL;
        c2386671IOg.LJII(true);
        C2386751IOo c2386751IOo = c2386671IOg.LIZIZ.LIZ;
        C2386791IOs c2386791IOs = new AbstractC2386741IOn() { // from class: X.1IOs
            @Override // X.AbstractC2386741IOn
            public final String LIZIZ(int i2) {
                if (i2 == 0) {
                    return "groupSlotIndex";
                }
                return super.LIZIZ(i2);
            }

            @Override // X.AbstractC2386741IOn
            public final String LIZJ(int i2) {
                if (i2 == 0) {
                    return "value";
                }
                return super.LIZJ(i2);
            }

            @Override // X.AbstractC2386741IOn
            public final void LIZ(C1IP2 c1ip2, C1IP8 c1ip8, C2386701IOj c2386701IOj, C2386301IMv c2386301IMv) {
                Object objLIZIZ = c1ip2.LIZIZ(0);
                int iLIZ = c1ip2.LIZ(0);
                if (objLIZIZ instanceof C1IPT) {
                    c2386301IMv.LJI(((C1IPT) objLIZIZ).LIZ);
                }
                Object objLJJIIZ = c2386701IOj.LJJIIZ(c2386701IOj.LJIIZILJ, iLIZ, objLIZIZ);
                if (objLJJIIZ instanceof C1IPT) {
                    c2386301IMv.LJ(((C1IPT) objLJJIIZ).LIZ);
                    return;
                }
                if (!(objLJJIIZ instanceof C1IOV)) {
                    return;
                }
                C1IOV c1iov = (C1IOV) objLJJIIZ;
                C1IOY c1ioy = c1iov.LIZIZ;
                if (c1ioy != null) {
                    c1ioy.LJIILL();
                }
                c1iov.LIZIZ = null;
                c1iov.LJFF = null;
                c1iov.LJI = null;
            }
        };
        c2386751IOo.LJFF(c2386791IOs);
        C2386801IOt.LIZIZ(c2386751IOo, 0, obj);
        C2386801IOt.LIZ(c2386751IOo, 0, iLJII);
        if (c2386751IOo.LJI == C2386751IOo.LIZIZ(1) && c2386751IOo.LJII == C2386751IOo.LIZIZ(1)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        for (int i3 = 0; i3 < 1; i3 = 1) {
            if (((1 << i3) & c2386751IOo.LJI) != 0) {
                if (i2 > 0) {
                    sb.append(", ");
                }
                sb.append(c2386791IOs.LIZIZ(i3));
                i2++;
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        if ((c2386751IOo.LJII & 1) != 0) {
            if (i2 > 0) {
                sb2.append(", ");
            }
            sb2.append(c2386791IOs.LIZJ(0));
        } else {
            i = 0;
        }
        String string2 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Error while pushing ");
        sb3.append(c2386791IOs);
        sb3.append(". Not all arguments were provided. Missing ");
        sb3.append(i2);
        sb3.append(" int arguments (");
        sb3.append(string);
        sb3.append(") and ");
        sb3.append(i);
        sb3.append(" object arguments (");
        sb3.append(string2);
        sb3.append(").");
        String strRelease = StringBuilderCache.release(sb3);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    @Override // X.C0F5S
    public final <T> void LJIIIIZZ(Function0<? extends T> function0) {
        boolean z;
        int i;
        int i2;
        int i3;
        if (this.LJIIZILJ) {
            this.LJIIZILJ = false;
            if (this.LJJJI) {
                int i4 = this.LJIIJJI.LIZ[r0.LIZIZ - 1];
                C2386701IOj c2386701IOj = this.LJJIJIIJIL;
                C1GOJ c1gojLIZIZ = c2386701IOj.LIZIZ(c2386701IOj.LJIJI);
                this.LJIIL++;
                C1IPS c1ips = this.LJJJ;
                C2386751IOo c2386751IOo = c1ips.LIZ;
                C2386851IOy c2386851IOy = new AbstractC2386741IOn() { // from class: X.1IOy
                    @Override // X.AbstractC2386741IOn
                    public final String LIZIZ(int i5) {
                        if (i5 == 0) {
                            return "insertIndex";
                        }
                        return super.LIZIZ(i5);
                    }

                    @Override // X.AbstractC2386741IOn
                    public final String LIZJ(int i5) {
                        if (i5 == 0) {
                            return "factory";
                        }
                        if (i5 == 1) {
                            return "groupAnchor";
                        }
                        return super.LIZJ(i5);
                    }

                    @Override // X.AbstractC2386741IOn
                    public final void LIZ(C1IP2 c1ip2, C1IP8 c1ip8, C2386701IOj c2386701IOj2, C2386301IMv c2386301IMv) {
                        Object objInvoke = ((Function0) c1ip2.LIZIZ(0)).invoke();
                        C1GOJ c1goj = (C1GOJ) c1ip2.LIZIZ(1);
                        int iLIZ = c1ip2.LIZ(0);
                        Intrinsics.checkNotNull(c1ip8, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
                        int iLJIIJ = c1goj.LIZ;
                        if (iLJIIJ < 0) {
                            iLJIIJ += c2386701IOj2.LJIIJ();
                        }
                        c2386701IOj2.LJJJI(iLJIIJ, objInvoke);
                        c1ip8.LIZIZ(iLIZ, objInvoke);
                        c1ip8.LJ(objInvoke);
                    }
                };
                c2386751IOo.LJFF(c2386851IOy);
                C2386801IOt.LIZIZ(c2386751IOo, 0, function0);
                C2386801IOt.LIZ(c2386751IOo, 0, i4);
                C2386801IOt.LIZIZ(c2386751IOo, 1, c1gojLIZIZ);
                if (c2386751IOo.LJI == C2386751IOo.LIZIZ(1) && c2386751IOo.LJII == C2386751IOo.LIZIZ(2)) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    StringBuilder sb = new StringBuilder();
                    if ((c2386751IOo.LJI & 1) != 0) {
                        sb.append(c2386851IOy.LIZIZ(0));
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb2 = new StringBuilder();
                    int i5 = 0;
                    int i6 = 0;
                    do {
                        if (((1 << i6) & c2386751IOo.LJII) != 0) {
                            if (i3 > 0) {
                                sb2.append(", ");
                            }
                            sb2.append(c2386851IOy.LIZJ(i6));
                            i5++;
                        }
                        i6++;
                    } while (i6 < 2);
                    String string2 = sb2.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Error while pushing ");
                    sb3.append(c2386851IOy);
                    sb3.append(". Not all arguments were provided. Missing ");
                    sb3.append(i3);
                    sb3.append(" int arguments (");
                    sb3.append(string);
                    sb3.append(") and ");
                    sb3.append(i5);
                    sb3.append(" object arguments (");
                    sb3.append(string2);
                    sb3.append(").");
                    String strRelease = StringBuilderCache.release(sb3);
                    strRelease.toString();
                    throw new IllegalStateException(strRelease);
                }
                C2386751IOo c2386751IOo2 = c1ips.LIZIZ;
                C2386861IOz c2386861IOz = new AbstractC2386741IOn() { // from class: X.1IOz
                    @Override // X.AbstractC2386741IOn
                    public final String LIZIZ(int i7) {
                        if (i7 == 0) {
                            return "insertIndex";
                        }
                        return super.LIZIZ(i7);
                    }

                    @Override // X.AbstractC2386741IOn
                    public final String LIZJ(int i7) {
                        if (i7 == 0) {
                            return "groupAnchor";
                        }
                        return super.LIZJ(i7);
                    }

                    @Override // X.AbstractC2386741IOn
                    public final void LIZ(C1IP2 c1ip2, C1IP8 c1ip8, C2386701IOj c2386701IOj2, C2386301IMv c2386301IMv) {
                        C1GOJ c1goj = (C1GOJ) c1ip2.LIZIZ(0);
                        int iLIZ = c1ip2.LIZ(0);
                        c1ip8.LIZJ();
                        Intrinsics.checkNotNull(c1ip8, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
                        int iLJIIJ = c1goj.LIZ;
                        if (iLJIIJ < 0) {
                            iLJIIJ += c2386701IOj2.LJIIJ();
                        }
                        c1ip8.LJI(iLIZ, c2386701IOj2.LJJ(iLJIIJ));
                    }
                };
                c2386751IOo2.LJFF(c2386861IOz);
                C2386801IOt.LIZ(c2386751IOo2, 0, i4);
                C2386801IOt.LIZIZ(c2386751IOo2, 0, c1gojLIZIZ);
                if (c2386751IOo2.LJI == C2386751IOo.LIZIZ(1) && c2386751IOo2.LJII == C2386751IOo.LIZIZ(1)) {
                    return;
                }
                StringBuilder sb4 = new StringBuilder();
                if ((c2386751IOo2.LJI & 1) != 0) {
                    sb4.append(c2386861IOz.LIZIZ(0));
                    i = 1;
                } else {
                    i = 0;
                }
                String string3 = sb4.toString();
                Intrinsics.checkNotNullExpressionValue(string3, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb5 = new StringBuilder();
                if ((c2386751IOo2.LJII & 1) != 0) {
                    if (i > 0) {
                        sb5.append(", ");
                    }
                    sb5.append(c2386861IOz.LIZJ(0));
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                String string4 = sb5.toString();
                Intrinsics.checkNotNullExpressionValue(string4, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("Error while pushing ");
                sb6.append(c2386861IOz);
                sb6.append(". Not all arguments were provided. Missing ");
                sb6.append(i);
                sb6.append(" int arguments (");
                sb6.append(string3);
                sb6.append(") and ");
                sb6.append(i2);
                sb6.append(" object arguments (");
                sb6.append(string4);
                sb6.append(").");
                String strRelease2 = StringBuilderCache.release(sb6);
                strRelease2.toString();
                throw new IllegalStateException(strRelease2);
            }
            "createNode() can only be called when inserting".toString();
            C2386691IOi.LIZIZ("createNode() can only be called when inserting");
            throw null;
        }
        "A call to createNode(), emitNode() or useNode() expected was not expected".toString();
        C2386691IOi.LIZIZ("A call to createNode(), emitNode() or useNode() expected was not expected");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x009e, code lost:
    
        if (r11 != null) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e7 A[Catch: all -> 0x01da, TryCatch #11 {all -> 0x01da, blocks: (B:3:0x000a, B:6:0x0023, B:8:0x003b, B:10:0x0044, B:12:0x004b, B:14:0x0055, B:15:0x0058, B:17:0x008b, B:59:0x0183, B:60:0x0186, B:18:0x0090, B:20:0x0098, B:24:0x00a0, B:26:0x00a4, B:28:0x00aa, B:30:0x00ae, B:32:0x00b6, B:39:0x00df, B:41:0x00e7, B:43:0x00f6, B:44:0x0108, B:33:0x00c2, B:61:0x0187, B:62:0x0191, B:63:0x0192, B:64:0x019b, B:16:0x005e), top: B:125:0x000a, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJLL(java.util.List<kotlin.Pair<X.C2386831IOw, X.C2386831IOw>> r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.LJJJLL(java.util.List):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v24, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v25 */
    public final void LJJJJ(boolean z) {
        int i;
        boolean z2;
        ?? r1;
        int i2;
        int i3;
        Object obj;
        if (this.LJJJI) {
            C2386701IOj c2386701IOj = this.LJJIJIIJIL;
            int i4 = c2386701IOj.LJIJI;
            int i5 = c2386701IOj.LIZIZ[c2386701IOj.LJIIL(i4) * 5];
            C2386701IOj c2386701IOj2 = this.LJJIJIIJIL;
            int iLJIIL = c2386701IOj2.LJIIL(i4);
            int[] iArr = c2386701IOj2.LIZIZ;
            int i6 = iLJIIL * 5;
            int i7 = iArr[i6 + 1];
            if ((536870912 & i7) != 0) {
                obj = c2386701IOj2.LIZJ[iArr[i6 + 4] + C2386821IOv.LIZIZ(i7 >> 30)];
            } else {
                obj = null;
            }
            LJLI(i5, obj, this.LJJIJIIJIL.LJIIJJI(i4));
        } else {
            C2386681IOh c2386681IOh = this.LJJIJ;
            int i8 = c2386681IOh.LJIIIIZZ;
            int[] iArr2 = c2386681IOh.LIZIZ;
            int i9 = iArr2[i8 * 5];
            Object objLJIIL = c2386681IOh.LJIIL(i8, iArr2);
            C2386681IOh c2386681IOh2 = this.LJJIJ;
            LJLI(i9, objLJIIL, c2386681IOh2.LIZIZ(i8, c2386681IOh2.LIZIZ));
        }
        int i10 = this.LJIIL;
        Pending pending = this.LJIIIZ;
        if (pending != null && pending.LIZ.size() > 0) {
            List<C2236411CYi> list = pending.LIZ;
            ArrayList arrayList = (ArrayList) pending.LIZLLL;
            HashSet hashSet = new HashSet(arrayList.size());
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                hashSet.add(arrayList.get(i11));
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int size3 = list.size();
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            while (i12 < size3) {
                C2236411CYi c2236411CYi = list.get(i12);
                if (!hashSet.contains(c2236411CYi)) {
                    this.LJJIL.LJIIIZ(pending.LIZ(c2236411CYi) + pending.LIZIZ, c2236411CYi.LIZLLL);
                    pending.LIZIZ(c2236411CYi.LIZJ, 0);
                    C2386671IOg c2386671IOg = this.LJJIL;
                    int i15 = c2236411CYi.LIZJ;
                    c2386671IOg.LJFF += i15 - c2386671IOg.LIZ.LJJIJ.LJI;
                    this.LJJIJ.LJIILJJIL(i15);
                    LJJLIIIJ();
                    this.LJJIJ.LJIILL();
                    List<C1IPK> list2 = this.LJIJ;
                    int i16 = c2236411CYi.LIZJ;
                    C2386691IOi.LJI(i16, this.LJJIJ.LJII(i16) + i16, list2);
                } else if (!linkedHashSet.contains(c2236411CYi)) {
                    if (i13 < size2) {
                        C2236411CYi c2236411CYi2 = (C2236411CYi) arrayList.get(i13);
                        if (c2236411CYi2 != c2236411CYi) {
                            int iLIZ = pending.LIZ(c2236411CYi2);
                            linkedHashSet.add(c2236411CYi2);
                            if (iLIZ != i14) {
                                C2236421CYj c2236421CYj = pending.LJ.get(Integer.valueOf(c2236411CYi2.LIZJ));
                                if (c2236421CYj != null) {
                                    i3 = c2236421CYj.LIZJ;
                                } else {
                                    i3 = c2236411CYi2.LIZLLL;
                                }
                                C2386671IOg c2386671IOg2 = this.LJJIL;
                                int i17 = pending.LIZIZ;
                                int i18 = iLIZ + i17;
                                int i19 = i17 + i14;
                                if (i3 > 0) {
                                    int i20 = c2386671IOg2.LJIIJJI;
                                    if (i20 > 0 && c2386671IOg2.LJIIIZ == i18 - i20 && c2386671IOg2.LJIIJ == i19 - i20) {
                                        c2386671IOg2.LJIIJJI = i20 + i3;
                                    } else {
                                        c2386671IOg2.LJI();
                                        c2386671IOg2.LJIIIZ = i18;
                                        c2386671IOg2.LJIIJ = i19;
                                        c2386671IOg2.LJIIJJI = i3;
                                    }
                                } else {
                                    c2386671IOg2.getClass();
                                }
                                if (iLIZ > i14) {
                                    for (C2236421CYj c2236421CYj2 : pending.LJ.values()) {
                                        int i21 = c2236421CYj2.LIZIZ;
                                        if (iLIZ <= i21 && i21 < iLIZ + i3) {
                                            c2236421CYj2.LIZIZ = (i21 - iLIZ) + i14;
                                        } else if (i14 <= i21 && i21 < iLIZ) {
                                            c2236421CYj2.LIZIZ = i21 + i3;
                                        }
                                    }
                                } else if (i14 > iLIZ) {
                                    for (C2236421CYj c2236421CYj3 : pending.LJ.values()) {
                                        int i22 = c2236421CYj3.LIZIZ;
                                        if (iLIZ <= i22 && i22 < iLIZ + i3) {
                                            c2236421CYj3.LIZIZ = (i22 - iLIZ) + i14;
                                        } else if (iLIZ + 1 <= i22 && i22 < i14) {
                                            c2236421CYj3.LIZIZ = i22 - i3;
                                        }
                                    }
                                }
                            }
                        } else {
                            i12++;
                        }
                        i13++;
                        C2236421CYj c2236421CYj4 = pending.LJ.get(Integer.valueOf(c2236411CYi2.LIZJ));
                        if (c2236421CYj4 != null) {
                            i2 = c2236421CYj4.LIZJ;
                        } else {
                            i2 = c2236411CYi2.LIZLLL;
                        }
                        i14 += i2;
                    }
                }
                i12++;
            }
            this.LJJIL.LJI();
            if (list.size() > 0) {
                C2386671IOg c2386671IOg3 = this.LJJIL;
                C2386681IOh c2386681IOh3 = this.LJJIJ;
                c2386671IOg3.LJFF += c2386681IOh3.LJII - c2386671IOg3.LIZ.LJJIJ.LJI;
                c2386681IOh3.LJIILLIIL();
            }
        }
        int i23 = this.LJIIJ;
        while (true) {
            C2386681IOh c2386681IOh4 = this.LJJIJ;
            if (c2386681IOh4.LJIIIZ > 0 || c2386681IOh4.LJI == c2386681IOh4.LJII) {
                break;
            }
            int i24 = c2386681IOh4.LJI;
            LJJLIIIJ();
            this.LJJIL.LJIIIZ(i23, this.LJJIJ.LJIILL());
            C2386691IOi.LJI(i24, this.LJJIJ.LJI, this.LJIJ);
        }
        boolean z3 = this.LJJJI;
        int i25 = -1;
        if (z3) {
            if (z) {
                C1IPS c1ips = this.LJJJ;
                C2386751IOo c2386751IOo = c1ips.LIZIZ;
                int i26 = c2386751IOo.LIZIZ;
                if (i26 != 0) {
                    C2386751IOo c2386751IOo2 = c1ips.LIZ;
                    if (i26 == 0) {
                        throw new NoSuchElementException("Cannot pop(), because the stack is empty.");
                    }
                    AbstractC2386741IOn[] abstractC2386741IOnArr = c2386751IOo.LIZ;
                    int i27 = i26 - 1;
                    c2386751IOo.LIZIZ = i27;
                    AbstractC2386741IOn abstractC2386741IOn = abstractC2386741IOnArr[i27];
                    Intrinsics.checkNotNull(abstractC2386741IOn);
                    c2386751IOo.LIZ[c2386751IOo.LIZIZ] = null;
                    c2386751IOo2.LJFF(abstractC2386741IOn);
                    int i28 = c2386751IOo.LJFF;
                    int i29 = c2386751IOo2.LJFF;
                    int i30 = abstractC2386741IOn.LIZIZ;
                    for (int i31 = 0; i31 < i30; i31++) {
                        i29--;
                        i28--;
                        Object[] objArr = c2386751IOo2.LJ;
                        Object[] objArr2 = c2386751IOo.LJ;
                        objArr[i29] = objArr2[i28];
                        objArr2[i28] = null;
                    }
                    int i32 = c2386751IOo.LIZLLL;
                    int i33 = c2386751IOo2.LIZLLL;
                    int i34 = abstractC2386741IOn.LIZ;
                    for (int i35 = 0; i35 < i34; i35++) {
                        i33--;
                        i32--;
                        int[] iArr3 = c2386751IOo2.LIZJ;
                        int[] iArr4 = c2386751IOo.LIZJ;
                        iArr3[i33] = iArr4[i32];
                        iArr4[i32] = 0;
                    }
                    c2386751IOo.LJFF -= abstractC2386741IOn.LIZIZ;
                    c2386751IOo.LIZLLL -= abstractC2386741IOn.LIZ;
                    i10 = 1;
                } else {
                    "Cannot end node insertion, there are no pending operations that can be realized.".toString();
                    C2386691IOi.LIZIZ("Cannot end node insertion, there are no pending operations that can be realized.");
                    throw null;
                }
            }
            C2386681IOh c2386681IOh5 = this.LJJIJ;
            int i36 = c2386681IOh5.LJIIIZ;
            if (i36 > 0) {
                c2386681IOh5.LJIIIZ = i36 - 1;
                C2386701IOj c2386701IOj3 = this.LJJIJIIJIL;
                int i37 = c2386701IOj3.LJIJI;
                c2386701IOj3.LJI();
                if (this.LJJIJ.LJIIIZ <= 0) {
                    int i38 = (-2) - i37;
                    this.LJJIJIIJIL.LJII();
                    this.LJJIJIIJIL.LIZLLL();
                    C1GOJ c1goj = this.LJJIZ;
                    C1IPS c1ips2 = this.LJJJ;
                    if (c1ips2.LIZ.LIZIZ == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        C2386671IOg c2386671IOg4 = this.LJJIL;
                        C1IOS c1ios = this.LJJIJIIJI;
                        c2386671IOg4.LJFF();
                        r1 = 0;
                        c2386671IOg4.LJII(false);
                        c2386671IOg4.LJIIIIZZ();
                        C2386751IOo c2386751IOo3 = c2386671IOg4.LIZIZ.LIZ;
                        C1IP1 c1ip1 = new AbstractC2386741IOn() { // from class: X.1IP1
                            @Override // X.AbstractC2386741IOn
                            public final String LIZJ(int i39) {
                                if (i39 == 0) {
                                    return "anchor";
                                }
                                if (i39 == 1) {
                                    return "from";
                                }
                                return super.LIZJ(i39);
                            }

                            @Override // X.AbstractC2386741IOn
                            public final void LIZ(C1IP2 c1ip2, C1IP8 c1ip8, C2386701IOj c2386701IOj4, C2386301IMv c2386301IMv) {
                                C1IOS c1ios2 = (C1IOS) c1ip2.LIZIZ(1);
                                C1GOJ c1goj2 = (C1GOJ) c1ip2.LIZIZ(0);
                                c2386701IOj4.LIZJ();
                                c1goj2.getClass();
                                c2386701IOj4.LJIJI(c1ios2, c1ios2.LIZ(c1goj2));
                                c2386701IOj4.LJII();
                            }
                        };
                        c2386751IOo3.LJFF(c1ip1);
                        C2386801IOt.LIZIZ(c2386751IOo3, 0, c1goj);
                        C2386801IOt.LIZIZ(c2386751IOo3, 1, c1ios);
                        if (c2386751IOo3.LJI != C2386751IOo.LIZIZ(c1ip1.LIZ) || c2386751IOo3.LJII != C2386751IOo.LIZIZ(c1ip1.LIZIZ)) {
                            StringBuilder sb = new StringBuilder();
                            int i39 = c1ip1.LIZ;
                            int i40 = 0;
                            for (int i41 = 0; i41 < i39; i41++) {
                                if (((1 << i41) & c2386751IOo3.LJI) != 0) {
                                    if (i40 > 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(c1ip1.LIZIZ(i41));
                                    i40++;
                                }
                            }
                            String string = sb.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
                            StringBuilder sb2 = new StringBuilder();
                            int i42 = c1ip1.LIZIZ;
                            int i43 = 0;
                            for (int i44 = 0; i44 < i42; i44++) {
                                if (((1 << i44) & c2386751IOo3.LJII) != 0) {
                                    if (i40 > 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(c1ip1.LIZJ(i44));
                                    i43++;
                                }
                            }
                            String string2 = sb2.toString();
                            Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("Error while pushing ");
                            sb3.append(c1ip1);
                            sb3.append(". Not all arguments were provided. Missing ");
                            sb3.append(i40);
                            sb3.append(" int arguments (");
                            sb3.append(string);
                            sb3.append(") and ");
                            sb3.append(i43);
                            sb3.append(" object arguments (");
                            sb3.append(string2);
                            sb3.append(").");
                            String strRelease = StringBuilderCache.release(sb3);
                            strRelease.toString();
                            throw new IllegalStateException(strRelease);
                        }
                    } else {
                        C2386671IOg c2386671IOg5 = this.LJJIL;
                        C1IOS c1ios2 = this.LJJIJIIJI;
                        c2386671IOg5.LJFF();
                        r1 = 0;
                        c2386671IOg5.LJII(false);
                        c2386671IOg5.LJIIIIZZ();
                        C2386751IOo c2386751IOo4 = c2386671IOg5.LIZIZ.LIZ;
                        C2386781IOr c2386781IOr = new AbstractC2386741IOn() { // from class: X.1IOr
                            @Override // X.AbstractC2386741IOn
                            public final String LIZJ(int i45) {
                                if (i45 == 0) {
                                    return "anchor";
                                }
                                if (i45 == 1) {
                                    return "from";
                                }
                                if (i45 == 2) {
                                    return "fixups";
                                }
                                return super.LIZJ(i45);
                            }

                            @Override // X.AbstractC2386741IOn
                            public final void LIZ(C1IP2 c1ip2, C1IP8 c1ip8, C2386701IOj c2386701IOj4, C2386301IMv c2386301IMv) {
                                C1IOS c1ios3 = (C1IOS) c1ip2.LIZIZ(1);
                                C1GOJ c1goj2 = (C1GOJ) c1ip2.LIZIZ(0);
                                C1IPS c1ips3 = (C1IPS) c1ip2.LIZIZ(2);
                                C2386701IOj c2386701IOjLJ = c1ios3.LJ();
                                try {
                                    if (c1ips3.LIZIZ.LIZIZ == 0) {
                                        c1ips3.LIZ.LIZJ(c1ip8, c2386701IOjLJ, c2386301IMv);
                                        c2386701IOjLJ.LIZLLL();
                                        c2386701IOj4.LIZJ();
                                        c1goj2.getClass();
                                        c2386701IOj4.LJIJI(c1ios3, c1ios3.LIZ(c1goj2));
                                        c2386701IOj4.LJII();
                                        return;
                                    }
                                    "FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?".toString();
                                    C2386691IOi.LIZIZ("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
                                    throw null;
                                } catch (Throwable th) {
                                    c2386701IOjLJ.LIZLLL();
                                    throw th;
                                }
                            }
                        };
                        c2386751IOo4.LJFF(c2386781IOr);
                        C2386801IOt.LIZIZ(c2386751IOo4, 0, c1goj);
                        C2386801IOt.LIZIZ(c2386751IOo4, 1, c1ios2);
                        C2386801IOt.LIZIZ(c2386751IOo4, 2, c1ips2);
                        if (c2386751IOo4.LJI == C2386751IOo.LIZIZ(c2386781IOr.LIZ) && c2386751IOo4.LJII == C2386751IOo.LIZIZ(c2386781IOr.LIZIZ)) {
                            this.LJJJ = new C1IPS();
                        } else {
                            StringBuilder sb4 = new StringBuilder();
                            int i45 = c2386781IOr.LIZ;
                            int i46 = 0;
                            for (int i47 = 0; i47 < i45; i47++) {
                                if (((1 << i47) & c2386751IOo4.LJI) != 0) {
                                    if (i46 > 0) {
                                        sb4.append(", ");
                                    }
                                    sb4.append(c2386781IOr.LIZIZ(i47));
                                    i46++;
                                }
                            }
                            String string3 = sb4.toString();
                            Intrinsics.checkNotNullExpressionValue(string3, "StringBuilder().apply(builderAction).toString()");
                            StringBuilder sb5 = new StringBuilder();
                            int i48 = c2386781IOr.LIZIZ;
                            int i49 = 0;
                            for (int i50 = 0; i50 < i48; i50++) {
                                if (((1 << i50) & c2386751IOo4.LJII) != 0) {
                                    if (i46 > 0) {
                                        sb5.append(", ");
                                    }
                                    sb5.append(c2386781IOr.LIZJ(i50));
                                    i49++;
                                }
                            }
                            String string4 = sb5.toString();
                            Intrinsics.checkNotNullExpressionValue(string4, "StringBuilder().apply(builderAction).toString()");
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("Error while pushing ");
                            sb6.append(c2386781IOr);
                            sb6.append(". Not all arguments were provided. Missing ");
                            sb6.append(i46);
                            sb6.append(" int arguments (");
                            sb6.append(string3);
                            sb6.append(") and ");
                            sb6.append(i49);
                            sb6.append(" object arguments (");
                            sb6.append(string4);
                            sb6.append(").");
                            String strRelease2 = StringBuilderCache.release(sb6);
                            strRelease2.toString();
                            throw new IllegalStateException(strRelease2);
                        }
                    }
                    this.LJJJI = r1;
                    if (this.LIZLLL.b != 0) {
                        LJLIIIL(i38, r1);
                        LJLIIL(i38, i10);
                    }
                }
            } else {
                "Unbalanced begin/end empty".toString();
                throw new IllegalArgumentException("Unbalanced begin/end empty");
            }
        } else {
            z3 = false;
            if (z) {
                this.LJJIL.LJ();
            }
            C2386671IOg c2386671IOg6 = this.LJJIL;
            int i51 = c2386671IOg6.LIZ.LJJIJ.LJIIIIZZ;
            C1IPN c1ipn = c2386671IOg6.LIZLLL;
            int i52 = c1ipn.LIZIZ;
            if (i52 > 0) {
                i = c1ipn.LIZ[i52 - 1];
            } else {
                i = -1;
            }
            if (i <= i51) {
                if (i52 > 0) {
                    i25 = c1ipn.LIZ[i52 - 1];
                }
                if (i25 == i51) {
                    c2386671IOg6.LJII(false);
                    c2386671IOg6.LIZLLL.LIZ();
                    c2386671IOg6.LIZIZ.LIZ.LJ(C1IPO.LIZJ);
                }
                int i53 = this.LJJIJ.LJIIIIZZ;
                if (i10 != LJLJI(i53)) {
                    LJLIIL(i53, i10);
                }
                if (z) {
                    i10 = 1;
                }
                this.LJJIJ.LIZLLL();
                this.LJJIL.LJI();
            } else {
                "Missed recording an endGroup".toString();
                C2386691IOi.LIZIZ("Missed recording an endGroup");
                throw null;
            }
        }
        Pending pendingLIZ = this.LJIIIIZZ.LIZ();
        if (pendingLIZ != null && !z3) {
            pendingLIZ.LIZJ++;
        }
        this.LJIIIZ = pendingLIZ;
        this.LJIIJ = this.LJIIJJI.LIZ() + i10;
        this.LJIIL = this.LJIILIIL.LIZ() + i10;
    }

    @Override // X.C0F5S
    public final void LJ(int i, Object obj) {
        LJJLIIJ(i, obj, 0, null);
    }

    public final void LJJLJ(int i, C1992807kZ c1992807kZ) {
        LJJLIIJ(i, c1992807kZ, 0, null);
    }

    public final void LJJJIL(int i, int i2) {
        if (i > 0 && i != i2) {
            LJJJIL(this.LJJIJ.LJIILIIL(i), i2);
            if (this.LJJIJ.LJIIIIZZ(i)) {
                C2386671IOg c2386671IOg = this.LJJIL;
                c2386671IOg.LJII.LIZ.add(this.LJJIJ.LJIIJ(i));
            }
        }
    }

    public final void LJJJJLL(boolean z, Pending pending) {
        C21688619nd<Pending> c21688619nd = this.LJIIIIZZ;
        c21688619nd.LIZ.add(this.LJIIIZ);
        this.LJIIIZ = pending;
        this.LJIIJJI.LIZIZ(this.LJIIJ);
        if (z) {
            this.LJIIJ = 0;
        }
        this.LJIILIIL.LIZIZ(this.LJIIL);
        this.LJIIL = 0;
    }

    public final void LJLIIIL(int i, int i2) {
        if (LJLJI(i) != i2) {
            if (i < 0) {
                MutableIntIntMap mutableIntIntMap = this.LJIILL;
                if (mutableIntIntMap == null) {
                    mutableIntIntMap = new MutableIntIntMap(6);
                    this.LJIILL = mutableIntIntMap;
                }
                mutableIntIntMap.set(i, i2);
                return;
            }
            int[] iArr = this.LJIILJJIL;
            if (iArr == null) {
                iArr = new int[this.LJJIJ.LIZJ];
                ArraysKt___ArraysJvmKt.fill$default(iArr, -1, 0, 0, 6, (Object) null);
                this.LJIILJJIL = iArr;
            }
            iArr[i] = i2;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.181Y, X.181Z] */
    public final C0FRQ LJLIL(C0FRQ c0frq, C0FRQ c0frq2) {
        ?? Builder = c0frq.builder();
        Builder.putAll(c0frq2);
        C181X c181xLJ = Builder.build();
        LJJLJ(204, C2386691IOi.LIZLLL);
        LJJJZ();
        LJLILLLLZI(c181xLJ);
        LJJJZ();
        LJLILLLLZI(c0frq2);
        LJJJJ(false);
        return c181xLJ;
    }

    public final boolean LJJZZIII(C1IOV c1iov, Object obj) {
        C1GOJ c1goj = c1iov.LIZJ;
        if (c1goj == null) {
            return false;
        }
        int iLIZ = this.LJJIJ.LIZ.LIZ(c1goj);
        if (!this.LJJIIZI || iLIZ < this.LJJIJ.LJI) {
            return false;
        }
        List<C1IPK> list = this.LJIJ;
        int iLIZLLL = C2386691IOi.LIZLLL(iLIZ, list);
        IdentityArraySet identityArraySet = null;
        if (iLIZLLL < 0) {
            int i = -(iLIZLLL + 1);
            if (obj != null) {
                identityArraySet = new IdentityArraySet();
                identityArraySet.add(obj);
            }
            ((ArrayList) list).add(i, new C1IPK(c1iov, iLIZ, identityArraySet));
        } else {
            if (obj == null) {
                ((C1IPK) ((ArrayList) list).get(iLIZLLL)).LIZJ = null;
                return true;
            }
            IdentityArraySet<Object> identityArraySet2 = ((C1IPK) ((ArrayList) list).get(iLIZLLL)).LIZJ;
            if (identityArraySet2 != null) {
                identityArraySet2.add(obj);
                return true;
            }
        }
        return true;
    }

    public final void LJLIIL(int i, int i2) {
        int iLJLJI = LJLJI(i);
        if (iLJLJI != i2) {
            int i3 = i2 - iLJLJI;
            int size = this.LJIIIIZZ.LIZ.size() - 1;
            while (i != -1) {
                int iLJLJI2 = LJLJI(i) + i3;
                LJLIIIL(i, iLJLJI2);
                int i4 = size;
                while (true) {
                    if (-1 < i4) {
                        Pending pending = this.LJIIIIZZ.LIZ.get(i4);
                        if (pending != null && pending.LIZIZ(i, iLJLJI2)) {
                            size = i4 - 1;
                            break;
                        }
                        i4--;
                    } else {
                        break;
                    }
                }
                if (i < 0) {
                    i = this.LJJIJ.LJIIIIZZ;
                } else if (!this.LJJIJ.LJIIIIZZ(i)) {
                    i = this.LJJIJ.LJIILIIL(i);
                } else {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0048, code lost:
    
        kotlin.collections.CollectionsKt__MutableCollectionsJVMKt.sortWith(r10.LJIJ, X.C2386691IOi.LJFF);
        r10.LJIIJ = 0;
        r10.LJJIIZI = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0053, code lost:
    
        LJJZZI();
        r6 = LJJJZ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x005a, code lost:
    
        if (r6 == r12) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x005c, code lost:
    
        if (r12 == null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x005e, code lost:
    
        LJLILLLLZI(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0061, code lost:
    
        r0 = r10.LJJIIJZLJL;
        r5 = X.C388910F6o.LIZIZ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0067, code lost:
    
        r5.LIZIZ(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x006c, code lost:
    
        if (r12 == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x006e, code lost:
    
        LJJLJ(com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime.DEFAULT, X.C2386691IOi.LIZ);
        X.C2305101F4n.LIZ(r10, r12);
        LJJJJ(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007c, code lost:
    
        if (r10.LJIL == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007e, code lost:
    
        if (r6 == null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0080, code lost:
    
        X.C0F5S.LIZ.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x008b, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6, X.C0F5X.LIZIZ) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008d, code lost:
    
        LJJLJ(com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime.DEFAULT, X.C2386691IOi.LIZ);
        kotlin.jvm.internal.TypeIntrinsics.beforeCheckcastToFunctionOfArity(r6, 2);
        X.C2305101F4n.LIZ(r10, (kotlin.jvm.functions.Function2) r6);
        LJJJJ(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x009f, code lost:
    
        LJJLIIIJLJLI();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a2, code lost:
    
        r5.LJIIL(r5.c - 1);
        LJJJJL();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ab, code lost:
    
        r10.LJJIIZI = false;
        ((java.util.ArrayList) r10.LJIJ).clear();
        LJJIL();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00bd, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00be, code lost:
    
        r5.LJIIL(r5.c - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c4, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00c5, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c6, code lost:
    
        r10.LJJIIZI = false;
        ((java.util.ArrayList) r10.LJIJ).clear();
        LJJIJIIJIL();
        LJJIL();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00d5, code lost:
    
        throw r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJI(X.C1ION r11, androidx.compose.runtime.internal.ComposableLambdaImpl r12) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.LJJJI(X.1ION, androidx.compose.runtime.internal.ComposableLambdaImpl):void");
    }

    public final void LJJZ(Object obj, boolean z) {
        if (z) {
            C2386681IOh c2386681IOh = this.LJJIJ;
            if (c2386681IOh.LJIIIZ <= 0) {
                if (C2386821IOv.LIZLLL(c2386681IOh.LJI, c2386681IOh.LIZIZ)) {
                    c2386681IOh.LJIIZILJ();
                    return;
                } else {
                    "Expected a node group".toString();
                    throw new IllegalArgumentException("Expected a node group");
                }
            }
            return;
        }
        if (obj != null && this.LJJIJ.LJ() != obj) {
            C2386671IOg c2386671IOg = this.LJJIL;
            c2386671IOg.LJII(false);
            C2386751IOo c2386751IOo = c2386671IOg.LIZIZ.LIZ;
            C1IPH c1iph = new AbstractC2386741IOn() { // from class: X.1IPH
                @Override // X.AbstractC2386741IOn
                public final String LIZJ(int i) {
                    if (i == 0) {
                        return "data";
                    }
                    return super.LIZJ(i);
                }

                @Override // X.AbstractC2386741IOn
                public final void LIZ(C1IP2 c1ip2, C1IP8 c1ip8, C2386701IOj c2386701IOj, C2386301IMv c2386301IMv) {
                    c2386701IOj.LJJIZ(c1ip2.LIZIZ(0));
                }
            };
            c2386751IOo.LJFF(c1iph);
            C2386801IOt.LIZIZ(c2386751IOo, 0, obj);
            if (c2386751IOo.LJI != C2386751IOo.LIZIZ(c1iph.LIZ) || c2386751IOo.LJII != C2386751IOo.LIZIZ(c1iph.LIZIZ)) {
                StringBuilder sb = new StringBuilder();
                int i = c1iph.LIZ;
                int i2 = 0;
                for (int i3 = 0; i3 < i; i3++) {
                    if (((1 << i3) & c2386751IOo.LJI) != 0) {
                        if (i2 > 0) {
                            sb.append(", ");
                        }
                        sb.append(c1iph.LIZIZ(i3));
                        i2++;
                    }
                }
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb2 = new StringBuilder();
                int i4 = c1iph.LIZIZ;
                int i5 = 0;
                for (int i6 = 0; i6 < i4; i6++) {
                    if (((1 << i6) & c2386751IOo.LJII) != 0) {
                        if (i2 > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(c1iph.LIZJ(i6));
                        i5++;
                    }
                }
                String string2 = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Error while pushing ");
                sb3.append(c1iph);
                sb3.append(". Not all arguments were provided. Missing ");
                sb3.append(i2);
                sb3.append(" int arguments (");
                sb3.append(string);
                sb3.append(") and ");
                sb3.append(i5);
                sb3.append(" object arguments (");
                sb3.append(string2);
                sb3.append(").");
                String strRelease = StringBuilderCache.release(sb3);
                strRelease.toString();
                throw new IllegalStateException(strRelease);
            }
        }
        this.LJJIJ.LJIIZILJ();
    }

    @Override // X.C0F5S
    public final <V, T> void LJJI(V v, Function2<? super T, ? super V, Unit> function2) {
        if (this.LJJJI) {
            C2386751IOo c2386751IOo = this.LJJJ.LIZ;
            C1IP6 c1ip6 = new AbstractC2386741IOn() { // from class: X.1IP6
                @Override // X.AbstractC2386741IOn
                public final String LIZJ(int i) {
                    if (i == 0) {
                        return "value";
                    }
                    if (i == 1) {
                        return "block";
                    }
                    return super.LIZJ(i);
                }

                @Override // X.AbstractC2386741IOn
                public final void LIZ(C1IP2 c1ip2, C1IP8 c1ip8, C2386701IOj c2386701IOj, C2386301IMv c2386301IMv) {
                    ((Function2) c1ip2.LIZIZ(1)).invoke(c1ip8.getCurrent(), c1ip2.LIZIZ(0));
                }
            };
            c2386751IOo.LJFF(c1ip6);
            C2386801IOt.LIZIZ(c2386751IOo, 0, v);
            Intrinsics.checkNotNull(function2, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2);
            C2386801IOt.LIZIZ(c2386751IOo, 1, function2);
            if (c2386751IOo.LJI == C2386751IOo.LIZIZ(c1ip6.LIZ) && c2386751IOo.LJII == C2386751IOo.LIZIZ(c1ip6.LIZIZ)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i = c1ip6.LIZ;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (((1 << i3) & c2386751IOo.LJI) != 0) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(c1ip6.LIZIZ(i3));
                    i2++;
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb2 = new StringBuilder();
            int i4 = c1ip6.LIZIZ;
            int i5 = 0;
            for (int i6 = 0; i6 < i4; i6++) {
                if (((1 << i6) & c2386751IOo.LJII) != 0) {
                    if (i2 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(c1ip6.LIZJ(i6));
                    i5++;
                }
            }
            String string2 = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Error while pushing ");
            sb3.append(c1ip6);
            sb3.append(". Not all arguments were provided. Missing ");
            sb3.append(i2);
            sb3.append(" int arguments (");
            sb3.append(string);
            sb3.append(") and ");
            sb3.append(i5);
            sb3.append(" object arguments (");
            sb3.append(string2);
            sb3.append(").");
            String strRelease = StringBuilderCache.release(sb3);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        C2386671IOg c2386671IOg = this.LJJIL;
        c2386671IOg.LJFF();
        C2386751IOo c2386751IOo2 = c2386671IOg.LIZIZ.LIZ;
        C1IP6 c1ip62 = new AbstractC2386741IOn() { // from class: X.1IP6
            @Override // X.AbstractC2386741IOn
            public final String LIZJ(int i7) {
                if (i7 == 0) {
                    return "value";
                }
                if (i7 == 1) {
                    return "block";
                }
                return super.LIZJ(i7);
            }

            @Override // X.AbstractC2386741IOn
            public final void LIZ(C1IP2 c1ip2, C1IP8 c1ip8, C2386701IOj c2386701IOj, C2386301IMv c2386301IMv) {
                ((Function2) c1ip2.LIZIZ(1)).invoke(c1ip8.getCurrent(), c1ip2.LIZIZ(0));
            }
        };
        c2386751IOo2.LJFF(c1ip62);
        C2386801IOt.LIZIZ(c2386751IOo2, 0, v);
        Intrinsics.checkNotNull(function2, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2);
        C2386801IOt.LIZIZ(c2386751IOo2, 1, function2);
        if (c2386751IOo2.LJI == C2386751IOo.LIZIZ(c1ip62.LIZ) && c2386751IOo2.LJII == C2386751IOo.LIZIZ(c1ip62.LIZIZ)) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        int i7 = c1ip62.LIZ;
        int i8 = 0;
        for (int i9 = 0; i9 < i7; i9++) {
            if (((1 << i9) & c2386751IOo2.LJI) != 0) {
                if (i8 > 0) {
                    sb4.append(", ");
                }
                sb4.append(c1ip62.LIZIZ(i9));
                i8++;
            }
        }
        String string3 = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string3, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb5 = new StringBuilder();
        int i10 = c1ip62.LIZIZ;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            if (((1 << i12) & c2386751IOo2.LJII) != 0) {
                if (i8 > 0) {
                    sb5.append(", ");
                }
                sb5.append(c1ip62.LIZJ(i12));
                i11++;
            }
        }
        String string4 = sb5.toString();
        Intrinsics.checkNotNullExpressionValue(string4, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("Error while pushing ");
        sb6.append(c1ip62);
        sb6.append(". Not all arguments were provided. Missing ");
        sb6.append(i8);
        sb6.append(" int arguments (");
        sb6.append(string3);
        sb6.append(") and ");
        sb6.append(i11);
        sb6.append(" object arguments (");
        sb6.append(string4);
        sb6.append(").");
        String strRelease2 = StringBuilderCache.release(sb6);
        strRelease2.toString();
        throw new IllegalStateException(strRelease2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        if (r3 != 126665345) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJJIJLIJ(int r8, int r9, int r10) {
        /*
            r7 = this;
            if (r8 == r9) goto L2d
            X.1IOh r6 = r7.LJJIJ
            int[] r5 = r6.LIZIZ
            int r4 = r8 * 5
            int r0 = r4 + 1
            r1 = r5[r0]
            r0 = 536870912(0x20000000, float:1.0842022E-19)
            r1 = r1 & r0
            r3 = 0
            if (r1 == 0) goto L55
            r0 = 1
        L13:
            r2 = 126665345(0x78cc281, float:2.1179178E-34)
            if (r0 == 0) goto L37
            java.lang.Object r1 = r6.LJIIL(r8, r5)
            if (r1 == 0) goto L57
            boolean r0 = r1 instanceof java.lang.Enum
            if (r0 == 0) goto L2e
            java.lang.Enum r1 = (java.lang.Enum) r1
            int r3 = r1.ordinal()
        L28:
            if (r3 != r2) goto L57
        L2a:
            r10 = 126665345(0x78cc281, float:2.1179178E-34)
        L2d:
            return r10
        L2e:
            boolean r0 = r1 instanceof X.C0FQT
            if (r0 != 0) goto L2a
            int r3 = r1.hashCode()
            goto L28
        L37:
            r3 = r5[r4]
            r0 = 207(0xcf, float:2.9E-43)
            if (r3 != r0) goto L28
            java.lang.Object r1 = r6.LIZIZ(r8, r5)
            if (r1 == 0) goto L57
            X.0F5X r0 = X.C0F5S.LIZ
            r0.getClass()
            X.0F5Y r0 = X.C0F5X.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L57
            int r3 = r1.hashCode()
            goto L28
        L55:
            r0 = 0
            goto L13
        L57:
            X.1IOh r0 = r7.LJJIJ
            int r0 = r0.LJIILIIL(r8)
            int r1 = r7.LJJIJLIJ(r0, r9, r10)
            r0 = 3
            int r10 = java.lang.Integer.rotateLeft(r1, r0)
            r10 = r10 ^ r3
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.LJJIJLIJ(int, int, int):int");
    }

    public final void LJJJLZIJ(C0FQT c0fqt, C0FRQ c0frq, Object obj) {
        boolean z;
        LJ(126665345, c0fqt);
        LJJJZ();
        LJLILLLLZI(obj);
        int i = this.LJJJIL;
        try {
            this.LJJJIL = 126665345;
            if (this.LJJJI) {
                C2386701IOj.LJIJ(this.LJJIJIIJIL);
            }
            if (!this.LJJJI && !Intrinsics.areEqual(this.LJJIJ.LJ(), c0frq)) {
                z = true;
                LJJLIIIJILLIZJL(c0frq);
            } else {
                z = false;
            }
            LJJLIIJ(202, C2386691IOi.LIZJ, 0, c0frq);
            this.LJJIJL = null;
            boolean z2 = this.LJIL;
            this.LJIL = z;
            C2305101F4n.LIZ(this, new ComposableLambdaImpl(316014703, new ALambdaS584S0200000_8(c0fqt, (C0FQT<Object>) obj, (Object) 5), true));
            this.LJIL = z2;
        } finally {
            LJJJJ(false);
            this.LJJIJL = null;
            this.LJJJIL = i;
            LJJJJ(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJJI(int r7, int r8, int r9) {
        /*
            r6 = this;
            X.1IOh r5 = r6.LJJIJ
            if (r7 == r8) goto L76
            if (r7 == r9) goto Lf
            if (r8 == r9) goto Lf
            int r0 = r5.LJIILIIL(r7)
            if (r0 != r8) goto L23
            r9 = r8
        Lf:
            if (r7 <= 0) goto L78
            if (r7 == r9) goto L78
            boolean r0 = r5.LJIIIIZZ(r7)
            if (r0 == 0) goto L1e
            X.1IOg r0 = r6.LJJIL
            r0.LJ()
        L1e:
            int r7 = r5.LJIILIIL(r7)
            goto Lf
        L23:
            int r0 = r5.LJIILIIL(r8)
            if (r0 == r7) goto L76
            int r1 = r5.LJIILIIL(r7)
            int r0 = r5.LJIILIIL(r8)
            if (r1 != r0) goto L38
            int r9 = r5.LJIILIIL(r7)
            goto Lf
        L38:
            r4 = 0
            r0 = r7
            r3 = 0
        L3b:
            if (r0 <= 0) goto L46
            if (r0 == r9) goto L46
            int r0 = r5.LJIILIIL(r0)
            int r3 = r3 + 1
            goto L3b
        L46:
            r0 = r8
            r2 = 0
        L48:
            if (r0 <= 0) goto L53
            if (r0 == r9) goto L53
            int r0 = r5.LJIILIIL(r0)
            int r2 = r2 + 1
            goto L48
        L53:
            int r1 = r3 - r2
            r9 = r7
            r0 = 0
        L57:
            if (r0 >= r1) goto L60
            int r9 = r5.LJIILIIL(r9)
            int r0 = r0 + 1
            goto L57
        L60:
            int r2 = r2 - r3
            r0 = r8
        L62:
            if (r4 >= r2) goto L6b
            int r0 = r5.LJIILIIL(r0)
            int r4 = r4 + 1
            goto L62
        L6b:
            if (r9 == r0) goto Lf
            int r9 = r5.LJIILIIL(r9)
            int r0 = r5.LJIILIIL(r0)
            goto L6b
        L76:
            r9 = r7
            goto Lf
        L78:
            r6.LJJJIL(r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.LJJLIIIJJI(int, int, int):void");
    }

    public final void LJL(int i, Object obj, Object obj2) {
        if (obj == null) {
            if (obj2 != null && i == 207) {
                C0F5S.LIZ.getClass();
                if (!Intrinsics.areEqual(obj2, C0F5X.LIZIZ)) {
                    this.LJJJIL = obj2.hashCode() ^ Integer.rotateLeft(this.LJJJIL, 3);
                    return;
                }
            }
            this.LJJJIL = i ^ Integer.rotateLeft(this.LJJJIL, 3);
            return;
        }
        if (obj instanceof Enum) {
            this.LJJJIL = ((Enum) obj).ordinal() ^ Integer.rotateLeft(this.LJJJIL, 3);
        } else {
            this.LJJJIL = obj.hashCode() ^ Integer.rotateLeft(this.LJJJIL, 3);
        }
    }

    public final void LJLI(int i, Object obj, Object obj2) {
        if (obj == null) {
            if (obj2 != null && i == 207) {
                C0F5S.LIZ.getClass();
                if (!Intrinsics.areEqual(obj2, C0F5X.LIZIZ)) {
                    this.LJJJIL = Integer.rotateRight(obj2.hashCode() ^ this.LJJJIL, 3);
                    return;
                }
            }
            this.LJJJIL = Integer.rotateRight(i ^ this.LJJJIL, 3);
            return;
        }
        if (obj instanceof Enum) {
            this.LJJJIL = Integer.rotateRight(((Enum) obj).ordinal() ^ this.LJJJIL, 3);
        } else {
            this.LJJJIL = Integer.rotateRight(obj.hashCode() ^ this.LJJJIL, 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x015e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0154  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int LJJLIIIJL(androidx.compose.runtime.ComposerImpl r18, int r19, boolean r20, int r21) {
        /*
            Method dump skipped, instructions count: 641
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.LJJLIIIJL(androidx.compose.runtime.ComposerImpl, int, boolean, int):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIJ(int r14, java.lang.Object r15, int r16, java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 818
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.LJJLIIJ(int, java.lang.Object, int, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0051 A[Catch: all -> 0x005a, TRY_LEAVE, TryCatch #0 {all -> 0x005a, blocks: (B:3:0x0005, B:5:0x0011, B:7:0x0025, B:9:0x002c, B:11:0x003d, B:10:0x0039, B:16:0x0047, B:17:0x004b, B:19:0x0051), top: B:25:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <R> R LJJLI(X.C0FQQ r11, X.C0FQQ r12, java.lang.Integer r13, java.util.List<kotlin.Pair<X.C1IOV, androidx.compose.runtime.collection.IdentityArraySet<java.lang.Object>>> r14, kotlin.jvm.functions.Function0<? extends R> r15) {
        /*
            r10 = this;
            boolean r5 = r10.LJJIIZI
            int r4 = r10.LJIIJ
            r0 = 1
            r10.LJJIIZI = r0     // Catch: java.lang.Throwable -> L5a
            r0 = 0
            r10.LJIIJ = r0     // Catch: java.lang.Throwable -> L5a
            int r8 = r14.size()     // Catch: java.lang.Throwable -> L5a
            r7 = 0
        Lf:
            if (r7 >= r8) goto L40
            java.lang.Object r0 = r14.get(r7)     // Catch: java.lang.Throwable -> L5a
            kotlin.Pair r0 = (kotlin.Pair) r0     // Catch: java.lang.Throwable -> L5a
            java.lang.Object r6 = r0.getFirst()     // Catch: java.lang.Throwable -> L5a
            X.1IOV r6 = (X.C1IOV) r6     // Catch: java.lang.Throwable -> L5a
            java.lang.Object r0 = r0.getSecond()     // Catch: java.lang.Throwable -> L5a
            androidx.compose.runtime.collection.IdentityArraySet r0 = (androidx.compose.runtime.collection.IdentityArraySet) r0     // Catch: java.lang.Throwable -> L5a
            if (r0 == 0) goto L39
            java.lang.Object[] r9 = r0.b     // Catch: java.lang.Throwable -> L5a
            int r3 = r0.a     // Catch: java.lang.Throwable -> L5a
            r2 = 0
        L2a:
            if (r2 >= r3) goto L3d
            r1 = r9[r2]     // Catch: java.lang.Throwable -> L5a
            java.lang.String r0 = "null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)     // Catch: java.lang.Throwable -> L5a
            r10.LJJZZIII(r6, r1)     // Catch: java.lang.Throwable -> L5a
            int r2 = r2 + 1
            goto L2a
        L39:
            r0 = 0
            r10.LJJZZIII(r6, r0)     // Catch: java.lang.Throwable -> L5a
        L3d:
            int r7 = r7 + 1
            goto Lf
        L40:
            if (r11 == 0) goto L51
            if (r13 == 0) goto L45
            goto L47
        L45:
            r0 = -1
            goto L4b
        L47:
            int r0 = r13.intValue()     // Catch: java.lang.Throwable -> L5a
        L4b:
            java.lang.Object r0 = r11.LJIILLIIL(r12, r0, r15)     // Catch: java.lang.Throwable -> L5a
            if (r0 != 0) goto L55
        L51:
            java.lang.Object r0 = r15.invoke()     // Catch: java.lang.Throwable -> L5a
        L55:
            r10.LJJIIZI = r5
            r10.LJIIJ = r4
            return r0
        L5a:
            r0 = move-exception
            r10.LJJIIZI = r5
            r10.LJIIJ = r4
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.LJJLI(X.0FQQ, X.0FQQ, java.lang.Integer, java.util.List, kotlin.jvm.functions.Function0):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.1IPU] */
    public ComposerImpl(C391600FGx c391600FGx, AbstractC2386651IOe abstractC2386651IOe, C1IOS c1ios, Set set, C1IOX c1iox, C1IOX c1iox2, C0FQQ c0fqq) {
        this.LIZIZ = c391600FGx;
        this.LIZJ = abstractC2386651IOe;
        this.LIZLLL = c1ios;
        this.LJ = set;
        this.LJFF = c1iox;
        this.LJI = c1iox2;
        this.LJII = c0fqq;
        C2386681IOh c2386681IOhLIZLLL = c1ios.LIZLLL();
        c2386681IOhLIZLLL.LIZJ();
        this.LJJIJ = c2386681IOhLIZLLL;
        C1IOS c1ios2 = new C1IOS();
        this.LJJIJIIJI = c1ios2;
        C2386701IOj c2386701IOjLJ = c1ios2.LJ();
        c2386701IOjLJ.LIZLLL();
        this.LJJIJIIJIL = c2386701IOjLJ;
        this.LJJIL = new C2386671IOg(this, c1iox);
        C2386681IOh c2386681IOhLIZLLL2 = this.LJJIJIIJI.LIZLLL();
        try {
            C1GOJ c1gojLIZ = c2386681IOhLIZLLL2.LIZ(0);
            c2386681IOhLIZLLL2.LIZJ();
            this.LJJIZ = c1gojLIZ;
            this.LJJJ = new C1IPS();
        } catch (Throwable th) {
            c2386681IOhLIZLLL2.LIZJ();
            throw th;
        }
    }
}
