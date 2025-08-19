package X;

import com.bytedance.android.live.browser.jsbridge.base.LiveCreateQuestionContainerResultModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.IAnswerQuestionService;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PDZ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PDZ extends C0Q06<C645390PDa, LiveCreateQuestionContainerResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C645390PDa params = (C645390PDa) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZIZ = params.LIZIZ();
        JsonObject jsonObjectLIZ = params.LIZ();
        if (strLIZIZ != null && jsonObjectLIZ != null) {
            IAnswerQuestionService iAnswerQuestionService = (IAnswerQuestionService) ServiceManager.getService(IAnswerQuestionService.class);
            if (iAnswerQuestionService != null && iAnswerQuestionService.showAnswerQuestionContainer(strLIZIZ, jsonObjectLIZ)) {
                LiveCreateQuestionContainerResultModel liveCreateQuestionContainerResultModel = new LiveCreateQuestionContainerResultModel();
                liveCreateQuestionContainerResultModel.LIZ(LiveCreateQuestionContainerResultModel.Code.Success);
                finishWithResult(liveCreateQuestionContainerResultModel);
            } else {
                LiveCreateQuestionContainerResultModel liveCreateQuestionContainerResultModel2 = new LiveCreateQuestionContainerResultModel();
                liveCreateQuestionContainerResultModel2.LIZ(LiveCreateQuestionContainerResultModel.Code.Failed);
                finishWithResult(liveCreateQuestionContainerResultModel2);
            }
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        LiveCreateQuestionContainerResultModel liveCreateQuestionContainerResultModel3 = new LiveCreateQuestionContainerResultModel();
        liveCreateQuestionContainerResultModel3.LIZ(LiveCreateQuestionContainerResultModel.Code.Failed);
        finishWithResult(liveCreateQuestionContainerResultModel3);
    }
}
