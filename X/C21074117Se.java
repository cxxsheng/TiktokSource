package X;

import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.profit.redpacket.RedPacketDataSource;
import com.bytedance.android.live.profit.redpacket.RedPacketRepository;
import com.bytedance.android.live.profit.redpacket.RedPacketRushResult;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.17Se, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21074117Se {
    public static final void LIZ(RedPacketRepository redPacketRepository, JSONObject jSONObject) {
        BaseMonitor.LJIILIIL(jSONObject, "room_id", redPacketRepository.b.k6().getId());
        BaseMonitor.LJIILJJIL(jSONObject, "is_anchor", String.valueOf(redPacketRepository.b.isAnchor()));
        BaseMonitor.LJIILJJIL(jSONObject, "user_id", ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId());
    }

    public static final void LJFF(List redPacketList, RedPacketRepository redPacketRepository) {
        Intrinsics.checkNotNullParameter(redPacketRepository, "<this>");
        Intrinsics.checkNotNullParameter(redPacketList, "redPacketList");
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIIL(jSONObject, "red_packet_list_count", redPacketList.size());
        LIZ(redPacketRepository, jSONObject);
        if (!redPacketList.isEmpty()) {
            Iterator it = redPacketList.iterator();
            int i = 0;
            while (it.hasNext()) {
                C17SY c17sy = (C17SY) it.next();
                JSONObject jSONObject2 = new JSONObject();
                LIZIZ(jSONObject2, c17sy);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("redpacketInfo");
                sb.append(i);
                BaseMonitor.LJIILL(jSONObject, StringBuilderCache.release(sb), jSONObject2);
                i++;
            }
        }
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject3, "status_code", "0");
        LiveTracingMonitor.LJIIIZ("ttlive_redpacket_fetched_status", LiveTracingMonitor.EventModule.LIVE_PROFIT, 0L, jSONObject3, jSONObject4, jSONObject);
    }

    public static final void LIZIZ(JSONObject jSONObject, C17SY c17sy) {
        boolean z;
        String str;
        long jLongValue;
        String webcastId = c17sy.LJI.getWebcastId();
        BaseMonitor.LJIILJJIL(jSONObject, "red_packet_id", c17sy.LIZ);
        if (webcastId != null && webcastId.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            String webcastId2 = c17sy.LJI.getWebcastId();
            if (webcastId2 == null) {
                webcastId2 = "";
            }
            BaseMonitor.LJIILJJIL(jSONObject, "red_packet_sender_id", webcastId2);
        } else {
            BaseMonitor.LJIILJJIL(jSONObject, "red_packet_sender_id", c17sy.LJI.getIdString());
        }
        if (c17sy.LJIIJJI == RedPacketDataSource.API) {
            str = "API";
        } else {
            str = "IM";
        }
        BaseMonitor.LJIILJJIL(jSONObject, "red_packet_data_source", str);
        BaseMonitor.LJIILJJIL(jSONObject, "red_packet_is_risk_sender", String.valueOf(c17sy.LJIIL));
        BaseMonitor.LJIILIIL(jSONObject, "red_packet_send_time", c17sy.LIZJ.a);
        BaseMonitor.LJIILIIL(jSONObject, "red_packet_delay_time", c17sy.LIZLLL.a / C21075617St.c);
        BaseMonitor.LJIILIIL(jSONObject, "red_packet_availableAt", c17sy.LJ.a);
        Long l = (Long) ((LinkedHashMap) c17sy.LJIIZILJ).get("local_time");
        long jLongValue2 = 0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        BaseMonitor.LJIILIIL(jSONObject, "local_time", jLongValue);
        Long l2 = (Long) ((LinkedHashMap) c17sy.LJIIZILJ).get("server_time");
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        }
        BaseMonitor.LJIILIIL(jSONObject, "server_time", jLongValue2);
    }

    public static final void LIZJ(JSONObject jSONObject, RedPacketRushResult redPacketRushResult, String str) {
        int i;
        long j;
        C21074717Sk c21074717Sk;
        C21074717Sk c21074717Sk2;
        boolean z = redPacketRushResult instanceof C21074717Sk;
        if (z && (c21074717Sk2 = (C21074717Sk) redPacketRushResult) != null) {
            i = c21074717Sk2.LIZ;
        } else {
            i = 0;
        }
        if (z && (c21074717Sk = (C21074717Sk) redPacketRushResult) != null) {
            j = c21074717Sk.LIZJ;
        } else {
            j = 0;
        }
        BaseMonitor.LJIIL(jSONObject, "red_packet_rush_result_coin_count", i);
        BaseMonitor.LJIILIIL(jSONObject, "red_packet_rush_result_gift_id", j);
        BaseMonitor.LJIILJJIL(jSONObject, "red_packet_rush_result_status", str);
    }

    public static final void LJ(String str, JSONObject jSONObject, Throwable th) {
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject2, "status_code", GeckoXAdapter.INVALID_BUCKET_ID);
        BaseMonitor.LJIIL(jSONObject, "error_code", C21236917wy.LIZ(th));
        String strLIZ = C284160AyB.LIZ(th);
        if (strLIZ == null) {
            strLIZ = th.toString();
        }
        BaseMonitor.LJIILJJIL(jSONObject, "error_msg", strLIZ);
        LiveTracingMonitor.LJIIIZ(str, LiveTracingMonitor.EventModule.LIVE_PROFIT, 0L, jSONObject2, jSONObject3, jSONObject);
    }

    public static final void LJI(RedPacketRepository redPacketRepository, C17SY redPacketInfo, String statusMsg) {
        Intrinsics.checkNotNullParameter(redPacketRepository, "<this>");
        Intrinsics.checkNotNullParameter(redPacketInfo, "redPacketInfo");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        JSONObject jSONObject = new JSONObject();
        LIZ(redPacketRepository, jSONObject);
        LIZIZ(jSONObject, redPacketInfo);
        BaseMonitor.LJIILJJIL(jSONObject, "red_packet_from_im_status", statusMsg);
        LIZLLL("ttlive_redpacket_from_im_status", "red_packet_from_im_status", statusMsg, jSONObject);
    }

    public static final void LIZLLL(String str, String str2, String str3, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject2, "status_code", "0");
        BaseMonitor.LJIILJJIL(jSONObject2, str2, str3);
        LiveTracingMonitor.LJIIIZ(str, LiveTracingMonitor.EventModule.LIVE_PROFIT, 0L, jSONObject2, jSONObject3, jSONObject);
    }
}
