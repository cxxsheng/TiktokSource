package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("retrieve_account_link")
/* renamed from: X.00qG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C244500qG {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("retrieve_account_link", "aweme://webview/?url=https%3A%2F%2Fapi.amemv.com%2Fucenter_web%2Fapp%2Faweme%2Ffaq_mobile_down_rebind%3Fappend_common_params%3D1%26hide_nav_bar%3D1%26enter_from%3Dlogin_panel%26disable_pop_gesture%3D1%26type%3D0");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
