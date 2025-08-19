package X;

import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1CwY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2250831CwY {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("creative_id");
        String strOptString2 = jSONObject.optString("log_extra");
        String strOptString3 = jSONObject.optString("group_id");
        IAdLogService iAdLogServiceLIZIZ = C21400218iD.LIZIZ();
        Intrinsics.checkNotNull(strOptString);
        C19818112Zc c19818112ZcLIZ = iAdLogServiceLIZIZ.LIZ("ask_answer_ad", str, strOptString, strOptString2, strOptString3, null);
        c19818112ZcLIZ.LIZLLL("answer_card", "refer");
        HashMap map = new HashMap();
        map.put("components_type", UGCMonitor.TYPE_VIDEO);
        c19818112ZcLIZ.LIZ(map);
        c19818112ZcLIZ.LJIIIZ();
    }

    public static Map LIZ(FormatPlayServiceLogic formatPlayServiceLogic, View view) {
        C1711350uWg c1711350uWg;
        InterfaceC1162204Zt<String> interfaceC1162204ZtBl1;
        String value;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        String strOptString;
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        if (formatPlayServiceLogic != null && (c1711350uWg = formatPlayServiceLogic.e) != null && (interfaceC1162204ZtBl1 = c1711350uWg.bl1()) != null && (value = interfaceC1162204ZtBl1.getValue()) != null) {
            try {
                JSONObject jSONObject = new JSONObject(new JSONObject(value).optString("chat_extra", ""));
                if (Intrinsics.areEqual(jSONObject.optString("use_exist_answer", ""), "brand_ad") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("extra_brand_ad")) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("btm")) != null && (strOptString = jSONObjectOptJSONObject2.optString("format_click_message")) != null) {
                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                    PageFinder pageFinderVia = PageFinder.via(view);
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                    Map<String, Object> mapCreateReportParams = btmSDK.createReportParams(strOptString, pageFinderVia);
                    LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapCreateReportParams.size()));
                    for (Object obj : mapCreateReportParams.entrySet()) {
                        Object key = ((Map.Entry) obj).getKey();
                        Object value2 = ((Map.Entry) obj).getValue();
                        if (value2 == null || (string = value2.toString()) == null) {
                            string = "";
                        }
                        linkedHashMap.put(key, string);
                    }
                    return linkedHashMap;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.ut.FormatAdUtil", "getMessageBtm", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return new HashMap();
    }

    public static void LIZIZ(Context context, String label) {
        FormatPlayServiceLogic formatPlayServiceLogic;
        C1711350uWg c1711350uWg;
        InterfaceC1162204Zt<String> interfaceC1162204ZtBl1;
        String value;
        String strOptString;
        String strOptString2;
        String str = "";
        Intrinsics.checkNotNullParameter(label, "label");
        if (context != null && (formatPlayServiceLogic = (FormatPlayServiceLogic) RipsDslKt.getRipsService(context, FormatPlayServiceLogic.class, RipsScene.ChatRoom)) != null && (c1711350uWg = formatPlayServiceLogic.e) != null && (interfaceC1162204ZtBl1 = c1711350uWg.bl1()) != null && (value = interfaceC1162204ZtBl1.getValue()) != null) {
            try {
                JSONObject jSONObject = new JSONObject(new JSONObject(value).optString("chat_extra", ""));
                if (Intrinsics.areEqual(jSONObject.optString("use_exist_answer", ""), "brand_ad")) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extra_img_click_url");
                    String strOptString3 = null;
                    if (jSONObjectOptJSONObject != null) {
                        strOptString = jSONObjectOptJSONObject.optString("creative_id");
                        strOptString2 = jSONObjectOptJSONObject.optString("log_extra");
                        strOptString3 = jSONObjectOptJSONObject.optString("group_id");
                    } else {
                        strOptString = null;
                        strOptString2 = null;
                    }
                    IAdLogService iAdLogServiceLIZIZ = C21400218iD.LIZIZ();
                    if (strOptString != null) {
                        str = strOptString;
                    }
                    C19818112Zc c19818112ZcLIZ = iAdLogServiceLIZIZ.LIZ("ask_answer_ad", label, str, strOptString2, strOptString3, null);
                    c19818112ZcLIZ.LIZLLL("answer_card", "refer");
                    HashMap map = new HashMap();
                    map.put("components_type", "image");
                    c19818112ZcLIZ.LIZ(map);
                    c19818112ZcLIZ.LJIIIZ();
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.ut.FormatAdUtil", "logAdEvent", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
