package X;

import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.hybrid_impl.jsb.GamePerformGameResourceDownloadActionResultModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PJe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C646990PJe extends AbstractC667310Pzi<C0PHX, GamePerformGameResourceDownloadActionResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        String string;
        C0PHX params = (C0PHX) obj;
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
            C1EWE.LIZIZ(4, "RESOURCE_DOWNLOAD_ACTION", String.valueOf(string));
        } catch (AssertionError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.hyb.js.per49", "inv1", "java/lang/AssertionError", ProfileManager.VERSION);
            C1EWE.LIZIZ(4, "RESOURCE_DOWNLOAD_ACTION", String.valueOf(e.getMessage()));
        }
        if (jsonObjectLIZ == null) {
            GamePerformGameResourceDownloadActionResultModel gamePerformGameResourceDownloadActionResultModel = new GamePerformGameResourceDownloadActionResultModel();
            gamePerformGameResourceDownloadActionResultModel.LIZ(GamePerformGameResourceDownloadActionResultModel.Code.Failed);
            C647010PJg c647010PJg = new C647010PJg();
            c647010PJg.LIZ(-1);
            c647010PJg.LIZIZ("invalid arguments ");
            gamePerformGameResourceDownloadActionResultModel.LIZIZ(c647010PJg);
            finishWithResult(gamePerformGameResourceDownloadActionResultModel);
            return;
        }
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService != null) {
            iGameCPService.X(context.getContext(), jsonObjectLIZ, new C647000PJf(this));
            return;
        }
        C1EWE.LIZIZ(4, "RESOURCE_DOWNLOAD_ACTION", "performGameResourceDownloadAction service not find.");
        GamePerformGameResourceDownloadActionResultModel gamePerformGameResourceDownloadActionResultModel2 = new GamePerformGameResourceDownloadActionResultModel();
        gamePerformGameResourceDownloadActionResultModel2.LIZ(GamePerformGameResourceDownloadActionResultModel.Code.Failed);
        C647010PJg c647010PJg2 = new C647010PJg();
        c647010PJg2.LIZ(10003);
        gamePerformGameResourceDownloadActionResultModel2.LIZIZ(c647010PJg2);
        finishWithResult(gamePerformGameResourceDownloadActionResultModel2);
    }
}
