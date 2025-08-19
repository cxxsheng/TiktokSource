package X;

import com.bytedance.android.live.browser.jsbridge.base.LiveDestroyQuestionContainerResultModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.IAnswerQuestionService;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PDY, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PDY extends C0Q07<JsonObject, LiveDestroyQuestionContainerResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        IAnswerQuestionService iAnswerQuestionService = (IAnswerQuestionService) ServiceManager.getService(IAnswerQuestionService.class);
        if (iAnswerQuestionService != null && iAnswerQuestionService.dismissAnswerQuestionContainer()) {
            LiveDestroyQuestionContainerResultModel liveDestroyQuestionContainerResultModel = new LiveDestroyQuestionContainerResultModel();
            liveDestroyQuestionContainerResultModel.LIZ(LiveDestroyQuestionContainerResultModel.Code.Success);
            finishWithResult(liveDestroyQuestionContainerResultModel);
        } else {
            LiveDestroyQuestionContainerResultModel liveDestroyQuestionContainerResultModel2 = new LiveDestroyQuestionContainerResultModel();
            liveDestroyQuestionContainerResultModel2.LIZ(LiveDestroyQuestionContainerResultModel.Code.Failed);
            finishWithResult(liveDestroyQuestionContainerResultModel2);
        }
    }
}
