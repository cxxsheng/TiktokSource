package X;

import com.bytedance.android.live.browser.jsbridge.base.HideLoadingResultModel;
import com.bytedance.android.livesdk.widget.LiveLoadingDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bsu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C306370Bsu extends AbstractC306380Bsv<JsonObject, HideLoadingResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        Unit unit;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            LiveLoadingDialog liveLoadingDialog = C306390Bsw.LIZ;
            if (liveLoadingDialog != null) {
                liveLoadingDialog.dismiss();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.j.ut.loa11", "hiloa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C306390Bsw.LIZ = null;
        HideLoadingResultModel hideLoadingResultModel = new HideLoadingResultModel();
        hideLoadingResultModel.LIZ(HideLoadingResultModel.Code.Success);
        hideLoadingResultModel.LIZIZ("SUCCESS");
        finishWithResult(hideLoadingResultModel);
    }
}
