package X;

import com.bytedance.android.live.lottie.ILottieService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0mnM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1414170mnM extends BaseStatefulMethod<JSONObject, JSONObject> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        ((ILottieService) ServiceManager.LJIIJ(ILottieService.class)).finishLottieAnimation();
        finishWithSuccess();
    }
}
