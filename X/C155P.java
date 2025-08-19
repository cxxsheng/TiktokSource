package X;

import com.bytedance.android.ec.core.address.AddressEventReporter;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.155P, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C155P {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(String str, boolean z) {
        String str2;
        Pair[] pairArr = new Pair[2];
        if (z) {
            str2 = "setting_null";
        } else {
            str2 = "parse_error";
        }
        pairArr[0] = TuplesKt.to("category", str2);
        pairArr[1] = TuplesKt.to("detail", str);
        LIZ(1002, "SETTINGS_RETURN_NULL", MapsKt__MapsKt.mapOf(pairArr));
    }

    public static void LIZ(int i, String str, Map map) {
        Set<Map.Entry> setEntrySet;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", i);
        jSONObject.put("message", str);
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            for (Map.Entry entry : setEntrySet) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        }
        AddressEventReporter.LIZLLL("ec_address_sdk_monitor", jSONObject);
    }

    public static void LIZLLL(Integer num, String source, String str) {
        Intrinsics.checkNotNullParameter(source, "source");
        LIZ(2002, "REPORT_ADDRESS_NET_ERROR", MapsKt__MapsKt.mapOf(TuplesKt.to("status_code", num), TuplesKt.to("source", source), TuplesKt.to("log_id", str)));
    }

    public static void LIZIZ(String changeType, Integer num, String str, boolean z) {
        String str2;
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        Pair[] pairArr = new Pair[4];
        if (z) {
            str2 = "list_empty";
        } else {
            str2 = "net_error";
        }
        pairArr[0] = TuplesKt.to("category", str2);
        pairArr[1] = TuplesKt.to("status_code", num);
        pairArr[2] = TuplesKt.to("change_type", changeType);
        pairArr[3] = TuplesKt.to("log_id", str);
        LIZ(2001, "GET_ADDRESS_NET_ERROR", MapsKt__MapsKt.mapOf(pairArr));
    }
}
