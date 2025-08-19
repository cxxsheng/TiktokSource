package X;

import androidx.compose.ui.node.LayoutNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FHI, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FHI {
    public static final C0FHG LIZ(C0FHG c0fhg) {
        LayoutNode layoutNode = c0fhg.i.i;
        while (true) {
            LayoutNode layoutNodeLJJI = layoutNode.LJJI();
            LayoutNode layoutNode2 = null;
            if (layoutNodeLJJI == null || layoutNodeLJJI.c == null) {
                break;
            }
            LayoutNode layoutNodeLJJI2 = layoutNode.LJJI();
            if (layoutNodeLJJI2 != null) {
                layoutNode2 = layoutNodeLJJI2.c;
            }
            Intrinsics.checkNotNull(layoutNode2);
            layoutNode2.getClass();
            LayoutNode layoutNodeLJJI3 = layoutNode.LJJI();
            Intrinsics.checkNotNull(layoutNodeLJJI3);
            layoutNode = layoutNodeLJJI3.c;
            Intrinsics.checkNotNull(layoutNode);
        }
        C0FHG c0fhgLJLJJL = layoutNode.x.LIZJ.LJLJJL();
        Intrinsics.checkNotNull(c0fhgLJLJJL);
        return c0fhgLJLJJL;
    }
}
