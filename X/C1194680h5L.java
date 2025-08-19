package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_vision_image_text_search_v2_enable")
/* renamed from: X.0h5L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1194680h5L {
    public static boolean LIZ() {
        if (C1194670h5K.LIZ < 2 || !ABManager.getInstance().getBooleanValue(true, "search_vision_image_text_search_v2_enable", 31744, false)) {
            return false;
        }
        return true;
    }
}
