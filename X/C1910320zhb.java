package X;

import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.data.DitoStyle;
import com.bytedance.ies.ugc.aweme.dito.view.VisibleState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* renamed from: X.0zhb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1910320zhb {
    public static final /* synthetic */ int LJFF = 0;
    public DitoNode LIZ;
    public final String LIZIZ;
    public final C1910320zhb LIZJ;
    public final List<C1910320zhb> LIZLLL;
    public VisibleState LJ;

    public final boolean LJIJI() {
        String type;
        DitoNode ditoNode = this.LIZ;
        if (ditoNode != null) {
            type = ditoNode.getType();
        } else {
            type = null;
        }
        return Intrinsics.areEqual(type, "component");
    }

    public final int LJII() {
        int size = this.LIZLLL.size();
        int iLJII = 0;
        for (int i = 0; i < size; i++) {
            DitoNode ditoNode = this.LIZLLL.get(i).LIZ;
            if (ditoNode != null && ditoNode.isComponentNode()) {
                iLJII++;
            } else {
                iLJII += this.LIZLLL.get(i).LJII();
            }
        }
        return iLJII;
    }

    public final C1910320zhb LJIIL() {
        String type;
        DitoStyle style;
        C1910320zhb c1910320zhb = this.LIZJ;
        if (c1910320zhb == null) {
            return null;
        }
        DitoNode ditoNode = c1910320zhb.LIZ;
        if (ditoNode != null) {
            type = ditoNode.getType();
        } else {
            type = null;
        }
        if (!Intrinsics.areEqual(type, "group")) {
            return null;
        }
        DitoNode ditoNode2 = c1910320zhb.LIZ;
        if (ditoNode2 != null && (style = ditoNode2.getStyle()) != null && style.getBackgroundColor() != null) {
            return c1910320zhb;
        }
        return c1910320zhb.LJIIL();
    }

    public final C1910320zhb LJIILIIL() {
        String type;
        DitoStyle style;
        C1910320zhb c1910320zhb = this.LIZJ;
        if (c1910320zhb == null) {
            return null;
        }
        DitoNode ditoNode = c1910320zhb.LIZ;
        if (ditoNode != null) {
            type = ditoNode.getType();
        } else {
            type = null;
        }
        if (!Intrinsics.areEqual(type, "group")) {
            return null;
        }
        DitoNode ditoNode2 = c1910320zhb.LIZ;
        if (ditoNode2 != null && (style = ditoNode2.getStyle()) != null && style.getCornerRadius() != null) {
            return c1910320zhb;
        }
        return c1910320zhb.LJIILIIL();
    }

    public final int LJIJ() {
        List<C1910320zhb> list;
        IntRange indices;
        int first;
        int last;
        C1910320zhb c1910320zhb = this.LIZJ;
        if (c1910320zhb != null && (list = c1910320zhb.LIZLLL) != null && (indices = CollectionsKt__CollectionsKt.getIndices(list)) != null && (first = indices.getFirst()) <= (last = indices.getLast())) {
            int i = 0;
            for (first = indices.getFirst(); !Intrinsics.areEqual(this.LIZJ.LIZLLL.get(first), this); first++) {
                if (this.LIZJ.LIZLLL.get(first).LIZ != null) {
                    i++;
                }
                if (first != last) {
                }
            }
            return i;
        }
        return 0;
    }

    public static String LJIIIZ(C1910320zhb c1910320zhb) {
        String type = null;
        if (c1910320zhb == null) {
            return null;
        }
        DitoNode ditoNode = c1910320zhb.LIZ;
        if (ditoNode != null) {
            type = ditoNode.getType();
        }
        if (Intrinsics.areEqual(type, "container")) {
            return c1910320zhb.LIZIZ;
        }
        return LJIIIZ(c1910320zhb.LIZJ);
    }

    public final boolean LIZ(C1910320zhb c1910320zhb) {
        C1910320zhb c1910320zhb2 = this;
        while (true) {
            String str = null;
            if (c1910320zhb2 != null && c1910320zhb2.LIZJ != null) {
                String str2 = c1910320zhb2.LIZIZ;
                if (c1910320zhb != null) {
                    str = c1910320zhb.LIZIZ;
                }
                if (Intrinsics.areEqual(str2, str)) {
                    return true;
                }
                c1910320zhb2 = c1910320zhb2.LIZJ;
            } else {
                return false;
            }
        }
    }

    public static C1910320zhb LIZLLL(C1910320zhb c1910320zhb) {
        String type;
        if (c1910320zhb == null) {
            return null;
        }
        DitoNode ditoNode = c1910320zhb.LIZ;
        if (ditoNode != null) {
            type = ditoNode.getType();
        } else {
            type = null;
        }
        if (Intrinsics.areEqual(type, "component")) {
            return c1910320zhb;
        }
        List<C1910320zhb> list = c1910320zhb.LIZLLL;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C1910320zhb c1910320zhbLIZLLL = LIZLLL(list.get(i));
            if (c1910320zhbLIZLLL != null) {
                return c1910320zhbLIZLLL;
            }
        }
        return null;
    }

    public static String LJIIJ(C1910320zhb c1910320zhb) {
        if (c1910320zhb == null) {
            return null;
        }
        DitoNode ditoNode = c1910320zhb.LIZ;
        if (ditoNode == null) {
            return LJIIJ(c1910320zhb.LIZJ);
        }
        if (Intrinsics.areEqual(ditoNode.getType(), "container")) {
            return ditoNode.getSubType();
        }
        return LJIIJ(c1910320zhb.LIZJ);
    }

    public final void LJIIZILJ(List<C1910320zhb> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        DitoNode ditoNode = this.LIZ;
        if (ditoNode != null && ditoNode.getMultiColumn()) {
            Object objLastOrNull = CollectionsKt___CollectionsKt.lastOrNull((List<? extends Object>) this.LIZLLL);
            if (objLastOrNull != null) {
                ((ArrayList) list).add(objLastOrNull);
                return;
            }
            return;
        }
        Iterator<T> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            ((C1910320zhb) it.next()).LJIIZILJ(list);
        }
    }

    @Deprecated(message = "存在bug缺陷")
    public static C1910320zhb LJIILL(C1910320zhb c1910320zhb) {
        C1910320zhb c1910320zhb2;
        List<C1910320zhb> list;
        String type = null;
        if (c1910320zhb == null || (c1910320zhb2 = c1910320zhb.LIZJ) == null || (list = c1910320zhb2.LIZLLL) == null) {
            return null;
        }
        int iIndexOf = list.indexOf(c1910320zhb) - 1;
        if (iIndexOf < 0) {
            return LJIILL(c1910320zhb.LIZJ);
        }
        C1910320zhb c1910320zhb3 = list.get(iIndexOf);
        DitoNode ditoNode = c1910320zhb3.LIZ;
        if (ditoNode != null) {
            type = ditoNode.getType();
        }
        if (Intrinsics.areEqual(type, "component")) {
            return c1910320zhb3;
        }
        List<C1910320zhb> list2 = c1910320zhb3.LIZLLL;
        if (list2 != null && !list2.isEmpty()) {
            return LJIILL((C1910320zhb) CollectionsKt___CollectionsKt.last((List) c1910320zhb3.LIZLLL));
        }
        return LJIILL(c1910320zhb3);
    }

    public final int LJIIIIZZ(C1910320zhb treeNode) {
        boolean z;
        DitoNode ditoNode;
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        DitoNode ditoNode2 = treeNode.LIZ;
        if (ditoNode2 != null && ditoNode2.isComponentNode()) {
            z = true;
        } else {
            z = false;
        }
        if (z && (ditoNode = this.LIZ) != null && ditoNode.isGroupNode()) {
            int size = this.LIZLLL.size();
            int iLJII = -1;
            for (int i = 0; i < size; i++) {
                DitoNode ditoNode3 = this.LIZLLL.get(i).LIZ;
                if (ditoNode3 != null && ditoNode3.isComponentNode()) {
                    iLJII++;
                } else {
                    int iLJIIIIZZ = this.LIZLLL.get(i).LJIIIIZZ(treeNode);
                    if (iLJIIIIZZ == -1) {
                        iLJII += this.LIZLLL.get(i).LJII();
                    } else {
                        return iLJII + iLJIIIIZZ + 1;
                    }
                }
                if (Intrinsics.areEqual(this.LIZLLL.get(i), treeNode)) {
                    return iLJII;
                }
            }
        }
        return -1;
    }

    public static void LIZIZ(Map treeMap, C1910320zhb c1910320zhb) {
        Intrinsics.checkNotNullParameter(treeMap, "treeMap");
        if (c1910320zhb == null) {
            return;
        }
        for (C1910320zhb c1910320zhb2 : c1910320zhb.LIZLLL) {
            treeMap.remove(c1910320zhb2.LIZIZ);
            LIZIZ(treeMap, c1910320zhb2);
        }
    }

    public static void LJIJJ(Function1 shouldRemove, C1910320zhb c1910320zhb) {
        C1279410jI0 data;
        C1910320zhb c1910320zhb2;
        List<C1910320zhb> list;
        Intrinsics.checkNotNullParameter(shouldRemove, "shouldRemove");
        if (c1910320zhb == null) {
            return;
        }
        DitoNode ditoNode = c1910320zhb.LIZ;
        if (ditoNode != null) {
            data = ditoNode.getData();
        } else {
            data = null;
        }
        if (((Boolean) shouldRemove.invoke(data)).booleanValue() && (c1910320zhb2 = c1910320zhb.LIZJ) != null && (list = c1910320zhb2.LIZLLL) != null) {
            list.remove(c1910320zhb);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(c1910320zhb.LIZLLL);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            LJIJJ(shouldRemove, (C1910320zhb) it.next());
        }
    }

    public static void LJFF(List nodeList, Function1 function1, C1910320zhb c1910320zhb) {
        Intrinsics.checkNotNullParameter(nodeList, "nodeList");
        if (c1910320zhb == null) {
            return;
        }
        if (function1 == null || ((Boolean) function1.invoke(c1910320zhb)).booleanValue()) {
            ((ArrayList) nodeList).add(c1910320zhb);
        }
        Iterator<T> it = c1910320zhb.LIZLLL.iterator();
        while (it.hasNext()) {
            LJFF(nodeList, function1, (C1910320zhb) it.next());
        }
    }

    public static void LJI(List nodeList, Function1 method, C1910320zhb c1910320zhb) {
        Object rawData;
        Intrinsics.checkNotNullParameter(nodeList, "nodeList");
        Intrinsics.checkNotNullParameter(method, "method");
        if (c1910320zhb == null) {
            return;
        }
        DitoNode ditoNode = c1910320zhb.LIZ;
        if (ditoNode != null) {
            rawData = ditoNode.getRawData();
        } else {
            rawData = null;
        }
        if (((Boolean) method.invoke(rawData)).booleanValue()) {
            ((ArrayList) nodeList).add(c1910320zhb);
        }
        Iterator<T> it = c1910320zhb.LIZLLL.iterator();
        while (it.hasNext()) {
            LJI(nodeList, method, (C1910320zhb) it.next());
        }
    }

    public static C1910320zhb LJIILLIIL(C1910320zhb c1910320zhb, C1910320zhb c1910320zhb2, int i) {
        C1910320zhb c1910320zhb3;
        List<C1910320zhb> list;
        if ((i & 1) != 0) {
            c1910320zhb2 = c1910320zhb;
        }
        if (c1910320zhb2 != null && (c1910320zhb3 = c1910320zhb2.LIZJ) != null && (list = c1910320zhb3.LIZLLL) != null) {
            int iIndexOf = list.indexOf(c1910320zhb2) - 1;
            if (iIndexOf < 0) {
                return LJIILLIIL(c1910320zhb, c1910320zhb2.LIZJ, 2);
            }
            return list.get(iIndexOf);
        }
        return null;
    }

    public static void LIZJ(Map nodesLayout, Map nodesMap, C1910320zhb c1910320zhb) {
        String str;
        DitoNode ditoNode;
        String type;
        Intrinsics.checkNotNullParameter(nodesLayout, "nodesLayout");
        Intrinsics.checkNotNullParameter(nodesMap, "nodesMap");
        if (c1910320zhb == null || (str = c1910320zhb.LIZIZ) == null || (ditoNode = c1910320zhb.LIZ) == null) {
            return;
        }
        nodesMap.put(str, ditoNode);
        DitoNode ditoNode2 = c1910320zhb.LIZ;
        if (ditoNode2 != null) {
            type = ditoNode2.getType();
        } else {
            type = null;
        }
        if (Intrinsics.areEqual(type, "component")) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        nodesLayout.put(str, arrayList);
        for (C1910320zhb c1910320zhb2 : c1910320zhb.LIZLLL) {
            String str2 = c1910320zhb2.LIZIZ;
            if (str2 != null) {
                arrayList.add(str2);
                LIZJ(nodesLayout, nodesMap, c1910320zhb2);
            }
        }
    }

    public C1910320zhb(DitoNode ditoNode, String nodeTag, C1910320zhb c1910320zhb, List<C1910320zhb> childList) {
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        Intrinsics.checkNotNullParameter(childList, "childList");
        this.LIZ = ditoNode;
        this.LIZIZ = nodeTag;
        this.LIZJ = c1910320zhb;
        this.LIZLLL = childList;
        this.LJ = VisibleState.VISIBLE;
    }

    public /* synthetic */ C1910320zhb(DitoNode ditoNode, String str, C1910320zhb c1910320zhb, int i) {
        this(ditoNode, str, (i & 4) != 0 ? null : c1910320zhb, (i & 8) != 0 ? new ArrayList() : null);
    }

    public static C1910320zhb LJ(C1910320zhb c1910320zhb, C1910320zhb c1910320zhb2, boolean z, int i) {
        boolean z2;
        C1910320zhb c1910320zhbLJ;
        String type;
        if ((i & 1) != 0) {
            c1910320zhb2 = c1910320zhb;
        }
        if ((i & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        c1910320zhb.getClass();
        if (c1910320zhb2 != null) {
            if (z2) {
                DitoNode ditoNode = c1910320zhb2.LIZ;
                if (ditoNode != null) {
                    type = ditoNode.getType();
                } else {
                    type = null;
                }
                if (Intrinsics.areEqual(type, "component")) {
                    return c1910320zhb2;
                }
            }
            List<C1910320zhb> list = c1910320zhb2.LIZLLL;
            for (int size = list.size() - 1; -1 < size; size--) {
                C1910320zhb c1910320zhb3 = list.get(size);
                if ((!z || c1910320zhb3.LIZ != null) && (c1910320zhbLJ = LJ(c1910320zhb, c1910320zhb3, false, 6)) != null) {
                    return c1910320zhbLJ;
                }
            }
        }
        return null;
    }

    public final void LJIILJJIL(C1910320zhb leafNode, int i, Boolean bool, List<Float> totalMargin, List<Float> totalPadding, C1910320zhb c1910320zhb, boolean z, boolean z2) {
        String type;
        List<Float> listListOf;
        boolean z3;
        boolean z4;
        DitoStyle style;
        Intrinsics.checkNotNullParameter(leafNode, "leafNode");
        Intrinsics.checkNotNullParameter(totalMargin, "totalMargin");
        Intrinsics.checkNotNullParameter(totalPadding, "totalPadding");
        DitoNode ditoNode = this.LIZ;
        if (ditoNode != null) {
            type = ditoNode.getType();
        } else {
            type = null;
        }
        if (!Intrinsics.areEqual(type, "group")) {
            return;
        }
        DitoNode ditoNode2 = this.LIZ;
        if (ditoNode2 == null || (style = ditoNode2.getStyle()) == null || (listListOf = style.getMargin()) == null) {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f)});
        }
        if (listListOf.size() != 4) {
            return;
        }
        int iLJIIIIZZ = LJIIIIZZ(leafNode);
        if (i != 1 && !Intrinsics.areEqual(bool, Boolean.FALSE)) {
            if (iLJIIIIZZ >= 0 && iLJIIIIZZ < i) {
                z4 = true;
                z3 = true;
            } else {
                z4 = true;
                z3 = false;
            }
        } else {
            if (iLJIIIIZZ == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (iLJIIIIZZ == LJII() - 1) {
                z4 = true;
            } else {
                z4 = false;
            }
        }
        Pair pair = new Pair(Boolean.valueOf(z3), Boolean.valueOf(z4));
        boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) pair.getSecond()).booleanValue();
        if (!z) {
            totalPadding.set(0, Float.valueOf(totalPadding.get(0).floatValue() + listListOf.get(0).floatValue()));
            if (!z2 || zBooleanValue) {
                totalPadding.set(1, Float.valueOf(totalPadding.get(1).floatValue() + listListOf.get(1).floatValue()));
            }
            totalPadding.set(2, Float.valueOf(totalPadding.get(2).floatValue() + listListOf.get(2).floatValue()));
            if (!z2 || zBooleanValue2) {
                totalPadding.set(3, Float.valueOf(totalPadding.get(3).floatValue() + listListOf.get(3).floatValue()));
            }
            C1910320zhb c1910320zhb2 = this.LIZJ;
            if (c1910320zhb2 != null) {
                c1910320zhb2.LJIILJJIL(leafNode, i, bool, totalMargin, totalPadding, c1910320zhb, Intrinsics.areEqual(c1910320zhb, c1910320zhb2), z2);
                return;
            }
            return;
        }
        totalMargin.set(0, Float.valueOf(totalMargin.get(0).floatValue() + listListOf.get(0).floatValue()));
        if (!z2 || zBooleanValue) {
            totalMargin.set(1, Float.valueOf(totalMargin.get(1).floatValue() + listListOf.get(1).floatValue()));
        }
        totalMargin.set(2, Float.valueOf(totalMargin.get(2).floatValue() + listListOf.get(2).floatValue()));
        if (!z2 || zBooleanValue2) {
            totalMargin.set(3, Float.valueOf(totalMargin.get(3).floatValue() + listListOf.get(3).floatValue()));
        }
        C1910320zhb c1910320zhb3 = this.LIZJ;
        if (c1910320zhb3 == null) {
            return;
        }
        c1910320zhb3.LJIILJJIL(leafNode, i, bool, totalMargin, totalPadding, c1910320zhb, true, z2);
    }
}
