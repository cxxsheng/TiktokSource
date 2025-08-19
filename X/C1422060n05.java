package X;

import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.bridge.ChooseMediaResultModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n05, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1422060n05 extends AbstractC1411030miI<C522220KTh, ChooseMediaResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C522220KTh params = (C522220KTh) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZIZ = params.LIZIZ();
        String strLIZ = params.LIZ();
        if (strLIZ != null && strLIZIZ != null) {
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = strLIZIZ.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, "camera") && strLIZ.length() == 0) {
                ChooseMediaResultModel chooseMediaResultModel = new ChooseMediaResultModel();
                chooseMediaResultModel.LIZ(ChooseMediaResultModel.Code.InvalidParam);
                chooseMediaResultModel.LIZIZ("CameraType not provided with sourceType specified as camera in params");
                finishWithResult(chooseMediaResultModel);
                return;
            }
        }
        try {
            String bizKey = context.getBizKey();
            Intrinsics.checkNotNullExpressionValue(bizKey, "context.bizKey");
            InterfaceC1422020n01 interfaceC1422020n01 = (InterfaceC1422020n01) Annie.LJIIIZ(InterfaceC1422020n01.class, bizKey);
            Intrinsics.checkNotNullExpressionValue(context.getContext(), "context.context");
            interfaceC1422020n01.LJLJJL();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.br.met.cho11", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ChooseMediaResultModel chooseMediaResultModel2 = new ChooseMediaResultModel();
            chooseMediaResultModel2.LIZ(ChooseMediaResultModel.Code.Failed);
            chooseMediaResultModel2.LIZIZ("chooseMedia not implemented in host");
            finishWithResult(chooseMediaResultModel2);
        }
    }
}
