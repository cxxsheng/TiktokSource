package X;

import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.data.DitoStyle;
import com.bytedance.locallife.dito.view.VisibleState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* renamed from: X.0zhc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1910330zhc {
    public static final /* synthetic */ int LJFF = 0;
    public DitoNode LIZ;
    public final String LIZIZ;
    public final C1910330zhc LIZJ;
    public final List<C1910330zhc> LIZLLL;
    public final VisibleState LJ;

    public final boolean LJIIZILJ() {
        String type;
        DitoNode ditoNode = this.LIZ;
        if (ditoNode != null) {
            type = ditoNode.getType();
        } else {
            type = null;
        }
        return Intrinsics.areEqual(type, "component");
    }

    public final int LJFF() {
        int size = this.LIZLLL.size();
        int iLJFF = 0;
        for (int i = 0; i < size; i++) {
            DitoNode ditoNode = this.LIZLLL.get(i).LIZ;
            if (ditoNode != null && ditoNode.isComponentNode()) {
                iLJFF++;
            } else {
                iLJFF += this.LIZLLL.get(i).LJFF();
            }
        }
        return iLJFF;
    }

    public final C1910330zhc LJIIJ() {
        String type;
        DitoStyle style;
        C1910330zhc c1910330zhc = this.LIZJ;
        if (c1910330zhc == null) {
            return null;
        }
        DitoNode ditoNode = c1910330zhc.LIZ;
        if (ditoNode != null) {
            type = ditoNode.getType();
        } else {
            type = null;
        }
        if (!Intrinsics.areEqual(type, "group")) {
            return null;
        }
        DitoNode ditoNode2 = c1910330zhc.LIZ;
        if (ditoNode2 != null && (style = ditoNode2.getStyle()) != null && style.getBackgroundColor() != null) {
            return c1910330zhc;
        }
        return c1910330zhc.LJIIJ();
    }

    public final C1910330zhc LJIIJJI() {
        String type;
        DitoStyle style;
        C1910330zhc c1910330zhc = this.LIZJ;
        if (c1910330zhc == null) {
            return null;
        }
        DitoNode ditoNode = c1910330zhc.LIZ;
        if (ditoNode != null) {
            type = ditoNode.getType();
        } else {
            type = null;
        }
        if (!Intrinsics.areEqual(type, "group")) {
            return null;
        }
        DitoNode ditoNode2 = c1910330zhc.LIZ;
        if (ditoNode2 != null && (style = ditoNode2.getStyle()) != null && style.getCornerRadius() != null) {
            return c1910330zhc;
        }
        return c1910330zhc.LJIIJJI();
    }

    public final int LJIILLIIL() {
        List<C1910330zhc> list;
        IntRange indices;
        int first;
        int last;
        C1910330zhc c1910330zhc = this.LIZJ;
        if (c1910330zhc != null && (list = c1910330zhc.LIZLLL) != null && (indices = CollectionsKt__CollectionsKt.getIndices(list)) != null && (first = indices.getFirst()) <= (last = indices.getLast())) {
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

    public static String LJII(C1910330zhc c1910330zhc) {
        String type = null;
        if (c1910330zhc == null) {
            return null;
        }
        DitoNode ditoNode = c1910330zhc.LIZ;
        if (ditoNode != null) {
            type = ditoNode.getType();
        }
        if (Intrinsics.areEqual(type, "container")) {
            return c1910330zhc.LIZIZ;
        }
        return LJII(c1910330zhc.LIZJ);
    }

    public final boolean LIZ(C1910330zhc c1910330zhc) {
        C1910330zhc c1910330zhc2 = this;
        while (true) {
            String str = null;
            if (c1910330zhc2 != null && c1910330zhc2.LIZJ != null) {
                String str2 = c1910330zhc2.LIZIZ;
                if (c1910330zhc != null) {
                    str = c1910330zhc.LIZIZ;
                }
                if (Intrinsics.areEqual(str2, str)) {
                    return true;
                }
                c1910330zhc2 = c1910330zhc2.LIZJ;
            } else {
                return false;
            }
        }
    }

    public static C1910330zhc LIZLLL(C1910330zhc c1910330zhc) {
        String type;
        if (c1910330zhc == null) {
            return null;
        }
        DitoNode ditoNode = c1910330zhc.LIZ;
        if (ditoNode != null) {
            type = ditoNode.getType();
        } else {
            type = null;
        }
        if (Intrinsics.areEqual(type, "component")) {
            return c1910330zhc;
        }
        List<C1910330zhc> list = c1910330zhc.LIZLLL;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C1910330zhc c1910330zhcLIZLLL = LIZLLL(list.get(i));
            if (c1910330zhcLIZLLL != null) {
                return c1910330zhcLIZLLL;
            }
        }
        return null;
    }

    public static String LJIIIIZZ(C1910330zhc c1910330zhc) {
        if (c1910330zhc == null) {
            return null;
        }
        DitoNode ditoNode = c1910330zhc.LIZ;
        if (ditoNode == null) {
            return LJIIIIZZ(c1910330zhc.LIZJ);
        }
        if (Intrinsics.areEqual(ditoNode.getType(), "container")) {
            return ditoNode.getSubType();
        }
        return LJIIIIZZ(c1910330zhc.LIZJ);
    }

    public final void LJIILL(List<C1910330zhc> list) {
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
            ((C1910330zhc) it.next()).LJIILL(list);
        }
    }

    @Deprecated(message = "存在bug缺陷")
    public static C1910330zhc LJIILIIL(C1910330zhc c1910330zhc) {
        C1910330zhc c1910330zhc2;
        List<C1910330zhc> list;
        String type = null;
        if (c1910330zhc == null || (c1910330zhc2 = c1910330zhc.LIZJ) == null || (list = c1910330zhc2.LIZLLL) == null) {
            return null;
        }
        int iIndexOf = list.indexOf(c1910330zhc) - 1;
        if (iIndexOf < 0) {
            return LJIILIIL(c1910330zhc.LIZJ);
        }
        C1910330zhc c1910330zhc3 = list.get(iIndexOf);
        DitoNode ditoNode = c1910330zhc3.LIZ;
        if (ditoNode != null) {
            type = ditoNode.getType();
        }
        if (Intrinsics.areEqual(type, "component")) {
            return c1910330zhc3;
        }
        List<C1910330zhc> list2 = c1910330zhc3.LIZLLL;
        if (list2 != null && !list2.isEmpty()) {
            return LJIILIIL((C1910330zhc) CollectionsKt___CollectionsKt.last((List) c1910330zhc3.LIZLLL));
        }
        return LJIILIIL(c1910330zhc3);
    }

    public final int LJI(C1910330zhc treeNode) {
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
            int iLJFF = -1;
            for (int i = 0; i < size; i++) {
                DitoNode ditoNode3 = this.LIZLLL.get(i).LIZ;
                if (ditoNode3 != null && ditoNode3.isComponentNode()) {
                    iLJFF++;
                } else {
                    int iLJI = this.LIZLLL.get(i).LJI(treeNode);
                    if (iLJI == -1) {
                        iLJFF += this.LIZLLL.get(i).LJFF();
                    } else {
                        return iLJFF + iLJI + 1;
                    }
                }
                if (Intrinsics.areEqual(this.LIZLLL.get(i), treeNode)) {
                    return iLJFF;
                }
            }
        }
        return -1;
    }

    public static void LIZIZ(Map treeMap, C1910330zhc c1910330zhc) {
        Intrinsics.checkNotNullParameter(treeMap, "treeMap");
        if (c1910330zhc == null) {
            return;
        }
        for (C1910330zhc c1910330zhc2 : c1910330zhc.LIZLLL) {
            treeMap.remove(c1910330zhc2.LIZIZ);
            LIZIZ(treeMap, c1910330zhc2);
        }
    }

    public static C1910330zhc LJIILJJIL(C1910330zhc c1910330zhc, C1910330zhc c1910330zhc2, int i) {
        C1910330zhc c1910330zhc3;
        List<C1910330zhc> list;
        if ((i & 1) != 0) {
            c1910330zhc2 = c1910330zhc;
        }
        if (c1910330zhc2 != null && (c1910330zhc3 = c1910330zhc2.LIZJ) != null && (list = c1910330zhc3.LIZLLL) != null) {
            int iIndexOf = list.indexOf(c1910330zhc2) - 1;
            if (iIndexOf < 0) {
                return LJIILJJIL(c1910330zhc, c1910330zhc2.LIZJ, 2);
            }
            return list.get(iIndexOf);
        }
        return null;
    }

    public static void LIZJ(Map nodesLayout, Map nodesMap, C1910330zhc c1910330zhc) {
        String str;
        DitoNode ditoNode;
        String type;
        Intrinsics.checkNotNullParameter(nodesLayout, "nodesLayout");
        Intrinsics.checkNotNullParameter(nodesMap, "nodesMap");
        if (c1910330zhc == null || (str = c1910330zhc.LIZIZ) == null || (ditoNode = c1910330zhc.LIZ) == null) {
            return;
        }
        nodesMap.put(str, ditoNode);
        DitoNode ditoNode2 = c1910330zhc.LIZ;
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
        for (C1910330zhc c1910330zhc2 : c1910330zhc.LIZLLL) {
            String str2 = c1910330zhc2.LIZIZ;
            if (str2 != null) {
                arrayList.add(str2);
                LIZJ(nodesLayout, nodesMap, c1910330zhc2);
            }
        }
    }

    public C1910330zhc(DitoNode ditoNode, String nodeTag, C1910330zhc c1910330zhc, List<C1910330zhc> childList) {
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        Intrinsics.checkNotNullParameter(childList, "childList");
        this.LIZ = ditoNode;
        this.LIZIZ = nodeTag;
        this.LIZJ = c1910330zhc;
        this.LIZLLL = childList;
        this.LJ = VisibleState.VISIBLE;
    }

    public /* synthetic */ C1910330zhc(DitoNode ditoNode, String str, C1910330zhc c1910330zhc, int i) {
        this(ditoNode, str, (i & 4) != 0 ? null : c1910330zhc, (i & 8) != 0 ? new ArrayList() : null);
    }

    public static C1910330zhc LJ(C1910330zhc c1910330zhc, C1910330zhc c1910330zhc2, boolean z, int i) {
        boolean z2;
        C1910330zhc c1910330zhcLJ;
        String type;
        if ((i & 1) != 0) {
            c1910330zhc2 = c1910330zhc;
        }
        if ((i & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        c1910330zhc.getClass();
        if (c1910330zhc2 != null) {
            if (z2) {
                DitoNode ditoNode = c1910330zhc2.LIZ;
                if (ditoNode != null) {
                    type = ditoNode.getType();
                } else {
                    type = null;
                }
                if (Intrinsics.areEqual(type, "component")) {
                    return c1910330zhc2;
                }
            }
            List<C1910330zhc> list = c1910330zhc2.LIZLLL;
            for (int size = list.size() - 1; -1 < size; size--) {
                C1910330zhc c1910330zhc3 = list.get(size);
                if ((!z || c1910330zhc3.LIZ != null) && (c1910330zhcLJ = LJ(c1910330zhc, c1910330zhc3, false, 6)) != null) {
                    return c1910330zhcLJ;
                }
            }
        }
        return null;
    }

    public final void LJIIL(C1910330zhc leafNode, int i, Boolean bool, List<Float> totalMargin, List<Float> totalPadding, C1910330zhc c1910330zhc, boolean z, boolean z2) {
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
        int iLJI = LJI(leafNode);
        if (i != 1 && !Intrinsics.areEqual(bool, Boolean.FALSE)) {
            if (iLJI >= 0 && iLJI < i) {
                z4 = true;
                z3 = true;
            } else {
                z4 = true;
                z3 = false;
            }
        } else {
            if (iLJI == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (iLJI == LJFF() - 1) {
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
            C1910330zhc c1910330zhc2 = this.LIZJ;
            if (c1910330zhc2 != null) {
                c1910330zhc2.LJIIL(leafNode, i, bool, totalMargin, totalPadding, c1910330zhc, Intrinsics.areEqual(c1910330zhc, c1910330zhc2), z2);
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
        C1910330zhc c1910330zhc3 = this.LIZJ;
        if (c1910330zhc3 == null) {
            return;
        }
        c1910330zhc3.LJIIL(leafNode, i, bool, totalMargin, totalPadding, c1910330zhc, true, z2);
    }
}
