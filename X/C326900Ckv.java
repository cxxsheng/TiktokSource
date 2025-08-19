package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.UrlBuilderV2;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ckv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326900Ckv {
    public static String LIZ(String str, Map map) {
        String str2;
        String str3;
        String str4;
        JSONObject jSONObject;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String str5 = null;
        if (map != null) {
            str2 = (String) map.get("search_params");
        } else {
            str2 = null;
        }
        if (map != null) {
            str3 = (String) map.get("source_page");
        } else {
            str3 = null;
        }
        if (map != null) {
            str4 = (String) map.get("carrier_source");
        } else {
            str4 = null;
        }
        if (C337620D5h.LIZJ(str2)) {
            if (str == null) {
                return null;
            }
            UrlBuilderV2 urlBuilderV2 = new UrlBuilderV2(str);
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject = new JSONObject(str2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.vid82.vid83", "buvisc", "java/lang/Exception", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
            jSONObject2.put("search_params", jSONObject);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
            urlBuilderV2.addOrReplaceParam("tracker", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
            try {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(str2));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.sh.anc.vid82.vid83", "buvisc", "java/lang/Exception", ProfileManager.VERSION);
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            }
            Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            urlBuilderV2.addOrReplaceParam("search_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            if (str3 != null) {
                if (!C337620D5h.LIZJ(str3)) {
                    str3 = null;
                }
                if (str3 != null) {
                    urlBuilderV2.addOrReplaceParam("enter_from", str3);
                }
            }
            if (str4 != null) {
                if (C337620D5h.LIZJ(str4)) {
                    str5 = str4;
                }
                if (str5 != null) {
                    urlBuilderV2.addOrReplaceParam("carrier_source", str5);
                }
            }
            return urlBuilderV2.build();
        }
        return str;
    }
}
