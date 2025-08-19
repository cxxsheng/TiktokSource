package X;

import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12ZQ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12ZQ extends AbstractC1410650mhg<C12ZS, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) throws JSONException {
        String strLIZ;
        String strLJ;
        String strLIZIZ;
        String strLIZJ;
        long jLongValue;
        String strLJ2;
        Long longOrNull;
        C12ZS params = (C12ZS) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String json = GsonProtectorUtils.toJson(new Gson(), params);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C645650PEa.LIZ("gamePromoteSendAdEvent", json);
        String strLIZIZ2 = params.LIZIZ();
        String str = "";
        if (strLIZIZ2 == null) {
            strLIZIZ2 = "";
        }
        String strLIZJ2 = params.LIZJ();
        if (strLIZJ2 != null) {
            str = strLIZJ2;
        }
        C12ZR c12zrLIZ = params.LIZ();
        JSONObject jSONObject = new JSONObject();
        Integer numLIZLLL = null;
        if (c12zrLIZ != null) {
            strLIZ = c12zrLIZ.LIZ();
        } else {
            strLIZ = null;
        }
        jSONObject.put("anchor_id", strLIZ);
        if (c12zrLIZ != null) {
            strLJ = c12zrLIZ.LJ();
        } else {
            strLJ = null;
        }
        jSONObject.put("room_id", strLJ);
        if (c12zrLIZ != null) {
            strLIZIZ = c12zrLIZ.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        jSONObject.put("game_id", strLIZIZ);
        if (c12zrLIZ != null) {
            strLIZJ = c12zrLIZ.LIZJ();
        } else {
            strLIZJ = null;
        }
        jSONObject.put("game_name", strLIZJ);
        if (c12zrLIZ != null) {
            numLIZLLL = c12zrLIZ.LIZLLL();
        }
        jSONObject.put("game_status", numLIZLLL);
        if (c12zrLIZ != null && (strLJ2 = c12zrLIZ.LJ()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLJ2)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService != null) {
            iGameCPService.LLZL(jLongValue, strLIZIZ2, str, jSONObject);
        }
    }
}
