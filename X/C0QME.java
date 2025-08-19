package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("comment_support_provide_multiple_images_new")
/* renamed from: X.0QME, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QME {
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "comment_support_provide_multiple_images_new", 31744, 1);

    @JvmStatic
    public static final boolean LIZ() {
        if (LIZ == 1) {
            return true;
        }
        return false;
    }
}
