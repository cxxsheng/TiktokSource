package X;

import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.hybrid_impl.jsb.GameUnSubscribeResourceDownloadResultModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PEd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C645680PEd extends AbstractC667390Pzq<C645690PEe, GameUnSubscribeResourceDownloadResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        String string;
        C645690PEe params = (C645690PEe) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        JsonObject jsonObjectLIZ = params.LIZ();
        try {
            JsonObject jsonObjectLIZ2 = params.LIZ();
            if (jsonObjectLIZ2 != null) {
                string = jsonObjectLIZ2.toString();
            } else {
                string = null;
            }
            C1EWE.LIZIZ(4, "RESOURCE_DOWNLOAD_UNREGISTER", String.valueOf(string));
        } catch (AssertionError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.hyb.js.uns5", "inv1", "java/lang/AssertionError", ProfileManager.VERSION);
            C1EWE.LIZIZ(4, "RESOURCE_DOWNLOAD_UNREGISTER", String.valueOf(e.getMessage()));
        }
        if (jsonObjectLIZ == null) {
            GameUnSubscribeResourceDownloadResultModel gameUnSubscribeResourceDownloadResultModel = new GameUnSubscribeResourceDownloadResultModel();
            gameUnSubscribeResourceDownloadResultModel.LIZ(GameUnSubscribeResourceDownloadResultModel.Code.Failed);
            finishWithResult(gameUnSubscribeResourceDownloadResultModel);
            return;
        }
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService != null) {
            context.getContext();
            iGameCPService.d0(jsonObjectLIZ);
        }
        GameUnSubscribeResourceDownloadResultModel gameUnSubscribeResourceDownloadResultModel2 = new GameUnSubscribeResourceDownloadResultModel();
        gameUnSubscribeResourceDownloadResultModel2.LIZ(GameUnSubscribeResourceDownloadResultModel.Code.Success);
        finishWithResult(gameUnSubscribeResourceDownloadResultModel2);
    }
}
