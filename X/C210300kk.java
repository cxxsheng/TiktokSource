package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_general_image_card_layout_preload")
/* renamed from: X.00kk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C210300kk {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_general_image_card_layout_preload", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
