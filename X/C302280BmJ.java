package X;

import com.bytedance.android.live.browser.jsbridge.base.ScreenShotLocalTestResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BmJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C302280BmJ extends AbstractC302290BmK<JsonObject, ScreenShotLocalTestResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        ScreenShotLocalTestResultModel screenShotLocalTestResultModel = new ScreenShotLocalTestResultModel();
        screenShotLocalTestResultModel.LIZ(ScreenShotLocalTestResultModel.Code.NO_PERMISSION);
        finishWithResult(screenShotLocalTestResultModel);
    }
}
