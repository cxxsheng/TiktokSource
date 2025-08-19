package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("edit_page_support_slide_effect_data_tab_name")
/* renamed from: X.00ze, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C302700ze {
    @JvmStatic
    public static final String LIZ() {
        String stringValue = ABManager.getInstance().getStringValue(true, "edit_page_support_slide_effect_data_tab_name", 31744, "editing_recommend");
        if (stringValue == null || stringValue.length() == 0) {
            return "editing_recommend";
        }
        return stringValue;
    }
}
