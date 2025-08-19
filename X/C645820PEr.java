package X;

import com.bytedance.android.gamecp.base.core.service.IDownloadOuterService;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.hybrid_impl.jsb.PerformGamePromoteDownloadActionResultModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PEr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C645820PEr extends AbstractC667380Pzp<C645830PEs, PerformGamePromoteDownloadActionResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        IDownloadOuterService iDownloadOuterServiceP;
        String string;
        C645830PEs params = (C645830PEs) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String json = GsonProtectorUtils.toJson(new Gson(), params);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C645650PEa.LIZ("performGamePromoteDownloadAction", json);
        JsonObject jsonObjectLIZ = params.LIZ();
        try {
            JsonObject jsonObjectLIZ2 = params.LIZ();
            if (jsonObjectLIZ2 != null) {
                string = jsonObjectLIZ2.toString();
            } else {
                string = null;
            }
            C1EWE.LIZIZ(4, "GamePromoteDownload", String.valueOf(string));
        } catch (AssertionError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.hyb.js.per55", "inv1", "java/lang/AssertionError", ProfileManager.VERSION);
            C1EWE.LIZIZ(4, "GamePromoteDownload", String.valueOf(e.getMessage()));
        }
        if (jsonObjectLIZ == null) {
            PerformGamePromoteDownloadActionResultModel performGamePromoteDownloadActionResultModel = new PerformGamePromoteDownloadActionResultModel();
            performGamePromoteDownloadActionResultModel.LIZ(PerformGamePromoteDownloadActionResultModel.Code.Failed);
            finishWithResult(performGamePromoteDownloadActionResultModel);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(jsonObjectLIZ);
            sb.append(" failed");
            C1EWE.LIZIZ(4, "GamePromoteDownload", StringBuilderCache.release(sb));
            return;
        }
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService != null && (iDownloadOuterServiceP = iGameCPService.p()) != null) {
            IDownloadOuterService.DefaultImpls.downloadGameAction$default(iDownloadOuterServiceP, context.getContext(), jsonObjectLIZ, null, 4, null);
        }
        PerformGamePromoteDownloadActionResultModel performGamePromoteDownloadActionResultModel2 = new PerformGamePromoteDownloadActionResultModel();
        performGamePromoteDownloadActionResultModel2.LIZ(PerformGamePromoteDownloadActionResultModel.Code.Success);
        finishWithResult(performGamePromoteDownloadActionResultModel2);
    }
}
