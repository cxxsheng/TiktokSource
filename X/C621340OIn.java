package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0OIn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C621340OIn {
    public static String LIZ(String rawSchema, String str, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(rawSchema, "rawSchema");
        Uri.Builder builderBuildUpon = Uri.parse(rawSchema).buildUpon();
        builderBuildUpon.appendQueryParameter("enter_from_method", C622130OLo.LJIIJJI("enter_method"));
        builderBuildUpon.appendQueryParameter("enter_from_second", C622130OLo.LJFF());
        if (str5 != null) {
            try {
                JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(Uri.decode(str5));
                if (jSONObjectOrNull != null) {
                    jSONObjectOrNull.put("carrier_source", jSONObjectOrNull.optString("enter_from_merge"));
                    jSONObjectOrNull.put("source_method", jSONObjectOrNull.optString("enter_method"));
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOrNull);
                    if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString != null) {
                        String strEncode = Uri.encode(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        if (strEncode != null) {
                            str5 = strEncode;
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.wid.pro227", "geseasc", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        } else {
            str5 = null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("live_room_author_id", str);
        jSONObject.put("live_room_id", str2);
        jSONObject.put("entrance_info", str5);
        jSONObject.put("height_percent", "73");
        builderBuildUpon.appendQueryParameter("common_search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        HashMap<String, String> mapLJIIIIZZ = C622130OLo.LJIIIIZZ();
        Intrinsics.checkNotNullExpressionValue(mapLJIIIIZZ, "getEventGeneralParams(...)");
        for (Map.Entry<String, String> entry : mapLJIIIIZZ.entrySet()) {
            jSONObject3.put(entry.getKey(), entry.getValue());
        }
        jSONObject2.put("general_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
        jSONObject2.put("promotion_live_list_config", str6);
        jSONObject2.put("author_sell_score", str4);
        jSONObject2.put("live_list_channel", str3);
        builderBuildUpon.appendQueryParameter("promotion_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
