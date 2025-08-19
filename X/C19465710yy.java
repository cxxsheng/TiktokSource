package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("following_list_cache_opt")
/* renamed from: X.10yy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19465710yy {
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "following_list_cache_opt", 31744, 1);
    public static boolean LIZIZ;

    public static boolean LIZ() {
        if (LIZ > 0 && LIZIZ) {
            return true;
        }
        return false;
    }
}
