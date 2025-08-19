package X;

import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.recharge.model.ExchangeInfo;
import com.bytedance.android.live.recharge.platform.service.IExchangeService;
import com.bytedance.android.live.utility.ServiceManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.17ln, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21167617ln {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZLLL() {
        ExchangeInfo exchangeInfo = ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().getExchangeInfo();
        if (C17OA.LIZ() != 0 && !exchangeInfo.getHideCombineExchange()) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        if (C1645460soP.LIZ() != 0 || C1645460soP.LIZIZ() != 0 || C1645460soP.LIZJ() != 0 || C21146617iP.LIZ() == 1 || C21146617iP.LIZ() == 2) {
            return true;
        }
        return false;
    }

    public static IExchangeService.ExchangeApiType LIZIZ(AbstractC21156117jw deal) {
        Intrinsics.checkNotNullParameter(deal, "deal");
        if (C1641000shD.LIZJ()) {
            return IExchangeService.ExchangeApiType.HUOSHAN_FLAME;
        }
        if (!((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().getExchangeInfo().getHideCombineExchange() && C17OA.LIZ() != 0 && (C21175917n8.LIZ(deal) != 0 || C21175917n8.LIZIZ(deal) != 0)) {
            return IExchangeService.ExchangeApiType.GOLD_BALANCE;
        }
        return IExchangeService.ExchangeApiType.CASH;
    }

    public static JSONObject LIZ(int i, int i2) throws JSONException {
        if (i > 0 && i2 > 0) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("income", i);
            jSONObject.put("gold", i2);
            return jSONObject;
        }
        if (i > 0) {
            JSONObject jSONObjectPut = new JSONObject().put("income", i);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            return jSONObjectPut;
        }
        if (i2 > 0) {
            JSONObject jSONObjectPut2 = new JSONObject().put("gold", i2);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
            return jSONObjectPut2;
        }
        return new JSONObject();
    }
}
