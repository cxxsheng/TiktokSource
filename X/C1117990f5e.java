package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0f5e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1117990f5e {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Integer num) {
        if (num != null) {
            num.intValue();
            if (num.intValue() == 1) {
                return "coupon";
            }
            if (num.intValue() == 2) {
                return "friends";
            }
            if (num.intValue() == 4) {
                return "news_list";
            }
            if (num.intValue() == 5) {
                return "activity";
            }
            return null;
        }
        return null;
    }

    public static void LIZIZ(String str, String str2, String str3, String str4, HashMap map) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("brand_ffcs", str);
            jSONObject.put("template_type", str2);
            jSONObject.put("card_name", str3);
            jSONObject.put("target", str4);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            }
            WidgetProcessUtil.INSTANCE.getClass();
            WidgetProcessUtil.LJII("fyp_card_click", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.mat.w.FeedWidgetMobHelper", "mobFypCardClickEvent", "java/lang/Exception", ProfileManager.VERSION);
            WidgetProcessUtil widgetProcessUtil = WidgetProcessUtil.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mobFypCardClickEvent err: ");
            sb.append(e.getMessage());
            String strRelease = StringBuilderCache.release(sb);
            widgetProcessUtil.getClass();
            WidgetProcessUtil.LJIIIIZZ("FeedWidgetMobHelper", strRelease);
        }
    }

    public static void LIZJ(String str, String str2, String str3, String str4, String str5, String str6, HashMap map) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("brand_ffcs", "Xiaomi");
            jSONObject.put("template_type", str);
            jSONObject.put("card_name", str2);
            jSONObject.put("shortcut1", str3);
            jSONObject.put("shortcut2", str4);
            jSONObject.put("shortcut3", str5);
            jSONObject.put("shortcut4", str6);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            }
            WidgetProcessUtil.INSTANCE.getClass();
            WidgetProcessUtil.LJII("fyp_card_show", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.mat.w.FeedWidgetMobHelper", "mobFypCardShowEvent", "java/lang/Exception", ProfileManager.VERSION);
            WidgetProcessUtil widgetProcessUtil = WidgetProcessUtil.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mobFypCardShowEvent err: ");
            sb.append(e.getMessage());
            String strRelease = StringBuilderCache.release(sb);
            widgetProcessUtil.getClass();
            WidgetProcessUtil.LJIIIIZZ("FeedWidgetMobHelper", strRelease);
        }
    }
}
