package X;

import android.graphics.Rect;
import android.graphics.Region;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0FLL, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FLL {
    public static final C370530EXw LIZ = new C370530EXw(0.0f, 0.0f, 10.0f, 10.0f);

    public static final boolean LIZ(SemanticsNode semanticsNode) {
        C0FLM c0flmLJII = semanticsNode.LJII();
        SemanticsProperties semanticsProperties = SemanticsProperties.LIZ;
        if (SemanticsConfigurationKt.LIZ(c0flmLJII, SemanticsProperties.LJIIIZ) == null) {
            return true;
        }
        return false;
    }

    public static final boolean LJI(SemanticsNode semanticsNode) {
        NodeCoordinator nodeCoordinatorLIZJ = semanticsNode.LIZJ();
        if ((nodeCoordinatorLIZJ != null && nodeCoordinatorLIZJ.LJZI()) || semanticsNode.LIZLLL.LIZLLL(SemanticsProperties.LJIILIIL)) {
            return false;
        }
        return true;
    }

    public static final String LJIIIIZZ(int i) {
        if (i == 0) {
            return "android.widget.Button";
        }
        if (i == 1) {
            return "android.widget.CheckBox";
        }
        if (i == 3) {
            return "android.widget.RadioButton";
        }
        if (i == 5) {
            return "android.widget.ImageView";
        }
        if (i == 6) {
            return "android.widget.Spinner";
        }
        return null;
    }

    public static final boolean LJFF(SemanticsNode semanticsNode) {
        C0FLM c0flm = semanticsNode.LIZLLL;
        if (c0flm.b) {
            return true;
        }
        Set setKeySet = ((LinkedHashMap) c0flm.a).keySet();
        if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                if (((C0FLQ) it.next()).LIZJ) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final C0FMM LIZIZ(int i, List list) {
        ArrayList arrayList = (ArrayList) list;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((C0FMM) arrayList.get(i2)).a == i) {
                return (C0FMM) arrayList.get(i2);
            }
        }
        return null;
    }

    public static final LayoutNode LIZJ(LayoutNode layoutNode, Function1<? super LayoutNode, Boolean> function1) {
        for (LayoutNode layoutNodeLJJI = layoutNode.LJJI(); layoutNodeLJJI != null; layoutNodeLJJI = layoutNodeLJJI.LJJI()) {
            if (function1.invoke(layoutNodeLJJI).booleanValue()) {
                return layoutNodeLJJI;
            }
        }
        return null;
    }

    public static final boolean LJ(LayoutNode layoutNode, LayoutNode layoutNode2) {
        LayoutNode layoutNodeLJJI = layoutNode2.LJJI();
        if (layoutNodeLJJI == null) {
            return false;
        }
        if (!Intrinsics.areEqual(layoutNodeLJJI, layoutNode) && !LJ(layoutNode, layoutNodeLJJI)) {
            return false;
        }
        return true;
    }

    public static final AndroidViewHolder LJII(C2215208fL c2215208fL, int i) {
        Object next;
        Iterator<T> it = c2215208fL.getLayoutNodeToHolder().entrySet().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((LayoutNode) ((Map.Entry) next).getKey()).b == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry == null) {
            return null;
        }
        return (AndroidViewHolder) entry.getValue();
    }

    public static final void LIZLLL(Region region, SemanticsNode semanticsNode, Map<Integer, C393130FMu> map, SemanticsNode semanticsNode2, Region region2) {
        boolean z;
        InterfaceC390020FAv interfaceC390020FAvLIZJ;
        boolean z2;
        C370530EXw c370530EXwLIZ;
        C370530EXw c370530EXwLJ;
        LayoutNode layoutNode;
        if (semanticsNode2.LIZJ.LJJIJL() && semanticsNode2.LIZJ.LJJIJIL()) {
            z = false;
        } else {
            z = true;
        }
        if (!region.isEmpty() || semanticsNode2.LJI == semanticsNode.LJI) {
            if (z && !semanticsNode2.LJ) {
                return;
            }
            if (!semanticsNode2.LIZLLL.b || (interfaceC390020FAvLIZJ = C0FL1.LIZJ(semanticsNode2.LIZJ)) == null) {
                interfaceC390020FAvLIZJ = semanticsNode2.LIZ;
            }
            C0FK7 node = interfaceC390020FAvLIZJ.getNode();
            if (SemanticsConfigurationKt.LIZ(semanticsNode2.LIZLLL, C392760FLj.LIZIZ) != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!node.a.f1548m) {
                c370530EXwLIZ = C370530EXw.LJ;
            } else if (!z2) {
                NodeCoordinator nodeCoordinatorLIZLLL = C0FK2.LIZLLL(node, 8);
                c370530EXwLIZ = C392360FJv.LIZIZ(nodeCoordinatorLIZLLL).LJJIIJ(nodeCoordinatorLIZLLL, true);
            } else {
                NodeCoordinator nodeCoordinatorLIZLLL2 = C0FK2.LIZLLL(node, 8);
                if (!nodeCoordinatorLIZLLL2.isAttached()) {
                    c370530EXwLIZ = C370530EXw.LJ;
                } else {
                    InterfaceC372210Ebo interfaceC372210EboLIZIZ = C392360FJv.LIZIZ(nodeCoordinatorLIZLLL2);
                    C369590EUg c369590EUg = nodeCoordinatorLIZLLL2.v;
                    if (c369590EUg == null) {
                        c369590EUg = new C369590EUg();
                        nodeCoordinatorLIZLLL2.v = c369590EUg;
                    }
                    long jLJLI = nodeCoordinatorLIZLLL2.LJLI(nodeCoordinatorLIZLLL2.LJLJJLL());
                    c369590EUg.LIZ = -C387000Ezf.LIZLLL(jLJLI);
                    c369590EUg.LIZIZ = -C387000Ezf.LIZIZ(jLJLI);
                    c369590EUg.LIZJ = nodeCoordinatorLIZLLL2.LJJJJL() + C387000Ezf.LIZLLL(jLJLI);
                    c369590EUg.LIZLLL = nodeCoordinatorLIZLLL2.LJJJJJL() + C387000Ezf.LIZIZ(jLJLI);
                    while (true) {
                        if (nodeCoordinatorLIZLLL2 != interfaceC372210EboLIZIZ) {
                            nodeCoordinatorLIZLLL2.LLFFF(c369590EUg, false, true);
                            if (c369590EUg.LIZIZ()) {
                                c370530EXwLIZ = C370530EXw.LJ;
                                break;
                            } else {
                                nodeCoordinatorLIZLLL2 = nodeCoordinatorLIZLLL2.k;
                                Intrinsics.checkNotNull(nodeCoordinatorLIZLLL2);
                            }
                        } else {
                            c370530EXwLIZ = C0EUX.LIZ(c369590EUg);
                            break;
                        }
                    }
                }
            }
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(c370530EXwLIZ.LIZ);
            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(c370530EXwLIZ.LIZIZ);
            int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(c370530EXwLIZ.LIZJ);
            int iRoundToInt4 = MathKt__MathJVMKt.roundToInt(c370530EXwLIZ.LIZLLL);
            region2.set(iRoundToInt, iRoundToInt2, iRoundToInt3, iRoundToInt4);
            int i = semanticsNode2.LJI;
            if (i == semanticsNode.LJI) {
                i = -1;
            }
            if (region2.op(region, Region.Op.INTERSECT)) {
                map.put(Integer.valueOf(i), new C393130FMu(semanticsNode2, region2.getBounds()));
                List<SemanticsNode> listLJIIIZ = semanticsNode2.LJIIIZ();
                for (int size = listLJIIIZ.size() - 1; -1 < size; size--) {
                    LIZLLL(region, semanticsNode, map, listLJIIIZ.get(size), region2);
                }
                if (LJFF(semanticsNode2)) {
                    region.op(iRoundToInt, iRoundToInt2, iRoundToInt3, iRoundToInt4, Region.Op.DIFFERENCE);
                    return;
                }
                return;
            }
            if (semanticsNode2.LJ) {
                SemanticsNode semanticsNodeLJIIIIZZ = semanticsNode2.LJIIIIZZ();
                if (semanticsNodeLJIIIIZZ != null && (layoutNode = semanticsNodeLJIIIIZZ.LIZJ) != null && layoutNode.LJJIJL()) {
                    c370530EXwLJ = semanticsNodeLJIIIIZZ.LJ();
                } else {
                    c370530EXwLJ = LIZ;
                }
                map.put(Integer.valueOf(i), new C393130FMu(semanticsNode2, new Rect(MathKt__MathJVMKt.roundToInt(c370530EXwLJ.LIZ), MathKt__MathJVMKt.roundToInt(c370530EXwLJ.LIZIZ), MathKt__MathJVMKt.roundToInt(c370530EXwLJ.LIZJ), MathKt__MathJVMKt.roundToInt(c370530EXwLJ.LIZLLL))));
                return;
            }
            if (i != -1) {
                return;
            }
            map.put(Integer.valueOf(i), new C393130FMu(semanticsNode2, region2.getBounds()));
        }
    }
}
