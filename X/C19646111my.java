package X;

import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.common.utils.GameCPSafeConvertUtils;
import com.bytedance.android.gamecp.hybrid_impl.jsb.GamecpAttributionResultModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11my, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19646111my extends AbstractC1411320mil<C19646211mz, GamecpAttributionResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        String str;
        int iIntValue;
        JSONObject jSONObject;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        String strOptString6;
        String strOptString7;
        String strOptString8;
        String strOptString9;
        int iOptInt;
        String strOptString10;
        int iOptInt2;
        int iOptInt3;
        String strOptString11;
        String strOptString12;
        String strOptString13;
        String strOptString14;
        C19646211mz params = (C19646211mz) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String json = GsonProtectorUtils.toJson(new Gson(), params);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C645650PEa.LIZ("gamecpAttribution", json);
        try {
            Integer numLIZ = params.LIZ();
            if (numLIZ != null && numLIZ.intValue() == 1) {
                str = "livesdk_game_promote_user_btn_show";
            } else {
                str = "livesdk_game_promote_user_btn_click";
            }
            Integer numLIZLLL = GameCPSafeConvertUtils.LIZLLL(params.LJIIIIZZ());
            int iOptInt4 = 0;
            if (numLIZLLL != null) {
                iIntValue = numLIZLLL.intValue();
            } else {
                iIntValue = 0;
            }
            HashMap map = new HashMap();
            String strLIZJ = params.LIZJ();
            String str2 = "";
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            map.put("game_id", strLIZJ);
            String strLIZLLL = params.LIZLLL();
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            map.put("game_name", strLIZLLL);
            String strLJII = params.LJII();
            if (strLJII == null) {
                strLJII = "";
            }
            map.put("content_id", strLJII);
            String strLJFF = params.LJFF();
            if (strLJFF == null) {
                strLJFF = "";
            }
            map.put("promote_id", strLJFF);
            String strLJII2 = params.LJII();
            if (strLJII2 == null) {
                strLJII2 = "";
            }
            map.put("room_id", strLJII2);
            String strLJIIIZ = params.LJIIIZ();
            if (strLJIIIZ == null) {
                strLJIIIZ = "";
            }
            map.put("video_id", strLJIIIZ);
            String strLJ = params.LJ();
            if (strLJ == null) {
                strLJ = "";
            }
            map.put("promote_instance_id", strLJ);
            String strLIZIZ = params.LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            map.put("btn_type", strLIZIZ);
            String strLJI = params.LJI();
            JSONObject jSONObject2 = null;
            if (strLJI != null) {
                try {
                    JSONObject jSONObject3 = new JSONObject(strLJI);
                    Result.m1866constructorimpl(jSONObject3);
                    jSONObject = jSONObject3;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.hyb.js.gam91", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    jSONObject = objCreateFailure;
                }
                if (!Result.m1872isFailureimpl(jSONObject)) {
                    jSONObject2 = jSONObject;
                }
                jSONObject2 = jSONObject2;
            }
            if (jSONObject2 == null || (strOptString = jSONObject2.optString("enter_from")) == null) {
                strOptString = "";
            }
            map.put("enter_from", strOptString);
            if (jSONObject2 == null || (strOptString2 = jSONObject2.optString("enter_method")) == null) {
                strOptString2 = "";
            }
            map.put("enter_method", strOptString2);
            if (jSONObject2 == null || (strOptString3 = jSONObject2.optString("enter_sub_method")) == null) {
                strOptString3 = "";
            }
            map.put("enter_sub_method", strOptString3);
            if (jSONObject2 == null || (strOptString4 = jSONObject2.optString("is_livecell_report")) == null) {
                strOptString4 = "";
            }
            map.put("is_livecell_report", strOptString4);
            if (jSONObject2 == null || (strOptString5 = jSONObject2.optString("enter_from_merge")) == null) {
                strOptString5 = "";
            }
            map.put("enter_from_merge", strOptString5);
            CharSequence charSequence = (CharSequence) map.get("enter_from_merge");
            if (charSequence == null || charSequence.length() == 0) {
                if (jSONObject2 == null || (strOptString6 = jSONObject2.optString("enter_from")) == null) {
                    strOptString6 = "";
                }
                map.put("enter_from_merge", strOptString6);
            }
            if (jSONObject2 == null || (strOptString7 = jSONObject2.optString("ad_plan_id")) == null) {
                strOptString7 = "";
            }
            map.put("ad_plan_id", strOptString7);
            if (jSONObject2 == null || (strOptString8 = jSONObject2.optString("creative_id")) == null) {
                strOptString8 = "";
            }
            map.put("value", strOptString8);
            if (jSONObject2 == null || (strOptString9 = jSONObject2.optString("is_other_channel")) == null) {
                strOptString9 = "";
            }
            map.put("is_other_channel", strOptString9);
            if (jSONObject2 == null) {
                iOptInt = 0;
            } else {
                iOptInt = jSONObject2.optInt("biz_type");
            }
            map.put("biz_type", String.valueOf(iOptInt));
            if (jSONObject2 == null || (strOptString10 = jSONObject2.optString("official_enter_from")) == null) {
                strOptString10 = "";
            }
            map.put("official_enter_from", strOptString10);
            if (jSONObject2 == null) {
                iOptInt2 = 0;
            } else {
                iOptInt2 = jSONObject2.optInt("ad_source_type");
            }
            map.put("ad_source_type", String.valueOf(iOptInt2));
            if (jSONObject2 == null) {
                iOptInt3 = 0;
            } else {
                iOptInt3 = jSONObject2.optInt("stock_type");
            }
            map.put("stock_type", String.valueOf(iOptInt3));
            if (jSONObject2 != null) {
                iOptInt4 = jSONObject2.optInt("original_system_origin");
            }
            map.put("original_system_origin", String.valueOf(iOptInt4));
            String str3 = "0";
            if (jSONObject2 == null || (strOptString11 = jSONObject2.optString("if_dou")) == null) {
                strOptString11 = "0";
            }
            map.put("if_dou", strOptString11);
            if (jSONObject2 != null && (strOptString14 = jSONObject2.optString("is_ads")) != null) {
                str3 = strOptString14;
            }
            map.put("is_ads", str3);
            if (jSONObject2 == null || (strOptString12 = jSONObject2.optString("request_id")) == null) {
                strOptString12 = "";
            }
            map.put("request_id", strOptString12);
            if (jSONObject2 != null && (strOptString13 = jSONObject2.optString("log_extra")) != null) {
                str2 = strOptString13;
            }
            map.put("log_extra", str2);
            IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
            if (iGameCPService != null) {
                iGameCPService.LLLLLLLZIL(iIntValue, str, map, true);
            }
            GamecpAttributionResultModel gamecpAttributionResultModel = new GamecpAttributionResultModel();
            gamecpAttributionResultModel.LIZ(GamecpAttributionResultModel.Code.Success);
            finishWithResult(gamecpAttributionResultModel);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.hyb.js.gam91", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C1EWE.LIZIZ(4, "GameCpAttributionMethod", e.getMessage());
            GamecpAttributionResultModel gamecpAttributionResultModel2 = new GamecpAttributionResultModel();
            gamecpAttributionResultModel2.LIZ(GamecpAttributionResultModel.Code.Failed);
            gamecpAttributionResultModel2.LIZIZ(e.getMessage());
            finishWithResult(gamecpAttributionResultModel2);
        }
    }
}
