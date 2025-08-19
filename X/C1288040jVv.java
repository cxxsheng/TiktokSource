package X;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: X.0jVv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1288040jVv {
    public static C1288050jVw LIZ;
    public static final Set<String> LIZIZ;
    public static final double LIZJ;

    static {
        HashSet hashSet = new HashSet();
        LIZIZ = hashSet;
        LIZJ = 1.0E-9d;
        hashSet.add("ttnet_high_lvl_conn");
        hashSet.add("multinetwork");
        hashSet.add("mpa_client");
        hashSet.add("ttnet_feedback_detect");
        hashSet.add("ttnet_exception_detect");
        hashSet.add("ttnet_stress_detect");
        hashSet.add("ttnet_polling_detect");
        hashSet.add("long_cost_net_task");
        hashSet.add("ws_all");
        hashSet.add("frontier_all");
        hashSet.add("frontier_msg");
        hashSet.add("user_msg");
        hashSet.add("store_idc");
        hashSet.add("ttnet_route_select");
        hashSet.add("ws_ping");
        hashSet.add("frontier_online");
        hashSet.add("ttnet_all_log");
        hashSet.add("cookie_mismatch");
        hashSet.add("cronet_native_requestlog");
        hashSet.add("ttnet_debug_trace_info");
        hashSet.add("ttnet_http_dns_fail");
        hashSet.add("ttnet_tnc_update_result");
        hashSet.add("cronet_native_requestlog_empty");
        hashSet.add("frontier_qos");
        hashSet.add("ttnet_net_exp");
        hashSet.add("bad_request_diagnosis");
        hashSet.add("ttnet_raw_detect");
        hashSet.add("gna_raw_detect");
        hashSet.add("ttnet_network_environment");
        hashSet.add("game_network");
        hashSet.add("ttnet_zstd_stream");
        hashSet.add("ttnet_zstd_dict_error");
        hashSet.add("ttnet_load");
        hashSet.add("ttnet_insec_rect");
        hashSet.add("ttquiche_native_request_log");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1288050jVw LIZ(int r22, org.json.JSONObject r23) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1288040jVv.LIZ(int, org.json.JSONObject):X.0jVw");
    }

    public static boolean LIZIZ(JSONObject jSONObject, String str, List<String> list, Set<String> set) {
        JSONObject jSONObjectOptJSONObject;
        if (TextUtils.isEmpty(str) || (jSONObjectOptJSONObject = jSONObject.optJSONObject(str)) == null) {
            return false;
        }
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.isEmpty(next)) {
                if (set != null) {
                    HashSet hashSet = (HashSet) set;
                    if (hashSet.isEmpty() || !hashSet.contains(next)) {
                    }
                }
                ((ArrayList) list).add(next);
            }
        }
        return !((ArrayList) list).isEmpty();
    }
}
