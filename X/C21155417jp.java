package X;

import com.bytedance.android.live.ai.api.model.RechargeCurrentCacheData;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.recharge.order.Order;
import com.bytedance.android.live.recharge.trace.RechargeTraceStep;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.17jp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21155417jp {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJIIIZ(C21155217jn params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap map = new HashMap();
        LIZIZ(map, params, C17QG.class);
        C1148780ftJ.LIZLLL("livesdk_rd_recharge_panel_create_landscape", map, IRoom.class, C274780Aj3.class);
    }

    public static void LJIIIIZZ(int i, long j) {
        HashMap map = new HashMap();
        map.put("status", String.valueOf(i));
        map.put("duration", String.valueOf(j));
        C1148780ftJ.LIZJ("livesdk_rd_recharge_cache_hit_status_all", map);
    }

    public static void LIZ(HashMap map, C21155217jn c21155217jn) {
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC21155917ju interfaceC21155917ju = (InterfaceC21155917ju) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC21155917ju.class);
        if (interfaceC21155917ju != null) {
            Iterator<T> it = interfaceC21155917ju.C9().entrySet().iterator();
            while (it.hasNext()) {
                ((C17QH) ((Map.Entry) it.next()).getValue()).LIZ(map, c21155217jn);
            }
        }
    }

    public static void LIZJ(long j, String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        HashMap map = new HashMap();
        map.put("api_time_cost", String.valueOf(jCurrentTimeMillis));
        map.put("api_status", status);
        map.put("is_pb_enable", "0");
        C1148780ftJ.LIZJ("livesdk_rd_diamond_api_duration", map);
    }

    public static String LIZLLL(AbstractC21156117jw deal, C21155217jn c21155217jn) {
        Intrinsics.checkNotNullParameter(deal, "deal");
        if (deal instanceof C21156817k3) {
            if (c21155217jn != null && c21155217jn.LJ && deal.LIZJ().LJIILJJIL() == ((C21156817k3) deal).LIZIZ) {
                return "balance";
            }
            if (((C21156817k3) deal).LJII) {
                return "last_recharge";
            }
            return "default";
        }
        return "customized";
    }

    public static void LJIIJ(Order order, C21155217jn rechargeParams) {
        String strValueOf;
        String str;
        Intrinsics.checkNotNullParameter(order, "order");
        Intrinsics.checkNotNullParameter(rechargeParams, "rechargeParams");
        HashMap map = new HashMap();
        String str2 = "";
        if (!(order.getResult() instanceof C21170717mI)) {
            strValueOf = "";
        } else {
            Object result = order.getResult();
            Intrinsics.checkNotNull(result, "null cannot be cast to non-null type com.bytedance.android.live.recharge.platform.service.PayService.PayResult");
            strValueOf = String.valueOf(((C21170717mI) result).LIZ);
        }
        if (order.getResult() instanceof C21170717mI) {
            Object result2 = order.getResult();
            Intrinsics.checkNotNull(result2, "null cannot be cast to non-null type com.bytedance.android.live.recharge.platform.service.PayService.PayResult");
            str2 = ((C21170717mI) result2).LIZIZ;
        }
        map.put("failure_type", strValueOf);
        map.put("failure_msg", str2);
        if (order.getDeal() instanceof C21156817k3) {
            str = "official";
        } else {
            str = "customized";
        }
        map.put("event_module", str);
        LIZIZ(map, rechargeParams, C17QG.class);
        C1148780ftJ.LIZLLL("livesdk_recharge_fail_toast_show", map, IRoom.class, C274780Aj3.class);
    }

    public static void LJIIJJI(long j, String eventName, boolean z) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        HashMap map = new HashMap();
        map.put("request_page", "client");
        if (z) {
            map.put("stay_duration", String.valueOf(j));
        }
        C1148780ftJ.LIZJ(eventName, map);
    }

    public static void LIZIZ(HashMap map, C21155217jn rechargeParams, Object... filter) {
        Intrinsics.checkNotNullParameter(rechargeParams, "rechargeParams");
        Intrinsics.checkNotNullParameter(filter, "filter");
        if (map == null) {
            return;
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC21155917ju interfaceC21155917ju = (InterfaceC21155917ju) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC21155917ju.class);
        if (interfaceC21155917ju != null) {
            for (Object obj : filter) {
                C17QH c17qhHN0 = interfaceC21155917ju.HN0(obj);
                if (c17qhHN0 != null) {
                    c17qhHN0.LIZ(map, rechargeParams);
                }
            }
        }
    }

    public static void LJ(int i, long j, String type, String errorMsg) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        HashMap map = new HashMap();
        map.put("type", type);
        map.put("status", String.valueOf(i));
        map.put("error_msg", errorMsg);
        map.put("duration", String.valueOf(j));
        C1148780ftJ.LIZJ("livesdk_rd_cj_component_status_all", map);
    }

    public static void LJII(String eventName, C21155217jn rechargeParams, String str, int i) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(rechargeParams, "rechargeParams");
        HashMap map = new HashMap();
        if (str != null && str.length() != 0) {
            map.put("balance", str);
        }
        map.put("available_exchange_diamond", String.valueOf(i));
        LIZIZ(map, rechargeParams, C17QG.class);
        C1148780ftJ.LIZLLL(eventName, map, IRoom.class, C274780Aj3.class);
    }

    public static void LJIIL(String money, String eventModule, String moneyPaid, Map map, C21155217jn rechargeParams) {
        Intrinsics.checkNotNullParameter(money, "money");
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        Intrinsics.checkNotNullParameter(moneyPaid, "moneyPaid");
        Intrinsics.checkNotNullParameter(rechargeParams, "rechargeParams");
        HashMap map2 = new HashMap();
        map2.put("event_module", eventModule);
        map2.put("money", money);
        if (StringsKt__StringsJVMKt.equals$default(rechargeParams.LJIIJJI, "red_envelope", false, 2, null)) {
            map2.put("params_for_special", "tppp");
        }
        StringsKt__StringsKt.isBlank("");
        map2.put("pay_method", "");
        for (Map.Entry entry : map.entrySet()) {
            map2.put(entry.getKey(), entry.getValue());
        }
        map2.put("money_paid", moneyPaid);
        LIZ(map2, rechargeParams);
        C1148780ftJ.LIZLLL("livesdk_recharge_page_pay_click", map2, IRoom.class, C274780Aj3.class);
        C21066117Pc c21066117Pc = C21066017Pb.LIZ;
        C21066017Pb.LIZ(RechargeTraceStep.STEP_PAY_CLICK, map2);
    }

    public static void LJFF(String eventName, String money, String eventModule, String moneyPaid, Map map, C21155217jn rechargeParams) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(money, "money");
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        Intrinsics.checkNotNullParameter(moneyPaid, "moneyPaid");
        Intrinsics.checkNotNullParameter(rechargeParams, "rechargeParams");
        HashMap map2 = new HashMap();
        map2.put("event_module", eventModule);
        map2.put("money", money);
        map2.put("money_paid", moneyPaid);
        String str = rechargeParams.LJIIJJI;
        if (str != null && str.equals("red_envelope")) {
            map2.put("params_for_special", "tppp");
        }
        if (map != null) {
            map2.putAll(map);
        }
        if (Intrinsics.areEqual(eventName, "livesdk_recharge_show")) {
            RechargeCurrentCacheData currentRechargeCacheDataObject = ((IRechargeService) C1486800ogV.LIZ(IRechargeService.class)).getCurrentRechargeCacheDataObject();
            Intrinsics.checkNotNullExpressionValue(currentRechargeCacheDataObject, "getCurrentRechargeCacheDataObject(...)");
            currentRechargeCacheDataObject.setLivesdkRechargeShow(currentRechargeCacheDataObject.getLivesdkRechargeShow() + 1);
            currentRechargeCacheDataObject.setChargeSceneCode(rechargeParams.LJII);
            currentRechargeCacheDataObject.setChargeReasonCode(rechargeParams.LIZIZ);
            currentRechargeCacheDataObject.setRequestPageCode(rechargeParams.LIZJ);
            map2.put("live_realtime_feature", GsonProtectorUtils.toJson(new Gson(), currentRechargeCacheDataObject));
        }
        LIZ(map2, rechargeParams);
        C21060817Nb.LIZJ(map2);
        C21060817Nb.LIZIZ(map2);
        C1148780ftJ.LIZLLL(eventName, map2, IRoom.class, C274780Aj3.class);
    }

    public static void LJIILJJIL(InterfaceC1605870rmY revenueInstance, String eventName, String money, String eventModule, String moneyPaid, Integer num, Long l, C21155217jn rechargeParams) {
        String str;
        InterfaceC1645740sor interfaceC1645740sorZ7;
        Intrinsics.checkNotNullParameter(revenueInstance, "revenueInstance");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(money, "money");
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        Intrinsics.checkNotNullParameter(moneyPaid, "moneyPaid");
        Intrinsics.checkNotNullParameter(rechargeParams, "rechargeParams");
        HashMap map = new HashMap();
        map.put("event_module", eventModule);
        map.put("money", money);
        map.put("money_paid", moneyPaid);
        if (num != null && num.intValue() == 1) {
            str = "first_recharge";
        } else {
            str = LiveAudienceAvatarConfig.DEFAULT;
        }
        map.put("panel_type", str);
        if (num != null) {
            map.put("is_first_recharge", num.toString());
        }
        if (l != null) {
            map.put("given_scores", l.toString());
        }
        LIZ(map, rechargeParams);
        InterfaceC1640640sgd interfaceC1640640sgd = (InterfaceC1640640sgd) C1486800ogV.LIZLLL(revenueInstance, InterfaceC1640640sgd.class);
        if (interfaceC1640640sgd != null && (interfaceC1645740sorZ7 = interfaceC1640640sgd.z7()) != null) {
            interfaceC1645740sorZ7.sendLog(eventName, map);
        }
    }

    public static void LJIILIIL(String callerSource, String requestPage, String enterFrom, String chargeReason, long j, long j2, long j3, int i, String promotionSource, String urlPath, String str, int i2) {
        String extraString = str;
        if ((i2 & 1024) != 0) {
            extraString = "";
        }
        Intrinsics.checkNotNullParameter(callerSource, "callerSource");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(chargeReason, "chargeReason");
        Intrinsics.checkNotNullParameter(promotionSource, "promotionSource");
        Intrinsics.checkNotNullParameter(urlPath, "urlPath");
        Intrinsics.checkNotNullParameter(extraString, "extraString");
        C1148780ftJ.LIZLLL("livesdk_recharge_show_from_jsb", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("request_page", requestPage), TuplesKt.to("enter_from", enterFrom), TuplesKt.to("charge_reason", chargeReason), TuplesKt.to("money_diff", String.valueOf(j)), TuplesKt.to("gift_id", String.valueOf(j2)), TuplesKt.to("gift_money", String.valueOf(j3)), TuplesKt.to("business_scene", String.valueOf(i)), TuplesKt.to("promotion_source", promotionSource), TuplesKt.to("caller_url_path", urlPath), TuplesKt.to("caller_source", callerSource), TuplesKt.to("extra_string", extraString)), IRoom.class, C274780Aj3.class);
    }
}
