package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("edit_page_support_slide_effect_data_panel_name")
/* renamed from: X.01Aj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C331801Aj {
    @JvmStatic
    public static final String LIZ() {
        String stringValue = ABManager.getInstance().getStringValue(true, "edit_page_support_slide_effect_data_panel_name", 31744, "default");
        if (stringValue == null || stringValue.length() == 0) {
            return "default";
        }
        return stringValue;
    }
}
