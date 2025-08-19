package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("poi_publish_page_recreated_restore_anchor")
/* renamed from: X.015W, reason: invalid class name */
/* loaded from: classes.dex */
public final class C015W {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "poi_publish_page_recreated_restore_anchor", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
