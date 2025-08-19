package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.hybrid_impl.jsb.GamePromoteAutoDownloadResultModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0PFM, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PFM extends AbstractC667330Pzk<C0PFN, GamePromoteAutoDownloadResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) throws JSONException, NumberFormatException {
        int iIntValue;
        int iIntValue2;
        long j;
        C0PFN params = (C0PFN) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String json = GsonProtectorUtils.toJson(new Gson(), params);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C645650PEa.LIZ("gamePromoteAutoDownload", json);
        try {
            String strLIZJ = params.LIZJ();
            String str = "";
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            if (strLIZJ.length() == 0) {
                GamePromoteAutoDownloadResultModel gamePromoteAutoDownloadResultModel = new GamePromoteAutoDownloadResultModel();
                gamePromoteAutoDownloadResultModel.LIZ(GamePromoteAutoDownloadResultModel.Code.Failed);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("error_reason", "game id is null");
                gamePromoteAutoDownloadResultModel.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                finishWithResult(gamePromoteAutoDownloadResultModel);
                return;
            }
            String strLIZLLL = params.LIZLLL();
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            Integer numLJIIIIZZ = params.LJIIIIZZ();
            if (numLJIIIIZZ != null) {
                iIntValue = numLJIIIIZZ.intValue();
            } else {
                iIntValue = 0;
            }
            long j2 = iIntValue;
            String strLJFF = params.LJFF();
            if (strLJFF != null) {
                str = strLJFF;
            }
            String strLIZIZ = params.LIZIZ();
            if (strLIZIZ != null && strLIZIZ.length() > 0) {
                String strLIZIZ2 = params.LIZIZ();
                if (strLIZIZ2 != null) {
                    j = Long.parseLong(strLIZIZ2);
                } else {
                    j = 0;
                }
            } else {
                Integer numLIZ = params.LIZ();
                if (numLIZ != null) {
                    iIntValue2 = numLIZ.intValue();
                } else {
                    iIntValue2 = 0;
                }
                j = iIntValue2;
            }
            Integer numLJI = params.LJI();
            String strLJII = params.LJII();
            List<String> listLJ = params.LJ();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("game_id", strLIZJ);
            jSONObject2.put("game_name", strLIZLLL);
            jSONObject2.put(Scene.SCENE_SERVICE, j2);
            jSONObject2.put("promoter_id", str);
            jSONObject2.put("content_id", j);
            jSONObject2.put("reserve_type", numLJI);
            jSONObject2.put("reserve_version_num", strLJII);
            if (listLJ != null && !listLJ.isEmpty()) {
                jSONObject2.put("game_package_name", listLJ.get(0));
            }
            IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
            if (iGameCPService != null) {
                Context context2 = context.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                iGameCPService.a0(context2, jSONObject2, new InterfaceC19548511Tk() { // from class: X.0PFK
                    @Override // X.InterfaceC19548511Tk
                    public final void onSuccess() {
                        C0PFM c0pfm = this.LIZ;
                        GamePromoteAutoDownloadResultModel gamePromoteAutoDownloadResultModel2 = new GamePromoteAutoDownloadResultModel();
                        gamePromoteAutoDownloadResultModel2.LIZ(GamePromoteAutoDownloadResultModel.Code.Success);
                        c0pfm.finishWithResult(gamePromoteAutoDownloadResultModel2);
                    }

                    @Override // X.InterfaceC19548511Tk
                    public final void onFail(String errorInfo) {
                        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
                        C0PFM c0pfm = this.LIZ;
                        GamePromoteAutoDownloadResultModel gamePromoteAutoDownloadResultModel2 = new GamePromoteAutoDownloadResultModel();
                        gamePromoteAutoDownloadResultModel2.LIZ(GamePromoteAutoDownloadResultModel.Code.Failed);
                        gamePromoteAutoDownloadResultModel2.LIZIZ(errorInfo);
                        c0pfm.finishWithResult(gamePromoteAutoDownloadResultModel2);
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.hyb.js.gam106", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            GamePromoteAutoDownloadResultModel gamePromoteAutoDownloadResultModel2 = new GamePromoteAutoDownloadResultModel();
            gamePromoteAutoDownloadResultModel2.LIZ(GamePromoteAutoDownloadResultModel.Code.Failed);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("error_reason", "client crash");
            gamePromoteAutoDownloadResultModel2.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
            finishWithResult(gamePromoteAutoDownloadResultModel2);
        }
    }
}
