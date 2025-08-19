package X;

import com.bytedance.android.gamecp.hybrid_impl.jsb.GetGameCPReceivedGiftResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PJK, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PJK extends AbstractC667190PzW<C0PJL, GetGameCPReceivedGiftResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C0PJL params = (C0PJL) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String json = GsonProtectorUtils.toJson(new Gson(), params);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C645650PEa.LIZ("getGameCPReceivedGift", json);
        if (params.LIZ() == null) {
            GetGameCPReceivedGiftResultModel getGameCPReceivedGiftResultModel = new GetGameCPReceivedGiftResultModel();
            getGameCPReceivedGiftResultModel.LIZ(GetGameCPReceivedGiftResultModel.Code.Failed);
            getGameCPReceivedGiftResultModel.LIZIZ();
            getGameCPReceivedGiftResultModel.LIZJ("params error");
            finishWithResult(getGameCPReceivedGiftResultModel);
            return;
        }
        GetGameCPReceivedGiftResultModel getGameCPReceivedGiftResultModel2 = new GetGameCPReceivedGiftResultModel();
        getGameCPReceivedGiftResultModel2.LIZ(GetGameCPReceivedGiftResultModel.Code.Success);
        getGameCPReceivedGiftResultModel2.LIZIZ();
        getGameCPReceivedGiftResultModel2.LIZJ("giftId null");
        finishWithResult(getGameCPReceivedGiftResultModel2);
    }
}
