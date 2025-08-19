package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("image_mode_support_flash_mob")
/* renamed from: X.014m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3165014m {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "image_mode_support_flash_mob", 31744, true);
    }
}
