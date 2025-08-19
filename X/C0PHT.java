package X;

import com.bytedance.android.live.browser.jsbridge.base.LiveUpdateViewInLiveBgResultModel;
import com.bytedance.android.live.browser.jsbridge.base.UpdateLinkmicStatusResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PHT, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PHT extends C0Q0A<C0PHU, LiveUpdateViewInLiveBgResultModel> {
    public final boolean a;
    public final InterfaceC314510CEk b;

    public C0PHT() {
        this(false, null);
    }

    public C0PHT(boolean z, InterfaceC314510CEk interfaceC314510CEk) {
        this.a = z;
        this.b = interfaceC314510CEk;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        InterfaceC314510CEk interfaceC314510CEk;
        C0PHU params = (C0PHU) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZIZ = params.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        JsonObject jsonObjectLIZ = params.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateViewInLiveBgEvent: type=");
        sb.append(strLIZIZ);
        sb.append(", data=");
        sb.append(jsonObjectLIZ);
        sb.append(", isFeed=");
        sb.append(this.a);
        ALogger.i("MultiLinkUpdateViewInLiveBgMethod", StringBuilderCache.release(sb));
        C0C3W c0c3w = new C0C3W() { // from class: X.0PDm
            @Override // X.C0C3W
            public final void LIZ(UpdateLinkmicStatusResultModel.Code errCode, String errMsg, JsonObject jsonObject) {
                LiveUpdateViewInLiveBgResultModel.Code code;
                Intrinsics.checkNotNullParameter(errCode, "errCode");
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                LiveUpdateViewInLiveBgResultModel liveUpdateViewInLiveBgResultModel = new LiveUpdateViewInLiveBgResultModel();
                if (errCode == UpdateLinkmicStatusResultModel.Code.Success) {
                    code = LiveUpdateViewInLiveBgResultModel.Code.Success;
                } else {
                    code = LiveUpdateViewInLiveBgResultModel.Code.Failed;
                }
                liveUpdateViewInLiveBgResultModel.LIZ(code);
                liveUpdateViewInLiveBgResultModel.LIZJ(errMsg);
                liveUpdateViewInLiveBgResultModel.LIZIZ(jsonObject);
                this.LIZ.finishWithResult(liveUpdateViewInLiveBgResultModel);
            }
        };
        if (this.a) {
            if (jsonObjectLIZ != null && (interfaceC314510CEk = this.b) != null) {
                interfaceC314510CEk.updateViewInLiveBg(strLIZIZ, jsonObjectLIZ, c0c3w);
                return;
            }
            return;
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (jsonObjectLIZ != null && iInteractService != null) {
            iInteractService.updateViewInLiveBg(strLIZIZ, jsonObjectLIZ, c0c3w);
        } else {
            finishWithFailure();
        }
    }
}
