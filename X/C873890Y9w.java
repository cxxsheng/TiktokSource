package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_result_extra_info_clickable")
/* renamed from: X.0Y9w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C873890Y9w {
    public static boolean LIZ(boolean z) {
        if (!z || !ABManager.getInstance().getBooleanValue(true, "search_result_extra_info_clickable", 31744, false)) {
            return false;
        }
        return true;
    }
}
