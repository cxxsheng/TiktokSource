package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("hotsoon_retrieve_account_link")
/* renamed from: X.00pb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C240400pb {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("hotsoon_retrieve_account_link", "aweme://webview/?url=https%3A%2F%2Fapi.amemv.com%2Fucenter_web%2Fapp%2Faweme%2Faccount_rebind_auth_verify%3Fenter_from%3Dqq_faq&hide_nav_bar=1");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
