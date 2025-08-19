package X;

import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.profit.lottery.LotteryRepository;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.17UX, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17UX {
    public static final void LIZLLL(LotteryRepository lotteryRepository, C21072517Ro lotteryInfo) {
        Intrinsics.checkNotNullParameter(lotteryRepository, "<this>");
        Intrinsics.checkNotNullParameter(lotteryInfo, "lotteryInfo");
        JSONObject jSONObject = new JSONObject();
        LIZ(lotteryRepository, jSONObject);
        BaseMonitor.LJIILIIL(jSONObject, "lottery_id", lotteryInfo.LIZ);
        LJ("ttlive_lottery_fetched_status", jSONObject);
    }

    public static final void LJ(String str, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject2, "status_code", "0");
        LiveTracingMonitor.LJIIIZ(str, LiveTracingMonitor.EventModule.LIVE_PROFIT, 0L, jSONObject2, jSONObject3, jSONObject);
    }

    public static final void LIZ(LotteryRepository lotteryRepository, JSONObject jSONObject) {
        BaseMonitor.LJIILIIL(jSONObject, "room_id", lotteryRepository.c.k6().getId());
        BaseMonitor.LJIILJJIL(jSONObject, "is_anchor", String.valueOf(lotteryRepository.LJFF()));
        BaseMonitor.LJIILJJIL(jSONObject, "user_id", ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId());
    }

    public static final void LIZIZ(String str, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject2, "status_code", "0");
        BaseMonitor.LJIILJJIL(jSONObject2, "lottery_from_im_status", str);
        LiveTracingMonitor.LJIIIZ("ttlive_lottery_from_im_status", LiveTracingMonitor.EventModule.LIVE_PROFIT, 0L, jSONObject2, jSONObject3, jSONObject);
    }

    public static final void LIZJ(String str, JSONObject jSONObject, Throwable th) {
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
}
