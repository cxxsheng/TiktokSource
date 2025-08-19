package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("concern_fans_feedback_fans_list_schema")
/* renamed from: X.00qA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C243900qA {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("concern_fans_feedback_fans_list_schema", "aweme://lynxview_popup?surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Frelationship_lynx_iconfans_feedback_friendslist%2Fpages%2Fhome%2Ftemplate.js&dynamic=1&hide_nav_bar=1&channel=relationship_lynx_iconfans_feedback_friendslist&bundle=pages%2Fhome%2Ftemplate.js");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
