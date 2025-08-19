package X;

import com.bytedance.android.ug.legacy.jsb.IsInterceptMallBackClickResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PF6, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PF6 extends C0Q0W<C1752806mx, IsInterceptMallBackClickResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0PF7] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        IsInterceptMallBackClickResultModel.Code code = IsInterceptMallBackClickResultModel.Code.Success;
        IsInterceptMallBackClickResultModel isInterceptMallBackClickResultModel = new IsInterceptMallBackClickResultModel();
        isInterceptMallBackClickResultModel.LIZ(code);
        ?? r1 = new Object() { // from class: X.0PF7

            @SerializedName("isIntercept")
            public Boolean LIZ;

            public final void LIZ(Boolean bool) {
                this.LIZ = bool;
            }
        };
        r1.LIZ(Boolean.FALSE);
        isInterceptMallBackClickResultModel.LIZIZ(r1);
        finishWithResult(isInterceptMallBackClickResultModel);
    }
}
