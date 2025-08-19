package X;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mob.PoiChainDurationMonitor;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zb9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1906320zb9 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJ(PoiChainDurationMonitor durationMonitor) {
        Intrinsics.checkNotNullParameter(durationMonitor, "durationMonitor");
        C1015760cQl c1015760cQl = new C1015760cQl("poi_content_fill_start");
        c1015760cQl.LIZ("dito_page_entity_id", (String) ((ConcurrentHashMap) durationMonitor.LJ).get("dito_page_entity_id"));
        c1015760cQl.LIZLLL = true;
        durationMonitor.LIZLLL(c1015760cQl.LIZJ());
    }

    public static void LJIIL(PoiChainDurationMonitor durationMonitor) {
        Intrinsics.checkNotNullParameter(durationMonitor, "durationMonitor");
        C1015760cQl c1015760cQl = new C1015760cQl("poi_request_send");
        c1015760cQl.LIZ("dito_page_entity_id", (String) ((ConcurrentHashMap) durationMonitor.LJ).get("dito_page_entity_id"));
        c1015760cQl.LIZLLL = true;
        durationMonitor.LIZLLL(c1015760cQl.LIZJ());
    }

    public static void LIZ(PoiChainDurationMonitor durationMonitor) {
        Intrinsics.checkNotNullParameter(durationMonitor, "durationMonitor");
        C1015760cQl c1015760cQl = new C1015760cQl("poi_page_create");
        c1015760cQl.LIZLLL = true;
        c1015760cQl.LIZ("activity_create", (String) ((ConcurrentHashMap) durationMonitor.LJ).get("activity_create"));
        c1015760cQl.LIZ("layout_inflate", (String) ((ConcurrentHashMap) durationMonitor.LJ).get("layout_inflate"));
        c1015760cQl.LIZ("param_init", (String) ((ConcurrentHashMap) durationMonitor.LJ).get("param_init"));
        c1015760cQl.LIZ("view_init", (String) ((ConcurrentHashMap) durationMonitor.LJ).get("view_init"));
        c1015760cQl.LIZ("lynxview_preload", (String) ((ConcurrentHashMap) durationMonitor.LJ).get("lynxview_preload"));
        durationMonitor.LIZLLL(c1015760cQl.LIZJ());
    }

    public static void LJIIIIZZ(PoiChainDurationMonitor durationMonitor, String duration) {
        Intrinsics.checkNotNullParameter(durationMonitor, "durationMonitor");
        Intrinsics.checkNotNullParameter(duration, "duration");
        C1015760cQl c1015760cQl = new C1015760cQl("poi_request_biz_data_handle");
        c1015760cQl.LIZ("biz_handle_duration", duration);
        c1015760cQl.LIZLLL = true;
        durationMonitor.LIZLLL(c1015760cQl.LIZJ());
    }

    public static void LIZIZ(PoiChainDurationMonitor durationMonitor, String type) {
        long j;
        Intrinsics.checkNotNullParameter(durationMonitor, "durationMonitor");
        Intrinsics.checkNotNullParameter(type, "type");
        durationMonitor.getClass();
        synchronized (durationMonitor) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("session_id", durationMonitor.LIZ);
            linkedHashMap.put("type", type);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            linkedHashMap.put("total_duration", String.valueOf(jElapsedRealtime - durationMonitor.LIZIZ));
            C1015700cQf c1015700cQf = durationMonitor.LJIIIIZZ;
            if (c1015700cQf != null) {
                String strRelease = c1015700cQf.LIZJ;
                if (Intrinsics.areEqual(strRelease, "poi_request_finish") && !Intrinsics.areEqual(((ConcurrentHashMap) c1015700cQf.LIZIZ).get("result"), "0")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append("_failed");
                    strRelease = StringBuilderCache.release(sb);
                }
                linkedHashMap.put("last_event", strRelease);
                j = c1015700cQf.LIZ;
            } else {
                linkedHashMap.put("last_event", "poi_page_create");
                j = durationMonitor.LIZIZ;
            }
            linkedHashMap.put("dito_page_entity_id", ((ConcurrentHashMap) durationMonitor.LJ).get("dito_page_entity_id"));
            linkedHashMap.put("last_duration", String.valueOf(jElapsedRealtime - j));
            durationMonitor.LJIIJ.LIZ("poi_page_bounce", linkedHashMap);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Event Name: poi_page_bounce, ");
            sb2.append(linkedHashMap);
            StringBuilderCache.release(sb2);
        }
    }

    public static void LJIILIIL(PoiChainDurationMonitor durationMonitor, String key, String str) {
        Intrinsics.checkNotNullParameter(durationMonitor, "durationMonitor");
        Intrinsics.checkNotNullParameter(key, "key");
        durationMonitor.LJFF(key, str);
    }

    public static void LJFF(PoiChainDurationMonitor durationMonitor, String s, String reason) {
        Intrinsics.checkNotNullParameter(durationMonitor, "durationMonitor");
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(reason, "reason");
        C1015760cQl c1015760cQl = new C1015760cQl("dito_data_parse_end");
        c1015760cQl.LIZ("result", s);
        c1015760cQl.LIZ(MiPushCommandMessage.KEY_REASON, reason);
        c1015760cQl.LIZ("dito_page_entity_id", (String) ((ConcurrentHashMap) durationMonitor.LJ).get("dito_page_entity_id"));
        c1015760cQl.LIZLLL = true;
        durationMonitor.LIZLLL(c1015760cQl.LIZJ());
    }

    public static void LJIIJJI(PoiChainDurationMonitor durationMonitor, String s, String reason) {
        Intrinsics.checkNotNullParameter(durationMonitor, "durationMonitor");
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(reason, "reason");
        C1015760cQl c1015760cQl = new C1015760cQl("poi_request_finish");
        c1015760cQl.LIZ("result", s);
        c1015760cQl.LIZ(MiPushCommandMessage.KEY_REASON, reason);
        c1015760cQl.LIZ("dito_page_entity_id", (String) ((ConcurrentHashMap) durationMonitor.LJ).get("dito_page_entity_id"));
        c1015760cQl.LIZLLL = true;
        durationMonitor.LIZLLL(c1015760cQl.LIZJ());
    }

    public static void LJIIIZ(PoiChainDurationMonitor durationMonitor, String requestNetworkDuration, String totalReceivedBytes, String beforeNetworkDuration, String afterNetworkDuration, HashMap map) {
        Intrinsics.checkNotNullParameter(durationMonitor, "durationMonitor");
        Intrinsics.checkNotNullParameter(requestNetworkDuration, "requestNetworkDuration");
        Intrinsics.checkNotNullParameter(totalReceivedBytes, "totalReceivedBytes");
        Intrinsics.checkNotNullParameter(beforeNetworkDuration, "beforeNetworkDuration");
        Intrinsics.checkNotNullParameter(afterNetworkDuration, "afterNetworkDuration");
        LJIIJ(durationMonitor, requestNetworkDuration, totalReceivedBytes, beforeNetworkDuration, afterNetworkDuration, map, null);
    }

    public static void LJI(PoiChainDurationMonitor durationMonitor, long j, boolean z, int i, long j2, long j3, Function1 function1) {
        Intrinsics.checkNotNullParameter(durationMonitor, "durationMonitor");
        C1015760cQl c1015760cQl = new C1015760cQl("poi_fmp_complete");
        String str = (String) ((ConcurrentHashMap) durationMonitor.LJ).get("is_retry");
        String str2 = "0";
        if (str == null) {
            str = "0";
        }
        c1015760cQl.LIZ("is_retry", str);
        if (z) {
            str2 = ProfileManager.VERSION;
        }
        c1015760cQl.LIZ("is_new", str2);
        c1015760cQl.LIZ("type", String.valueOf(i));
        c1015760cQl.LIZ("total_cost", String.valueOf(j2));
        c1015760cQl.LIZ("total_count", String.valueOf(j3));
        c1015760cQl.LIZ("dito_page_entity_id", (String) ((ConcurrentHashMap) durationMonitor.LJ).get("dito_page_entity_id"));
        String str3 = (String) ((ConcurrentHashMap) durationMonitor.LJ).get("server_trace");
        if (str3 != null) {
            c1015760cQl.LIZ("server_trace", str3);
        }
        String str4 = (String) ((ConcurrentHashMap) durationMonitor.LJ).get("network_detail_time");
        if (str4 != null) {
            c1015760cQl.LIZ("network_detail_time", str4);
        }
        c1015760cQl.LIZIZ = j;
        if (function1 != null) {
            function1.invoke(c1015760cQl);
        }
        durationMonitor.LIZLLL(c1015760cQl.LIZJ());
    }

    public static void LJIIJ(PoiChainDurationMonitor durationMonitor, String requestNetworkDuration, String totalReceivedBytes, String beforeNetworkDuration, String afterNetworkDuration, HashMap map, DitoPageInfo ditoPageInfo) {
        Map<String, String> globalTrackParamsStrMap;
        Intrinsics.checkNotNullParameter(durationMonitor, "durationMonitor");
        Intrinsics.checkNotNullParameter(requestNetworkDuration, "requestNetworkDuration");
        Intrinsics.checkNotNullParameter(totalReceivedBytes, "totalReceivedBytes");
        Intrinsics.checkNotNullParameter(beforeNetworkDuration, "beforeNetworkDuration");
        Intrinsics.checkNotNullParameter(afterNetworkDuration, "afterNetworkDuration");
        C1015760cQl c1015760cQl = new C1015760cQl("poi_request_cost");
        c1015760cQl.LIZ("total_request_duration", requestNetworkDuration);
        c1015760cQl.LIZ("network_total_received_bytes", totalReceivedBytes);
        c1015760cQl.LIZ("detail_client_pre_network_duration", beforeNetworkDuration);
        c1015760cQl.LIZ("detail_client_after_network_duration", afterNetworkDuration);
        c1015760cQl.LIZ("client_pre_network_duration", beforeNetworkDuration);
        c1015760cQl.LIZ("client_after_network_duration", afterNetworkDuration);
        c1015760cQl.LIZ("dito_page_entity_id", (String) ((ConcurrentHashMap) durationMonitor.LJ).get("dito_page_entity_id"));
        c1015760cQl.LIZLLL = true;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                c1015760cQl.LIZ((String) entry.getKey(), (String) entry.getValue());
            }
        }
        if (ditoPageInfo != null && (globalTrackParamsStrMap = ditoPageInfo.getGlobalTrackParamsStrMap()) != null) {
            for (Map.Entry<String, String> entry2 : globalTrackParamsStrMap.entrySet()) {
                c1015760cQl.LIZ(entry2.getKey(), entry2.getValue());
            }
        }
        durationMonitor.LIZLLL(c1015760cQl.LIZJ());
    }

    public static void LIZJ(PoiChainDurationMonitor durationMonitor, String str, String str2, long j, String str3, String bundle, long j2, String str4, HashMap map) {
        Intrinsics.checkNotNullParameter(durationMonitor, "durationMonitor");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C1015760cQl c1015760cQl = new C1015760cQl("poi_card_fill");
        c1015760cQl.LIZ("name", str);
        c1015760cQl.LIZ("type", str2);
        c1015760cQl.LIZ("result", str3);
        c1015760cQl.LIZ("self_duration", String.valueOf(j));
        c1015760cQl.LIZ("bundle", bundle);
        c1015760cQl.LIZ("gecko_id", String.valueOf(j2));
        if (str4 == null) {
            str4 = "";
        }
        c1015760cQl.LIZ("sub_type", str4);
        c1015760cQl.LIZ("dito_page_entity_id", (String) ((ConcurrentHashMap) durationMonitor.LJ).get("dito_page_entity_id"));
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                c1015760cQl.LIZ((String) entry.getKey(), (String) entry.getValue());
            }
        }
        durationMonitor.LIZLLL(c1015760cQl.LIZJ());
    }
}
