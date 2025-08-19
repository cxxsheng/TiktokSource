package X;

import com.bytedance.android.live.browser.jsbridge.base.ChangePpeEnvResultModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Boy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C303930Boy extends AbstractC303940Boz<C303950Bp0, ChangePpeEnvResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C303950Bp0 params = (C303950Bp0) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZ = params.LIZ();
        if (strLIZ != null && strLIZ.length() != 0) {
            InterfaceC303960Bp1 interfaceC303960Bp1 = (InterfaceC303960Bp1) ServiceManager.getService(InterfaceC303960Bp1.class);
            if (interfaceC303960Bp1 != null) {
                interfaceC303960Bp1.setPpeEnv(strLIZ);
            }
            ChangePpeEnvResultModel changePpeEnvResultModel = new ChangePpeEnvResultModel();
            changePpeEnvResultModel.LIZ(ChangePpeEnvResultModel.Code.Success);
            finishWithResult(changePpeEnvResultModel);
            return;
        }
        ChangePpeEnvResultModel changePpeEnvResultModel2 = new ChangePpeEnvResultModel();
        changePpeEnvResultModel2.LIZ(ChangePpeEnvResultModel.Code.Failed);
        finishWithResult(changePpeEnvResultModel2);
    }
}
