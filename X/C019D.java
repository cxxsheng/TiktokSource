package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("ecom_search_image_load_type")
/* renamed from: X.019D, reason: invalid class name */
/* loaded from: classes.dex */
public final class C019D {
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "ecom_search_image_load_type", 31744, 0);

    @JvmStatic
    public static final boolean LIZ() {
        if (LIZ == 1) {
            return true;
        }
        return false;
    }
}
