package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.host_api.util.gson.GsonHelper;
import com.bytedance.android.gamecp.hybrid_impl.jsb.GameGetClientSettingResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0PDp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C645540PDp extends AbstractC667240Pzb<C645550PDq, GameGetClientSettingResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext callContext) {
        JsonElement jsonTree;
        C645550PDq c645550PDq = (C645550PDq) obj;
        GameGetClientSettingResultModel gameGetClientSettingResultModel = new GameGetClientSettingResultModel();
        JsonObject jsonObject = new JsonObject();
        if (TextUtils.isEmpty(c645550PDq.LIZ())) {
            gameGetClientSettingResultModel.LIZ(GameGetClientSettingResultModel.Code.Failed);
            finishWithResult(gameGetClientSettingResultModel);
            return;
        }
        String strLIZ = c645550PDq.LIZ();
        Gson gson = GsonHelper.get();
        Gson gson2 = C937190aO2.LIZ;
        Object objLIZLLL = C937180aO1.LIZLLL(strLIZ);
        if (objLIZLLL != null) {
            if (objLIZLLL instanceof JSONObject) {
                jsonTree = GsonProtectorUtils.toJsonTree(gson, GsonProtectorUtils.fromJson(gson, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) objLIZLLL), Object.class));
            } else if (objLIZLLL instanceof JSONArray) {
                jsonTree = GsonProtectorUtils.toJsonTree(gson, GsonProtectorUtils.fromJson(gson, ((JSONArray) objLIZLLL).toString(), new TypeToken<List<Object>>() { // from class: X.0896
                }.getType()));
            } else if (objLIZLLL instanceof Boolean) {
                if (((Boolean) objLIZLLL).booleanValue()) {
                    jsonTree = GsonProtectorUtils.toJsonTree(gson, 1);
                } else {
                    jsonTree = GsonProtectorUtils.toJsonTree(gson, 0);
                }
            } else {
                jsonTree = GsonProtectorUtils.toJsonTree(gson, objLIZLLL);
            }
            jsonObject.add(strLIZ, jsonTree);
        }
        gameGetClientSettingResultModel.LIZIZ(jsonObject);
        gameGetClientSettingResultModel.LIZ(GameGetClientSettingResultModel.Code.Success);
        finishWithResult(gameGetClientSettingResultModel);
    }
}
