package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0eSi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1093850eSi {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(int i, String subPanelType, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(subPanelType, "subPanelType");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("sub_panel_type", subPanelType);
        jSONObject.put("schema_type", i);
        jSONObject.put("enter_from", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_share_sub_panel_show", jSONObject, "com.ss.android.ugc.aweme.share.UgShareReporterHelper", "com.ss.android.ugc.aweme.share.UgShareReporterHelper", "subPanelShow", "(ILjava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZ(int i, String subPanelType, String str, String elementName) {
        Intrinsics.checkNotNullParameter(subPanelType, "subPanelType");
        Intrinsics.checkNotNullParameter(elementName, "elementName");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("element_name", elementName);
        jSONObject.put("schema_type", i);
        jSONObject.put("sub_panel_type", subPanelType);
        jSONObject.put("enter_from", str);
        jSONObject.put("first_screen_if_show", 1);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_share_sub_panel_element_click", jSONObject, "com.ss.android.ugc.aweme.share.UgShareReporterHelper", "com.ss.android.ugc.aweme.share.UgShareReporterHelper", "subPanelElementClick", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "0");
    }

    public static void LIZIZ(int i, String subPanelType, String str, String elementName) throws JSONException {
        Intrinsics.checkNotNullParameter(subPanelType, "subPanelType");
        Intrinsics.checkNotNullParameter(elementName, "elementName");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("element_name", elementName);
        jSONObject.put("schema_type", i);
        jSONObject.put("sub_panel_type", subPanelType);
        jSONObject.put("enter_from", str);
        jSONObject.put("first_screen_if_show", 1);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_share_sub_panel_element_show", jSONObject, "com.ss.android.ugc.aweme.share.UgShareReporterHelper", "com.ss.android.ugc.aweme.share.UgShareReporterHelper", "subPanelElementShow", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "0");
    }
}
