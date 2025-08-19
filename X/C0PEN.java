package X;

import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.hybrid_impl.jsb.CancelGamePromoteDownloadResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PEN, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PEN extends AbstractC667170PzU<C0PEO, CancelGamePromoteDownloadResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C0PEO params = (C0PEO) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String json = GsonProtectorUtils.toJson(new Gson(), params);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C645650PEa.LIZ("cancelGamePromoteDownload", json);
        JsonObject jsonObjectLIZ = params.LIZ();
        if (jsonObjectLIZ == null) {
            CancelGamePromoteDownloadResultModel cancelGamePromoteDownloadResultModel = new CancelGamePromoteDownloadResultModel();
            cancelGamePromoteDownloadResultModel.LIZ(CancelGamePromoteDownloadResultModel.Code.Failed);
            finishWithResult(cancelGamePromoteDownloadResultModel);
        } else {
            IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
            if (iGameCPService != null) {
                iGameCPService.LLLZL(context.getContext(), jsonObjectLIZ);
            }
            CancelGamePromoteDownloadResultModel cancelGamePromoteDownloadResultModel2 = new CancelGamePromoteDownloadResultModel();
            cancelGamePromoteDownloadResultModel2.LIZ(CancelGamePromoteDownloadResultModel.Code.Success);
            finishWithResult(cancelGamePromoteDownloadResultModel2);
        }
    }
}
