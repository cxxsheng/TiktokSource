package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("help_desk_entrance_url")
/* renamed from: X.00q5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C243400q5 {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("help_desk_entrance_url", "aweme://webview?hide_bar=1&hide_nav_bar=1&hide_back=1&hide_back_close=1&hide_back_button=1&bounce_disable=1&disable_bounce=1&disable_bounces=1&status_bar_color=white&url=https%3A%2F%2Fhelpdesk.bytedance.com%2Fsites%2Fstandalone%2Fhelpcenter%2Fhome%2Findex.html%3Fbiz_id%3D12%26hide_nav_bar%3D1%26should_full_screen%3D1");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
