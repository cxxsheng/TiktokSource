package androidx.compose.ui.semantics;

import X.C0EX3;
import X.C0EYM;
import X.C0F47;
import X.C0F8F;
import X.C0FK2;
import X.C0FK7;
import X.C0FL1;
import X.C0FLM;
import X.C0FLQ;
import X.C370530EXw;
import X.C390390FCg;
import X.C392360FJv;
import X.C392820FLp;
import X.C393320FNn;
import X.InterfaceC372210Ebo;
import X.InterfaceC390020FAv;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS59S1000000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes54.dex */
public final class SemanticsNode {
    public final C0FK7 LIZ;
    public final boolean LIZIZ;
    public final LayoutNode LIZJ;
    public final C0FLM LIZLLL;
    public boolean LJ;
    public SemanticsNode LJFF;
    public final int LJI;

    public final List<SemanticsNode> LJIIIZ() {
        return LJI(false, true);
    }

    public final boolean LJIIJ() {
        if (this.LIZIZ && this.LIZLLL.b) {
            return true;
        }
        return false;
    }

    public final C370530EXw LJ() {
        C370530EXw c370530EXwLJJIIJ;
        NodeCoordinator nodeCoordinatorLIZJ = LIZJ();
        if (nodeCoordinatorLIZJ == null || !nodeCoordinatorLIZJ.isAttached() || (c370530EXwLJJIIJ = C392360FJv.LIZIZ(nodeCoordinatorLIZJ).LJJIIJ(nodeCoordinatorLIZJ, true)) == null) {
            return C370530EXw.LJ;
        }
        return c370530EXwLJJIIJ;
    }

    public final NodeCoordinator LIZJ() {
        if (this.LJ) {
            SemanticsNode semanticsNodeLJIIIIZZ = LJIIIIZZ();
            if (semanticsNodeLJIIIIZZ != null) {
                return semanticsNodeLJIIIIZZ.LIZJ();
            }
            return null;
        }
        InterfaceC390020FAv interfaceC390020FAvLIZJ = C0FL1.LIZJ(this.LIZJ);
        if (interfaceC390020FAvLIZJ == null) {
            interfaceC390020FAvLIZJ = this.LIZ;
        }
        return C0FK2.LIZLLL(interfaceC390020FAvLIZJ, 8);
    }

    public final C0FLM LJII() {
        if (LJIIJ()) {
            C0FLM c0flm = this.LIZLLL;
            c0flm.getClass();
            C0FLM c0flm2 = new C0FLM();
            c0flm2.b = c0flm.b;
            c0flm2.c = c0flm.c;
            c0flm2.a.putAll(c0flm.a);
            LJIIL(c0flm2);
            return c0flm2;
        }
        return this.LIZLLL;
    }

    public final SemanticsNode LJIIIIZZ() {
        LayoutNode layoutNodeLIZIZ;
        SemanticsNode semanticsNode = this.LJFF;
        if (semanticsNode != null) {
            return semanticsNode;
        }
        if ((!this.LIZIZ || (layoutNodeLIZIZ = C0FL1.LIZIZ(this.LIZJ, AFLambdaS360S0000000_8.get$arr$(94))) == null) && (layoutNodeLIZIZ = C0FL1.LIZIZ(this.LIZJ, AFLambdaS360S0000000_8.get$arr$(95))) == null) {
            return null;
        }
        return C0FL1.LIZ(layoutNodeLIZIZ, this.LIZIZ);
    }

    public final boolean LJIIJJI() {
        if (!this.LJ && LJIIIZ().isEmpty() && C0FL1.LIZIZ(this.LIZJ, AFLambdaS360S0000000_8.get$arr$(93)) == null) {
            return true;
        }
        return false;
    }

    public final C370530EXw LJFF() {
        NodeCoordinator nodeCoordinatorLIZJ = LIZJ();
        if (nodeCoordinatorLIZJ != null && nodeCoordinatorLIZJ.isAttached()) {
            InterfaceC372210Ebo interfaceC372210EboLIZIZ = C392360FJv.LIZIZ(nodeCoordinatorLIZJ);
            C370530EXw c370530EXwLJJIIJ = C392360FJv.LIZIZ(nodeCoordinatorLIZJ).LJJIIJ(nodeCoordinatorLIZJ, true);
            float fLIZ = (int) (interfaceC372210EboLIZIZ.LIZ() >> 32);
            float fLIZIZ = C0F47.LIZIZ(interfaceC372210EboLIZIZ.LIZ());
            float fCoerceIn = RangesKt___RangesKt.coerceIn(c370530EXwLJJIIJ.LIZ, 0.0f, fLIZ);
            float fCoerceIn2 = RangesKt___RangesKt.coerceIn(c370530EXwLJJIIJ.LIZIZ, 0.0f, fLIZIZ);
            float fCoerceIn3 = RangesKt___RangesKt.coerceIn(c370530EXwLJJIIJ.LIZJ, 0.0f, fLIZ);
            float fCoerceIn4 = RangesKt___RangesKt.coerceIn(c370530EXwLJJIIJ.LIZLLL, 0.0f, fLIZIZ);
            if (fCoerceIn != fCoerceIn3 && fCoerceIn2 != fCoerceIn4) {
                long jLJJIZ = interfaceC372210EboLIZIZ.LJJIZ(C0EX3.LIZ(fCoerceIn, fCoerceIn2));
                long jLJJIZ2 = interfaceC372210EboLIZIZ.LJJIZ(C0EX3.LIZ(fCoerceIn3, fCoerceIn2));
                long jLJJIZ3 = interfaceC372210EboLIZIZ.LJJIZ(C0EX3.LIZ(fCoerceIn3, fCoerceIn4));
                long jLJJIZ4 = interfaceC372210EboLIZIZ.LJJIZ(C0EX3.LIZ(fCoerceIn, fCoerceIn4));
                return new C370530EXw(ComparisonsKt___ComparisonsJvmKt.minOf(C0EYM.LIZLLL(jLJJIZ), C0EYM.LIZLLL(jLJJIZ2), C0EYM.LIZLLL(jLJJIZ4), C0EYM.LIZLLL(jLJJIZ3)), ComparisonsKt___ComparisonsJvmKt.minOf(C0EYM.LJ(jLJJIZ), C0EYM.LJ(jLJJIZ2), C0EYM.LJ(jLJJIZ4), C0EYM.LJ(jLJJIZ3)), ComparisonsKt___ComparisonsJvmKt.maxOf(C0EYM.LIZLLL(jLJJIZ), C0EYM.LIZLLL(jLJJIZ2), C0EYM.LIZLLL(jLJJIZ4), C0EYM.LIZLLL(jLJJIZ3)), ComparisonsKt___ComparisonsJvmKt.maxOf(C0EYM.LJ(jLJJIZ), C0EYM.LJ(jLJJIZ2), C0EYM.LJ(jLJJIZ4), C0EYM.LJ(jLJJIZ3)));
            }
            return C370530EXw.LJ;
        }
        return C370530EXw.LJ;
    }

    public final void LIZLLL(List list) {
        List<SemanticsNode> listLJIILIIL = LJIILIIL(false);
        int size = listLJIILIIL.size();
        for (int i = 0; i < size; i++) {
            SemanticsNode semanticsNode = listLJIILIIL.get(i);
            if (semanticsNode.LJIIJ()) {
                list.add(semanticsNode);
            } else if (!semanticsNode.LIZLLL.c) {
                semanticsNode.LIZLLL(list);
            }
        }
    }

    public final void LJIIL(C0FLM c0flm) {
        if (!this.LIZLLL.c) {
            List<SemanticsNode> listLJIILIIL = LJIILIIL(false);
            int size = listLJIILIIL.size();
            for (int i = 0; i < size; i++) {
                SemanticsNode semanticsNode = listLJIILIIL.get(i);
                if (!semanticsNode.LJIIJ()) {
                    for (Map.Entry entry : ((LinkedHashMap) semanticsNode.LIZLLL.a).entrySet()) {
                        C0FLQ<?> c0flq = (C0FLQ) entry.getKey();
                        Object value = entry.getValue();
                        Object obj = ((LinkedHashMap) c0flm.a).get(c0flq);
                        Intrinsics.checkNotNull(c0flq, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>");
                        Object objInvoke = c0flq.LIZIZ.invoke(obj, value);
                        if (objInvoke != null) {
                            c0flm.a.put(c0flq, objInvoke);
                        }
                    }
                    semanticsNode.LJIIL(c0flm);
                }
            }
        }
    }

    public final List<SemanticsNode> LJIILIIL(boolean z) {
        List list;
        String str;
        if (this.LJ) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        LIZIZ(this.LIZJ, arrayList);
        if (z) {
            C393320FNn c393320FNn = (C393320FNn) SemanticsConfigurationKt.LIZ(this.LIZLLL, SemanticsProperties.LJIJ);
            if (c393320FNn != null && this.LIZLLL.b && (!arrayList.isEmpty())) {
                arrayList.add(LIZ(c393320FNn, new ALambdaS892S0100000_8(c393320FNn, 83)));
            }
            C0FLM c0flm = this.LIZLLL;
            C0FLQ<List<String>> c0flq = SemanticsProperties.LIZIZ;
            if (c0flm.LIZLLL(c0flq) && (!arrayList.isEmpty())) {
                C0FLM c0flm2 = this.LIZLLL;
                if (c0flm2.b && (list = (List) SemanticsConfigurationKt.LIZ(c0flm2, c0flq)) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull(list)) != null) {
                    arrayList.add(0, LIZ(null, new ALambdaS59S1000000_8(str, 1)));
                }
            }
        }
        return arrayList;
    }

    public final SemanticsNode LIZ(C393320FNn c393320FNn, Function1<? super C0F8F, Unit> function1) {
        int i;
        int i2;
        C0FLM c0flm = new C0FLM();
        c0flm.b = false;
        c0flm.c = false;
        function1.invoke(c0flm);
        C390390FCg c390390FCg = new C390390FCg(function1);
        if (c393320FNn != null) {
            i = this.LJI;
            i2 = 1000000000;
        } else {
            i = this.LJI;
            i2 = 2000000000;
        }
        SemanticsNode semanticsNode = new SemanticsNode(c390390FCg, false, new LayoutNode(true, i + i2), c0flm);
        semanticsNode.LJ = true;
        semanticsNode.LJFF = this;
        return semanticsNode;
    }

    public final void LIZIZ(LayoutNode layoutNode, List<SemanticsNode> list) {
        C392820FLp<LayoutNode> c392820FLpLJJII = layoutNode.LJJII();
        int i = c392820FLpLJJII.c;
        if (i > 0) {
            LayoutNode[] layoutNodeArr = c392820FLpLJJII.a;
            int i2 = 0;
            do {
                LayoutNode layoutNode2 = layoutNodeArr[i2];
                if (layoutNode2.LJJIJIL()) {
                    if (layoutNode2.x.LIZJ(8)) {
                        ((ArrayList) list).add(C0FL1.LIZ(layoutNode2, this.LIZIZ));
                    } else {
                        LIZIZ(layoutNode2, list);
                    }
                }
                i2++;
            } while (i2 < i);
        }
    }

    public final List<SemanticsNode> LJI(boolean z, boolean z2) {
        if (!z && this.LIZLLL.c) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (LJIIJ()) {
            ArrayList arrayList = new ArrayList();
            LIZLLL(arrayList);
            return arrayList;
        }
        return LJIILIIL(z2);
    }

    public SemanticsNode(C0FK7 c0fk7, boolean z, LayoutNode layoutNode, C0FLM c0flm) {
        this.LIZ = c0fk7;
        this.LIZIZ = z;
        this.LIZJ = layoutNode;
        this.LIZLLL = c0flm;
        this.LJI = layoutNode.b;
    }
}
