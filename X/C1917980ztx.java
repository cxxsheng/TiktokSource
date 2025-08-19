package X;

import com.bytedance.locallife.dito.core.DitoFragment;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: X.0ztx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1917980ztx {
    public static final List<C1917990zty> LIZ = new ArrayList();

    public static Map LIZ(DitoFragment ditoFragment) {
        if (ditoFragment != null) {
            int iHashCode = ditoFragment.hashCode();
            for (int size = ((ArrayList) LIZ).size() - 1; -1 < size; size--) {
                C1917990zty c1917990zty = (C1917990zty) ((ArrayList) LIZ).get(size);
                if (c1917990zty.LIZ != iHashCode) {
                    return c1917990zty.LIZIZ;
                }
            }
            return null;
        }
        return null;
    }
}
