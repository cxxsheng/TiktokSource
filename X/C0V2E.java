package X;

import android.text.TextUtils;
import com.bytedance.apm.ApmAgent;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginErrorLiberationListSettings;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0V2E, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V2E {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String eventName, Pair... params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        JSONObject jSONObject = new JSONObject();
        for (Pair pair : params) {
            jSONObject.put((String) pair.getFirst(), pair.getSecond());
        }
        LIZIZ(eventName, jSONObject);
    }

    public static void LIZIZ(String str, JSONObject jSONObject) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            c793650Uy0.LIZJ(jSONObject.get(next), next);
        }
        ApmAgent.monitorEvent(str, jSONObject, null, null);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.AccountLoginMonitor", "com.ss.android.ugc.aweme.account.utils.AccountLoginMonitor", "report", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
    }

    public static void LIZJ(int i, Map map) {
        String str;
        Map mutableMap;
        Intrinsics.checkNotNullParameter(map, "map");
        if (i == 0) {
            str = "login_success";
        } else {
            str = "login_failure";
        }
        Object obj = GeckoXAdapter.INVALID_BUCKET_ID;
        String string = FormatExtensionKtKt.getString(map, "error_code");
        if (string == null) {
            string = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        int iLIZ = C425701eO.LIZ(-1, string);
        if (i == 1 && ArraysKt___ArraysKt.contains((int[]) AccountLoginErrorLiberationListSettings.LIZIZ.getValue(), iLIZ)) {
            mutableMap = MapsKt__MapsKt.toMutableMap(map);
            mutableMap.put("uc_verify_from_error_code", String.valueOf(iLIZ));
            mutableMap.put("error_code", "-1008");
        } else {
            mutableMap = map;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, (Map<String, String>) mutableMap, "com.ss.android.ugc.aweme.account.utils.AccountLoginMonitor", "com.ss.android.ugc.aweme.account.utils.AccountLoginMonitor", "reportLoginResultMob", "(ILjava/util/Map;)V", "0");
        JSONObject jSONObject = new JSONObject();
        String str2 = "";
        Object obj2 = map.get("login_method");
        if (obj2 == null) {
            obj2 = "";
        }
        jSONObject.put("login_method", obj2);
        jSONObject.put("status", i);
        if (i == 1) {
            Object obj3 = map.get("error_code");
            if (obj3 != null) {
                obj = obj3;
            }
            jSONObject.put("error_code", obj);
            Object obj4 = map.get("fail_info");
            if (obj4 == null) {
                obj4 = "";
            }
            jSONObject.put("error_msg", obj4);
        }
        String str3 = (String) map.get("carrier");
        if (str3 != null) {
            str2 = str3;
        }
        if (!TextUtils.isEmpty(str2)) {
            jSONObject.put("carrier", str2);
        }
        LIZIZ("slo_login_monitor", jSONObject);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("login status = ");
        sb.append(i);
        sb.append(" value = ");
        sb.append(map);
        AccountLog.LIZIZ(StringBuilderCache.release(sb));
    }
}
