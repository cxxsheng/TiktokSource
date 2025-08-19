package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("edit_page_support_slide_effect_guide_resource")
/* renamed from: X.00pa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C240300pa {
    @JvmStatic
    public static final String LIZ() {
        String stringValue = ABManager.getInstance().getStringValue(true, "edit_page_support_slide_effect_guide_resource", 31744, "https://lf3-cdn-tos.douyinstatic.com/obj/aweme-server-static-resource/finger_swipe_left.zip");
        if (stringValue == null || stringValue.length() == 0) {
            return "https://lf3-cdn-tos.douyinstatic.com/obj/aweme-server-static-resource/finger_swipe_left.zip";
        }
        return stringValue;
    }
}
