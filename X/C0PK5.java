package X;

import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.hybrid_impl.jsb.GamecpDataConnectionResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PK5, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PK5 extends AbstractC667410Pzs<C0PK6, GamecpDataConnectionResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        String string;
        String string2;
        C0PK6 params = (C0PK6) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String json = GsonProtectorUtils.toJson(new Gson(), params);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C645650PEa.LIZ("gamecpDataConnection", json);
        HashMap map = new HashMap();
        String strLJFF = params.LJFF();
        String str = "";
        if (strLJFF == null) {
            strLJFF = "";
        }
        map.put("game_id", strLJFF);
        String strLIZ = params.LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        map.put("action_type", strLIZ);
        Integer numLJI = params.LJI();
        String str2 = "0";
        if (numLJI == null || (string = numLJI.toString()) == null) {
            string = "0";
        }
        map.put("is_ads", string);
        String strLIZIZ = params.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        map.put("host_id", strLIZIZ);
        String strLIZLLL = params.LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        map.put("content_id", strLIZLLL);
        String strLJ = params.LJ();
        if (strLJ == null) {
            strLJ = "";
        }
        map.put(Scene.SCENE_SERVICE, strLJ);
        String strLIZJ = params.LIZJ();
        if (strLIZJ != null) {
            str = strLIZJ;
        }
        map.put("req_id", str);
        Integer numLJII = params.LJII();
        if (numLJII != null && (string2 = numLJII.toString()) != null) {
            str2 = string2;
        }
        map.put("if_promote_icon", str2);
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService != null) {
            iGameCPService.LLLLLILLIL("douyin_game_content_consume_click_monitor", map);
        }
        GamecpDataConnectionResultModel gamecpDataConnectionResultModel = new GamecpDataConnectionResultModel();
        gamecpDataConnectionResultModel.LIZ(GamecpDataConnectionResultModel.Code.Success);
        finishWithResult(gamecpDataConnectionResultModel);
    }
}
