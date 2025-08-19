package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_image_vertical_card_style")
/* renamed from: X.00ab, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C147400ab {
    public static final boolean LIZ;

    static {
        boolean z;
        if (ABManager.getInstance().getIntValue(true, "search_image_vertical_card_style", 31744, 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        ABManager.getInstance().getIntValue(true, "search_image_vertical_card_style", 31744, 0);
    }
}
