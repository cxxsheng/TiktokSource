package X;

import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.node.LayoutNode;
import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FL2, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FL2 implements Comparator<FocusTargetNode> {
    public static final C0FL2 a = new C0FL2();

    @Override // java.util.Comparator
    public final int compare(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2) {
        FocusTargetNode focusTargetNode3 = focusTargetNode;
        FocusTargetNode focusTargetNode4 = focusTargetNode2;
        if (focusTargetNode3 != null) {
            if (focusTargetNode4 != null) {
                int i = 0;
                if (C392660FKz.LIZLLL(focusTargetNode3) && C392660FKz.LIZLLL(focusTargetNode4)) {
                    LayoutNode layoutNodeLJ = C0FK2.LJ(focusTargetNode3);
                    LayoutNode layoutNodeLJ2 = C0FK2.LJ(focusTargetNode4);
                    if (!Intrinsics.areEqual(layoutNodeLJ, layoutNodeLJ2)) {
                        C392820FLp c392820FLp = new C392820FLp(new LayoutNode[16]);
                        while (layoutNodeLJ != null) {
                            c392820FLp.LIZ(0, layoutNodeLJ);
                            layoutNodeLJ = layoutNodeLJ.LJJI();
                        }
                        C392820FLp c392820FLp2 = new C392820FLp(new LayoutNode[16]);
                        while (layoutNodeLJ2 != null) {
                            c392820FLp2.LIZ(0, layoutNodeLJ2);
                            layoutNodeLJ2 = layoutNodeLJ2.LJJI();
                        }
                        int iMin = Math.min(c392820FLp.c - 1, c392820FLp2.c - 1);
                        if (iMin >= 0) {
                            while (Intrinsics.areEqual(c392820FLp.a[i], c392820FLp2.a[i])) {
                                if (i != iMin) {
                                    i++;
                                }
                            }
                            return Intrinsics.compare(((LayoutNode) c392820FLp.a[i]).LJJIFFI(), ((LayoutNode) c392820FLp2.a[i]).LJJIFFI());
                        }
                        "Could not find a common ancestor between the two FocusModifiers.".toString();
                        throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.");
                    }
                    return 0;
                }
                if (C392660FKz.LIZLLL(focusTargetNode3)) {
                    return -1;
                }
                if (C392660FKz.LIZLLL(focusTargetNode4)) {
                    return 1;
                }
                return 0;
            }
            "compare requires non-null focus targets".toString();
            throw new IllegalArgumentException("compare requires non-null focus targets");
        }
        "compare requires non-null focus targets".toString();
        throw new IllegalArgumentException("compare requires non-null focus targets");
    }
}
