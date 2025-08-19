package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.List;

@ABKey("show_hiqh_quality_reception")
/* renamed from: X.0ugf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1717540ugf {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ() {
        return ABManager.getInstance().getIntValue(true, "show_hiqh_quality_reception", 31744, 0);
    }

    public static boolean LIZIZ(List list) {
        if (LIZ() != 0 && C1748700vUv.LJIJJLI(list) && C1748700vUv.LJIJJ(list)) {
            return true;
        }
        return false;
    }
}
