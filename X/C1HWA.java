package X;

import android.text.TextUtils;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.depend.IGameJSBCallerListener;
import com.bytedance.android.gamecp.hybrid_impl.jsb.ShowTencentBindPageResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1HWA, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HWA extends AbstractC1411350mio<C19P5, ShowTencentBindPageResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C19P5 params = (C19P5) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String json = GsonProtectorUtils.toJson(new Gson(), params);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C645650PEa.LIZ("showTencentBindPage", json);
        if (!TextUtils.isEmpty(params.LIZ()) && params.LIZJ() != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("platform", params.LIZJ());
            linkedHashMap.put("mini_id", params.LIZ());
            linkedHashMap.put("mini_path", params.LIZIZ());
            linkedHashMap.put("web_url", params.LJ());
            linkedHashMap.put("track_params", params.LIZLLL());
            IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
            if (iGameCPService == null) {
                ShowTencentBindPageResultModel showTencentBindPageResultModel = new ShowTencentBindPageResultModel();
                showTencentBindPageResultModel.LIZ(ShowTencentBindPageResultModel.Code.Failed);
                showTencentBindPageResultModel.LIZJ("service 未注入成功");
                C1HWC c1hwc = new C1HWC();
                c1hwc.LIZ(Boolean.FALSE);
                showTencentBindPageResultModel.LIZIZ(c1hwc);
                finishWithResult(showTencentBindPageResultModel);
                return;
            }
            iGameCPService.showTencentBindPage(context.getContext(), linkedHashMap, new IGameJSBCallerListener() { // from class: X.1HWB
                @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameJSBCallerListener
                public final void onError(String str) {
                    C1HWA c1hwa = this.LIZ;
                    ShowTencentBindPageResultModel showTencentBindPageResultModel2 = new ShowTencentBindPageResultModel();
                    showTencentBindPageResultModel2.LIZ(ShowTencentBindPageResultModel.Code.Failed);
                    if (str == null) {
                        str = "unknown";
                    }
                    showTencentBindPageResultModel2.LIZJ(str);
                    C1HWC c1hwc2 = new C1HWC();
                    c1hwc2.LIZ(Boolean.FALSE);
                    showTencentBindPageResultModel2.LIZIZ(c1hwc2);
                    c1hwa.finishWithResult(showTencentBindPageResultModel2);
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameJSBCallerListener
                public final void onSuccess(JSONObject jSONObject) {
                    C1HWA c1hwa = this.LIZ;
                    ShowTencentBindPageResultModel showTencentBindPageResultModel2 = new ShowTencentBindPageResultModel();
                    showTencentBindPageResultModel2.LIZ(ShowTencentBindPageResultModel.Code.Success);
                    C1HWC c1hwc2 = new C1HWC();
                    boolean z = false;
                    if (jSONObject != null && !jSONObject.optBoolean("isSuccess")) {
                        z = true;
                    }
                    c1hwc2.LIZ(Boolean.valueOf(!z));
                    showTencentBindPageResultModel2.LIZIZ(c1hwc2);
                    c1hwa.finishWithResult(showTencentBindPageResultModel2);
                }
            });
            return;
        }
        ShowTencentBindPageResultModel showTencentBindPageResultModel2 = new ShowTencentBindPageResultModel();
        showTencentBindPageResultModel2.LIZ(ShowTencentBindPageResultModel.Code.Failed);
        showTencentBindPageResultModel2.LIZJ("参数不合法: 请检查 miniId、platform");
        C1HWC c1hwc2 = new C1HWC();
        c1hwc2.LIZ(Boolean.FALSE);
        showTencentBindPageResultModel2.LIZIZ(c1hwc2);
        finishWithResult(showTencentBindPageResultModel2);
    }
}
