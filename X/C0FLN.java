package X;

import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;

/* renamed from: X.0FLN, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FLN {
    public static final boolean LIZIZ(SemanticsNode semanticsNode) {
        if (SemanticsConfigurationKt.LIZ(semanticsNode.LJII(), SemanticsProperties.LJI) == null && SemanticsConfigurationKt.LIZ(semanticsNode.LJII(), SemanticsProperties.LJFF) == null) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    public static final boolean LIZ(List<SemanticsNode> list) {
        ?? EmptyList;
        long j;
        if (list.size() < 2) {
            return true;
        }
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.size() != 0 && arrayList.size() != 1) {
            EmptyList = new ArrayList();
            Object obj = arrayList.get(0);
            int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(list);
            int i = 0;
            while (i < lastIndex) {
                i++;
                Object obj2 = arrayList.get(i);
                SemanticsNode semanticsNode = (SemanticsNode) obj2;
                SemanticsNode semanticsNode2 = (SemanticsNode) obj;
                EmptyList.add(new C0EYM(C0EX3.LIZ(Math.abs(C0EYM.LIZLLL(semanticsNode2.LJ().LIZ()) - C0EYM.LIZLLL(semanticsNode.LJ().LIZ())), Math.abs(C0EYM.LJ(semanticsNode2.LJ().LIZ()) - C0EYM.LJ(semanticsNode.LJ().LIZ())))));
                obj = obj2;
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (EmptyList.size() == 1) {
            j = ((C0EYM) CollectionsKt___CollectionsKt.first((List) EmptyList)).LIZ;
        } else if (!EmptyList.isEmpty()) {
            Object objFirst = CollectionsKt___CollectionsKt.first((List<? extends Object>) EmptyList);
            int lastIndex2 = CollectionsKt__CollectionsKt.getLastIndex(EmptyList);
            if (1 <= lastIndex2) {
                int i2 = 1;
                while (true) {
                    objFirst = new C0EYM(C0EYM.LJII(((C0EYM) objFirst).LIZ, ((C0EYM) EmptyList.get(i2)).LIZ));
                    if (i2 == lastIndex2) {
                        break;
                    }
                    i2++;
                }
            }
            j = ((C0EYM) objFirst).LIZ;
        } else {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        if (C0EYM.LJ(j) < C0EYM.LIZLLL(j)) {
            return true;
        }
        return false;
    }

    public static final void LIZJ(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, SemanticsNode semanticsNode) {
        int i;
        if (SemanticsConfigurationKt.LIZ(semanticsNode.LJII(), SemanticsProperties.LJII) != null) {
            accessibilityNodeInfoCompat.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(0, 0, 0, 0, false, ((Boolean) semanticsNode.LJII().LJI(SemanticsProperties.LJJIFFI, AFLambdaS304S0000000_8.get$arr$(56))).booleanValue()));
        }
        SemanticsNode semanticsNodeLJIIIIZZ = semanticsNode.LJIIIIZZ();
        if (semanticsNodeLJIIIIZZ != null && SemanticsConfigurationKt.LIZ(semanticsNodeLJIIIIZZ.LJII(), SemanticsProperties.LJFF) != null) {
            C385830Exm c385830Exm = (C385830Exm) SemanticsConfigurationKt.LIZ(semanticsNodeLJIIIIZZ.LJII(), SemanticsProperties.LJI);
            if ((c385830Exm != null && (c385830Exm.LIZ < 0 || c385830Exm.LIZIZ < 0)) || !semanticsNode.LJII().LIZLLL(SemanticsProperties.LJJIFFI)) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            List<SemanticsNode> listLJIIIZ = semanticsNodeLJIIIIZZ.LJIIIZ();
            int size = listLJIIIZ.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                SemanticsNode semanticsNode2 = listLJIIIZ.get(i3);
                if (semanticsNode2.LJII().LIZLLL(SemanticsProperties.LJJIFFI)) {
                    arrayList.add(semanticsNode2);
                    if (semanticsNode2.LIZJ.LJJIFFI() < semanticsNode.LIZJ.LJJIFFI()) {
                        i2++;
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                if (LIZ(arrayList)) {
                    i = 0;
                } else {
                    i = i2;
                    i2 = 0;
                }
                AccessibilityNodeInfoCompat.CollectionItemInfoCompat collectionItemInfoCompatObtain = AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(i, 1, i2, 1, false, ((Boolean) semanticsNode.LJII().LJI(SemanticsProperties.LJJIFFI, AFLambdaS304S0000000_8.get$arr$(55))).booleanValue());
                if (collectionItemInfoCompatObtain != null) {
                    accessibilityNodeInfoCompat.setCollectionItemInfo(collectionItemInfoCompatObtain);
                }
            }
        }
    }
}
