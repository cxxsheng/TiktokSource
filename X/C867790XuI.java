package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_enable_ai_douyin_new_framework")
/* renamed from: X.0XuI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C867790XuI {
    public static boolean LIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "search_enable_ai_douyin_new_framework", 31744, false)) {
            return true;
        }
        return false;
    }
}
