package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("poi_coordinate_transform_opt")
/* renamed from: X.00gO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C183300gO {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "poi_coordinate_transform_opt", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
