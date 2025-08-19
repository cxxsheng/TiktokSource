package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("image_compile_cache_optimize")
/* renamed from: X.0SDL, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SDL {
    public static boolean LIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "image_compile_cache_optimize", 31744, false)) {
            return true;
        }
        return false;
    }
}
