package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("studio_support_ai_image_expand")
/* renamed from: X.00g1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C181000g1 {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "studio_support_ai_image_expand", 31744, false) && ABManager.getInstance().getBooleanValue(true, "studio_support_ai_editing", 31744, false)) {
            return true;
        }
        return false;
    }
}
