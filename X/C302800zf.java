package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("edit_page_support_slide_right_tab_name_for_generic_template")
/* renamed from: X.00zf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C302800zf {
    @JvmStatic
    public static final String LIZ() {
        String stringValue = ABManager.getInstance().getStringValue(true, "edit_page_support_slide_right_tab_name_for_generic_template", 31744, "generic_template");
        if (stringValue == null || stringValue.length() == 0) {
            return "generic_template";
        }
        return stringValue;
    }
}
