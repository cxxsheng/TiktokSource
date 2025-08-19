package X;

import androidx.compose.ui.layout.IntrinsicMinMax;
import androidx.compose.ui.layout.IntrinsicWidthHeight;
import androidx.compose.ui.node.NodeCoordinator;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0F8l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final /* synthetic */ class C389400F8l {
    public static int LIZ(C0FH2 c0fh2, NodeCoordinator nodeCoordinator, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new C389410F8m((C0F4Z) list.get(i2), IntrinsicMinMax.Max, IntrinsicWidthHeight.Height));
        }
        return c0fh2.LJ(new C388130F3o(nodeCoordinator, nodeCoordinator.i.r), arrayList, C0F42.LIZ(0, i, 0, UserPublishActiveness.INVALID_VALUE)).getHeight();
    }

    public static int LIZIZ(C0FH2 c0fh2, NodeCoordinator nodeCoordinator, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new C389410F8m((C0F4Z) list.get(i2), IntrinsicMinMax.Max, IntrinsicWidthHeight.Width));
        }
        return c0fh2.LJ(new C388130F3o(nodeCoordinator, nodeCoordinator.i.r), arrayList, C0F42.LIZ(0, UserPublishActiveness.INVALID_VALUE, 0, i)).getWidth();
    }

    public static int LIZJ(C0FH2 c0fh2, NodeCoordinator nodeCoordinator, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new C389410F8m((C0F4Z) list.get(i2), IntrinsicMinMax.Min, IntrinsicWidthHeight.Height));
        }
        return c0fh2.LJ(new C388130F3o(nodeCoordinator, nodeCoordinator.i.r), arrayList, C0F42.LIZ(0, i, 0, UserPublishActiveness.INVALID_VALUE)).getHeight();
    }

    public static int LIZLLL(C0FH2 c0fh2, NodeCoordinator nodeCoordinator, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new C389410F8m((C0F4Z) list.get(i2), IntrinsicMinMax.Min, IntrinsicWidthHeight.Width));
        }
        return c0fh2.LJ(new C388130F3o(nodeCoordinator, nodeCoordinator.i.r), arrayList, C0F42.LIZ(0, UserPublishActiveness.INVALID_VALUE, 0, i)).getWidth();
    }
}
