package X;

import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.bytedance.android.live.recharge.model.ExchangeType;
import com.bytedance.android.live.recharge.trace.ExchangeTraceEvent;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.17nO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21177517nO {
    public static final void LIZ(C21177617nP c21177617nP, String step, Function1<? super C21181717o4, Unit> function1) {
        String str;
        String str2;
        String string;
        Intrinsics.checkNotNullParameter(c21177617nP, "<this>");
        Intrinsics.checkNotNullParameter(step, "step");
        C21181717o4 c21181717o4 = new C21181717o4();
        c21181717o4.LIZ.put("exchange_session_id", c21177617nP.LJII);
        Map<String, Object> map = c21181717o4.LIZ;
        ExchangeType exchangeType = c21177617nP.LIZ.LIZIZ;
        Intrinsics.checkNotNullParameter(exchangeType, "<this>");
        switch (C21175417n3.LIZ[exchangeType.ordinal()]) {
            case 1:
                str = "gift";
                break;
            case 2:
                str = "fast_gift";
                break;
            case 3:
                str = "gift_guide";
                break;
            case 4:
                str = "fans";
                break;
            case 5:
                str = "red_packet";
                break;
            case 6:
                str = "lottery";
                break;
            case 7:
                str = "barrage";
                break;
            case 8:
                str = "lottery_join_fans";
                break;
            case 9:
                str = "fans_send_gift";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        map.put("exchange_type", str);
        c21181717o4.LIZ.put("diamond_difference", String.valueOf(c21177617nP.LIZ.LIZJ));
        Map<String, Object> map2 = c21181717o4.LIZ;
        AbstractC21185717oi abstractC21185717oiLIZ = C21178417nX.LIZ();
        Intrinsics.checkNotNullParameter(abstractC21185717oiLIZ, "<this>");
        if (Intrinsics.areEqual(abstractC21185717oiLIZ, C21189117pG.LIZ)) {
            str2 = "unknown";
        } else if (Intrinsics.areEqual(abstractC21185717oiLIZ, C21189017pF.LIZ)) {
            str2 = "gold";
        } else if (Intrinsics.areEqual(abstractC21185717oiLIZ, C21188917pE.LIZ)) {
            str2 = "gemstone";
        } else if (Intrinsics.areEqual(abstractC21185717oiLIZ, C21188717pC.LIZ)) {
            str2 = "cash";
        } else if (Intrinsics.areEqual(abstractC21185717oiLIZ, C21188817pD.LIZ)) {
            str2 = "equivalent_cash_value";
        } else {
            throw new NoWhenBranchMatchedException();
        }
        map2.put("income_currency", str2);
        c21181717o4.LIZ.put("income_balance", String.valueOf(c21177617nP.LIZJ()));
        Map<String, Object> map3 = c21181717o4.LIZ;
        Long l = c21177617nP.LIZ.LJI;
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        map3.put("selected_gift_id", string);
        Map<String, String> map4 = c21177617nP.LIZ.LJFF;
        if (map4 != null) {
            c21181717o4.LIZ.putAll(map4);
        }
        c21181717o4.LIZ.put("live_incentive_income_exchange_ui_style", Integer.valueOf(C20470214wb.LIZ()));
        if (function1 != null) {
            function1.invoke(c21181717o4);
        }
        String name = LiveTracingMonitor.EventModule.EXCHANGE.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String eventType = ExchangeTraceEvent.DIAMOND_EXCHANGE.getEventType();
        String str3 = c21177617nP.LJII;
        String str4 = c21177617nP.LJIIIIZZ;
        String strValueOf = String.valueOf(c21177617nP.LJIIIZ);
        String str5 = c21177617nP.LJIIJ;
        Integer num = c21181717o4.LIZIZ;
        String str6 = c21181717o4.LIZJ;
        JSONObject jSONObjectLIZJ = C784530UjI.LIZJ(c21181717o4.LIZ);
        C929660aBt c929660aBtLIZ = C929670aBu.LIZ(eventType, name);
        c929660aBtLIZ.LJ = "webcast_client_exchange";
        c929660aBtLIZ.LJFF = step;
        c929660aBtLIZ.LIZJ = str3;
        c929660aBtLIZ.LJIIIIZZ = str4;
        c929660aBtLIZ.LJI = strValueOf;
        c929660aBtLIZ.LJII = str5;
        c929660aBtLIZ.LJIIIZ = num;
        c929660aBtLIZ.LJIIJ = str6;
        c929660aBtLIZ.LIZLLL = null;
        TraceMonitor.monitorEvent(c929660aBtLIZ.LIZ(), jSONObjectLIZJ);
    }
}
