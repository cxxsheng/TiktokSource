package X;

import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0N2r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C591740N2r {
    public static void LIZ(Fragment fragment, String str, String str2, String str3, boolean z) throws JSONException {
        String str4;
        if (!z) {
            str4 = "show_live_mini";
        } else {
            str4 = "click_live_mini";
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(fragment);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("c0951.d1186", pageFinderVia);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("page_name", "xtab_homepage");
        jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        jSONObject.put("ecom_type", "live");
        jSONObject.put("component_id", "82");
        jSONObject.put("module_name", "承接卡片");
        jSONObject.put("room_id", str);
        jSONObject.put("enter_from", str2);
        jSONObject.put("previous_page", str2);
        if (z) {
            if (str3 == null) {
                str3 = "";
            }
            jSONObject.put("click_area", str3);
        }
        Iterator<T> it = mapCreateReportParams.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            try {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.tra1.liv29.mal36", "rlivwie", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e.getMessage());
            }
        }
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str4, jSONObject, "com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.livewindow.MallLiveWindowUtils", "com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.livewindow.MallLiveWindowUtils", "reportLiveWindowEvent", "(ZLjava/lang/String;Landroidx/fragment/app/Fragment;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
