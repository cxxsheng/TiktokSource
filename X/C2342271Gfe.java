package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.ServerTimeExtra;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gfe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2342271Gfe {
    public static final void LIZIZ(String shelfIsEmpty, String updateListEmpty) {
        Intrinsics.checkNotNullParameter(shelfIsEmpty, "shelfIsEmpty");
        Intrinsics.checkNotNullParameter(updateListEmpty, "updateListEmpty");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("refresh_type", "set_list");
        linkedHashMap.put("shelf_list_empty", shelfIsEmpty);
        linkedHashMap.put("update_list_empty", updateListEmpty);
        C2340401Gcd.LIZ("live_local_life_refresh_shelf_list", linkedHashMap, true);
    }

    public static final void LJFF(long j, String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        C2340401Gcd.LIZIZ("live_life_performance_picture_net_request", MapsKt__MapsKt.mapOf(TuplesKt.to("duration", String.valueOf(j)), TuplesKt.to("status", status), TuplesKt.to("location", "live_shelf")), true);
    }

    public static final void LJ(long j, String toPosition, C2342251Gfc c2342251Gfc) {
        Intrinsics.checkNotNullParameter(toPosition, "toPosition");
        Map data = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("duration_time", String.valueOf(j / 1000.0f)), TuplesKt.to("to_position", toPosition));
        if (c2342251Gfc != null) {
            Intrinsics.checkNotNullParameter(data, "data");
            if (c2342251Gfc.LIZ(data, "shelfDidDisappear")) {
                return;
            }
        }
        C2340401Gcd.LIZ("live_life_shelf_duration", data, false);
    }

    public static final void LIZ(String location, String totalTime, String innerTime, String linkTime, Map<String, String> extraMap) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(totalTime, "totalTime");
        Intrinsics.checkNotNullParameter(innerTime, "innerTime");
        Intrinsics.checkNotNullParameter(linkTime, "linkTime");
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("location", location);
        linkedHashMap.put("total_time", totalTime);
        linkedHashMap.put("inner_time", innerTime);
        linkedHashMap.put("link_time", linkTime);
        linkedHashMap.putAll(extraMap);
        C2340401Gcd.LIZIZ("live_life_performance_network_timing", linkedHashMap, true);
    }

    public static final void LIZJ(int i, String url, String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(url, "url");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            linkedHashMap.put("need_retry", ProfileManager.VERSION);
        } else {
            linkedHashMap.put("need_retry", "0");
        }
        if (str != null) {
            linkedHashMap.put("select_tab_id", str);
        }
        if (str2 != null) {
            linkedHashMap.put("load_type", str2);
        }
        linkedHashMap.put("status_code", String.valueOf(i));
        linkedHashMap.put("request_url", url);
        C2340401Gcd.LIZ("live_life_shelf_api_request_time", linkedHashMap, true);
    }

    public static void LIZLLL(long j, String status, int i, String str, boolean z, String str2, String location, String time, ServerTimeExtra serverTimeExtra, String str3, String str4, Map map, int i2) {
        String str5;
        String errorMsg = str;
        String str6 = str2;
        String str7 = str4;
        String str8 = str3;
        if ((i2 & 8) != 0) {
            errorMsg = "";
        }
        if ((i2 & 16) != 0) {
            z = false;
        }
        if ((i2 & 32) != 0) {
            str6 = "icon";
        }
        Map map2 = null;
        if ((i2 & 256) != 0) {
            serverTimeExtra = null;
        }
        if ((i2 & 512) != 0) {
            str8 = null;
        }
        if ((i2 & 1024) != 0) {
            str7 = null;
        }
        if ((i2 & 2048) == 0) {
            map2 = map;
        }
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(time, "time");
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("duration", String.valueOf(j));
        pairArr[1] = TuplesKt.to("status", status);
        pairArr[2] = TuplesKt.to("location", location);
        pairArr[3] = TuplesKt.to("time", time);
        if (z) {
            str5 = ProfileManager.VERSION;
        } else {
            str5 = "0";
        }
        pairArr[4] = TuplesKt.to("use_cache", str5);
        pairArr[5] = TuplesKt.to("page_source", str6);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (serverTimeExtra != null) {
            long serverEndTime = serverTimeExtra.getServerEndTime() - serverTimeExtra.getServerStartTime();
            mapMutableMapOf.put("server_inner_time", String.valueOf(serverEndTime));
            mapMutableMapOf.put("link_time", String.valueOf(j - serverEndTime));
        }
        if (str8 != null) {
            mapMutableMapOf.put("select_tab_id", str8);
        }
        if (str7 != null) {
            mapMutableMapOf.put("load_type", str7);
        }
        if (Intrinsics.areEqual(status, "fail")) {
            mapMutableMapOf.put("error_code", String.valueOf(i));
            mapMutableMapOf.put("error_msg", errorMsg);
        }
        if (map2 != null) {
            mapMutableMapOf.putAll(map2);
        }
        C2340401Gcd.LIZIZ("live_life_performance_net_request", mapMutableMapOf, true);
    }
}
