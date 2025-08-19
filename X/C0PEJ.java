package X;

import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.hybrid_impl.jsb.UnRegisterGamePromoteDownloadResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PEJ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PEJ extends AbstractC667460Pzx<C0PEK, UnRegisterGamePromoteDownloadResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C0PEK params = (C0PEK) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String json = GsonProtectorUtils.toJson(new Gson(), params);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C645650PEa.LIZ("unRegisterGamePromoteDownload", json);
        JsonObject jsonObjectLIZ = params.LIZ();
        if (jsonObjectLIZ == null) {
            UnRegisterGamePromoteDownloadResultModel unRegisterGamePromoteDownloadResultModel = new UnRegisterGamePromoteDownloadResultModel();
            unRegisterGamePromoteDownloadResultModel.LIZ(UnRegisterGamePromoteDownloadResultModel.Code.Failed);
            finishWithResult(unRegisterGamePromoteDownloadResultModel);
        } else {
            IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
            if (iGameCPService != null) {
                iGameCPService.LLLLZLLIL(context.getContext(), jsonObjectLIZ);
            }
            UnRegisterGamePromoteDownloadResultModel unRegisterGamePromoteDownloadResultModel2 = new UnRegisterGamePromoteDownloadResultModel();
            unRegisterGamePromoteDownloadResultModel2.LIZ(UnRegisterGamePromoteDownloadResultModel.Code.Success);
            finishWithResult(unRegisterGamePromoteDownloadResultModel2);
        }
    }
}
