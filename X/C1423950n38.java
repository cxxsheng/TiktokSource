package X;

import O.O;
import com.bytedance.android.live.ai.api.IAiService;
import com.bytedance.android.live.browser.jsbridge.base.LiveRunAiServiceResultModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.business.IMiddlewareHostGameCP;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0n38, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1423950n38 extends AbstractC1411720mjP<C1423000n1b, LiveRunAiServiceResultModel> {
    public final String a = "LAI-LiveRunAiServiceMethod";

    public final JsonArray LJIIIZ(JSONArray jSONArray) throws JSONException {
        String name;
        JsonArray jsonArray = new JsonArray();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            try {
                Object obj = jSONArray.get(i);
                if (obj instanceof JSONObject) {
                    jsonArray.add(LJIIJ((JSONObject) obj));
                } else if (obj instanceof JSONArray) {
                    jsonArray.add(LJIIIZ((JSONArray) obj));
                } else if (obj instanceof Boolean) {
                    jsonArray.add(new JsonPrimitive((Boolean) obj));
                } else if (obj instanceof Number) {
                    jsonArray.add(new JsonPrimitive((Number) obj));
                } else if (obj instanceof String) {
                    jsonArray.add(new JsonPrimitive((String) obj));
                } else {
                    String str = this.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append("Skipped array element at index ");
                    sb.append(i);
                    sb.append(": Unsupported type ");
                    if (obj == null) {
                        name = null;
                    } else {
                        name = obj.getClass().getName();
                    }
                    sb.append(name);
                    Logger.e(str, sb.toString());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.j.met1.LiveRunAiServiceMethod", "toGsonJsonArraySafely", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return jsonArray;
    }

    public final JsonObject LJIIJ(JSONObject jSONObject) throws JSONException {
        String name;
        JsonObject jsonObject = new JsonObject();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                Object obj = jSONObject.get(next);
                if (obj instanceof JSONObject) {
                    jsonObject.add(next, LJIIJ((JSONObject) obj));
                } else if (obj instanceof JSONArray) {
                    jsonObject.add(next, LJIIIZ((JSONArray) obj));
                } else if (obj instanceof Boolean) {
                    jsonObject.addProperty(next, (Boolean) obj);
                } else if (obj instanceof Number) {
                    jsonObject.addProperty(next, (Number) obj);
                } else if (obj instanceof String) {
                    jsonObject.addProperty(next, (String) obj);
                } else {
                    String str = this.a;
                    new StringBuilder();
                    if (obj != null) {
                        name = obj.getClass().getName();
                    } else {
                        name = null;
                    }
                    Logger.e(str, O.C("Skipped key '", next, "': Unsupported type ", name));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.j.met1.LiveRunAiServiceMethod", "toGsonJsonObjectSafely", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return jsonObject;
    }

    public static void LJIIIIZZ(String str, String str2) {
        IGameCpLiveService gameCpLiveService;
        IMiddlewareHostGameCP iMiddlewareHostGameCP = (IMiddlewareHostGameCP) ServiceManager.getService(IHostGameCP.class);
        if (iMiddlewareHostGameCP != null && (gameCpLiveService = iMiddlewareHostGameCP.getGameCpLiveService()) != null) {
            HashMap<String, String> map = new HashMap<>();
            map.put("status", str);
            map.put("from", "jsb");
            if (LoaderUtil.INSTANCE.isNotNullOrEmpty(str2)) {
                Intrinsics.checkNotNull(str2);
                map.put(MiPushCommandMessage.KEY_REASON, str2);
            }
            gameCpLiveService.reportCardDynamicEvent(map);
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C1423000n1b params = (C1423000n1b) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        final LiveRunAiServiceResultModel liveRunAiServiceResultModel = new LiveRunAiServiceResultModel();
        JSONObject jSONObjectLIZ = null;
        LJIIIIZZ("ai invoke", null);
        Integer numLIZ = params.LIZ();
        if (numLIZ != null) {
            numLIZ.intValue();
            IAiService iAiService = (IAiService) ServiceManager.getService(IAiService.class);
            if (iAiService != null) {
                Integer numLIZ2 = params.LIZ();
                Intrinsics.checkNotNull(numLIZ2);
                int iIntValue = numLIZ2.intValue();
                JsonObject jsonObjectLIZIZ = params.LIZIZ();
                if (jsonObjectLIZIZ != null) {
                    jSONObjectLIZ = C916080Zpz.LIZ(jsonObjectLIZIZ);
                }
                iAiService.handleAction(iIntValue, jSONObjectLIZ, new InterfaceC910970Zhk() { // from class: X.0n39
                    @Override // X.InterfaceC910970Zhk
                    public final void LIZ(JSONObject jSONObject) throws JSONException {
                        JsonObject jsonObjectLJIIJ;
                        Integer numValueOf;
                        String strOptString;
                        JSONObject jSONObjectOptJSONObject;
                        this.LIZ.getClass();
                        String strOptString2 = null;
                        C1423950n38.LJIIIIZZ("ai result", null);
                        liveRunAiServiceResultModel.LIZIZ(LiveRunAiServiceResultModel.Code.Success);
                        LiveRunAiServiceResultModel liveRunAiServiceResultModel2 = liveRunAiServiceResultModel;
                        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("result")) != null) {
                            jsonObjectLJIIJ = this.LIZ.LJIIJ(jSONObjectOptJSONObject);
                        } else {
                            jsonObjectLJIIJ = null;
                        }
                        liveRunAiServiceResultModel2.LIZLLL(jsonObjectLJIIJ);
                        LiveRunAiServiceResultModel liveRunAiServiceResultModel3 = liveRunAiServiceResultModel;
                        if (jSONObject != null) {
                            numValueOf = Integer.valueOf(jSONObject.optInt("result_code"));
                        } else {
                            numValueOf = null;
                        }
                        liveRunAiServiceResultModel3.LJ(numValueOf);
                        if (Intrinsics.areEqual((Object) liveRunAiServiceResultModel.LIZ(), (Object) 0)) {
                            this.LIZ.getClass();
                            C1423950n38.LJIIIIZZ("ai success", null);
                        } else {
                            C1423950n38 c1423950n38 = this.LIZ;
                            if (jSONObject == null || (strOptString = jSONObject.optString("error_msg")) == null) {
                                strOptString = "";
                            }
                            c1423950n38.getClass();
                            C1423950n38.LJIIIIZZ("ai fail", strOptString);
                        }
                        LiveRunAiServiceResultModel liveRunAiServiceResultModel4 = liveRunAiServiceResultModel;
                        if (jSONObject != null) {
                            strOptString2 = jSONObject.optString("error_msg");
                        }
                        liveRunAiServiceResultModel4.LIZJ(strOptString2);
                        this.LIZ.finishWithResult(liveRunAiServiceResultModel);
                    }
                });
                return;
            }
            return;
        }
        liveRunAiServiceResultModel.LIZIZ(LiveRunAiServiceResultModel.Code.Failed);
        finishWithResult(liveRunAiServiceResultModel);
    }
}
