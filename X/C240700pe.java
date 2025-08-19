package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("twice_account_faq_link")
/* renamed from: X.00pe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C240700pe {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("twice_account_faq_link", "aweme://webview?url=https%3A%2F%2Fhelpdesk.bytedance.com%2Fsites%2Fstandalone%2Fhelpcenter%2Fquestion-detail%2Findex.html%3Fbiz_id%3D2%26question_id%3D5756%26page_level%3D3%26hide_nav_bar%3D1%26should_full_screen%3D1%26experimental_adjust_pan%3D1%26experimental_fix_status_bar%3D1%26disableBounces%3D1%26enter_from%3Denter_failed&hide_nav_bar=1&should_full_screen=1&experimental_adjust_pan=1&experimental_fix_status_bar=1&disableBounces=1");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
