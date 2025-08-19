package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("life_image_cache_optimize")
/* renamed from: X.14Qu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20306114Qu {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "life_image_cache_optimize", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
