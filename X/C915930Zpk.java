package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.json.JSONObject;

/* renamed from: X.0Zpk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C915930Zpk {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme, String str, JSONObject jSONObject) {
        String string;
        if (aweme == null) {
            return;
        }
        LiveLogParam liveLogParamLJFF = LiveLogParamUtilKt.LJFF(aweme);
        if (str != null) {
            liveLogParamLJFF.LIZ = str;
        }
        liveLogParamLJFF.LIZIZ = "live_cell";
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        String str2 = "";
        if (itKeys != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObject.opt(next);
                if (objOpt == null || (string = objOpt.toString()) == null) {
                    string = "";
                }
                linkedHashMap.put(next, string);
            }
        }
        liveLogParamLJFF.LIZLLL(linkedHashMap);
        liveLogParamLJFF.LIZJ("follow_status", liveLogParamLJFF.LJ("is_fans"));
        liveLogParamLJFF.LIZJ("EVENT_ORIGIN_FEATURE", "TEMAI");
        String str3 = aweme.ecomPreviouspage;
        if (str3 != null) {
            str2 = str3;
        }
        liveLogParamLJFF.LIZJ("previous_page", str2);
        C921650Zyy.LIZ.LIZIZ("livesdk_preview_ecom_coin_label_show", liveLogParamLJFF);
    }
}
