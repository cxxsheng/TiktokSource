package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0exa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1112990exa {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(int i, String schema, String clickTarget) throws JSONException {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(clickTarget, "clickTarget");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("install_name", "ug_ecom_widget");
        jSONObject.put("install_time", C1112890exQ.LIZ(i).LIZ());
        jSONObject.put("schema", schema);
        jSONObject.put("style_type", C1112980exZ.LIZ());
        jSONObject.put("click_target", clickTarget);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ec_widget_card_click", jSONObject, "com.ss.android.ugc.aweme.marketing.impl.ECWidgetEventHelper", "com.ss.android.ugc.aweme.marketing.impl.ECWidgetEventHelper", "postECWidgetCardClickEvent", "(ILjava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(int i, int i2, String schema, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(schema, "schema");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("install_name", "ug_ecom_widget");
        jSONObject.put("install_time", C1112890exQ.LIZ(i).LIZ());
        jSONObject.put("schema", schema);
        jSONObject.put("img_url", str);
        jSONObject.put("style_type", C1112980exZ.LIZ());
        jSONObject.put("card_type", i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ec_widget_card_show", jSONObject, "com.ss.android.ugc.aweme.marketing.impl.ECWidgetEventHelper", "com.ss.android.ugc.aweme.marketing.impl.ECWidgetEventHelper", "postECWidgetCardShowEvent", "(ILjava/lang/String;Ljava/lang/String;I)V", "0");
    }

    public static void LIZ(String str, String str2, String str3, String str4, String str5) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("install_name", "ecom_shopping_icon");
        if (str == null) {
            str = "";
        }
        jSONObject.put("final_schema", str);
        if (str2 == null) {
            str2 = "";
        }
        jSONObject.put("coupon_schema", str2);
        if (str3 == null) {
            str3 = "";
        }
        jSONObject.put("red_dot_schema", str3);
        if (str4 == null) {
            str4 = "";
        }
        jSONObject.put("default_schema", str4);
        if (str5 == null) {
            str5 = "";
        }
        jSONObject.put("icon_url", str5);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ec_widget_schema_monitor_event", jSONObject, "com.ss.android.ugc.aweme.marketing.impl.ECWidgetEventHelper", "com.ss.android.ugc.aweme.marketing.impl.ECWidgetEventHelper", "post1x1WidgetSchemaMonitorEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
