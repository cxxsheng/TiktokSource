package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ecom_image_anchor_show_double_line_type")
/* renamed from: X.013t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3146013t {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "ecom_image_anchor_show_double_line_type", 31744, 0) == 2) {
            return true;
        }
        return false;
    }
}
