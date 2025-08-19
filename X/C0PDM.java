package X;

import com.bytedance.android.live.browser.jsbridge.base.GetLiveFoldStateResultModel;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PDM, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PDM extends C0Q08<JsonObject, GetLiveFoldStateResultModel> {
    public C0PDM() {
        new GetLiveFoldStateResultModel();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0PDN] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0PDN] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        GetLiveFoldStateResultModel getLiveFoldStateResultModel = new GetLiveFoldStateResultModel();
        try {
            getLiveFoldStateResultModel.LIZ(GetLiveFoldStateResultModel.Code.Success);
            ?? r1 = new Object() { // from class: X.0PDN

                @SerializedName("foldState")
                public Number LIZ;

                public final void LIZ(Number number) {
                    this.LIZ = number;
                }
            };
            r1.LIZ(Integer.valueOf(FoldScreenUtils.LIZ()));
            getLiveFoldStateResultModel.LIZIZ(r1);
            Result.m1866constructorimpl(getLiveFoldStateResultModel);
            objCreateFailure = getLiveFoldStateResultModel;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.j.new.get49", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            getLiveFoldStateResultModel.LIZ(GetLiveFoldStateResultModel.Code.Failed);
            ?? r12 = new Object() { // from class: X.0PDN

                @SerializedName("foldState")
                public Number LIZ;

                public final void LIZ(Number number) {
                    this.LIZ = number;
                }
            };
            r12.LIZ(-2);
            getLiveFoldStateResultModel.LIZIZ(r12);
        }
        finishWithResult(getLiveFoldStateResultModel);
    }
}
