package X;

import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.bridge.ChooseAndUploadResultModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mzy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1421990mzy extends AbstractC1411020miH<C522200KTf, ChooseAndUploadResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C522200KTf params = (C522200KTf) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Integer numLIZ = params.LIZ();
        if (numLIZ != null && numLIZ.intValue() <= 0) {
            ChooseAndUploadResultModel chooseAndUploadResultModel = new ChooseAndUploadResultModel();
            chooseAndUploadResultModel.LIZ(ChooseAndUploadResultModel.Code.InvalidParam);
            chooseAndUploadResultModel.LIZIZ("maxCount must be greater than 0");
            finishWithResult(chooseAndUploadResultModel);
            return;
        }
        try {
            String bizKey = context.getBizKey();
            if (bizKey == null) {
                bizKey = "host";
            }
            InterfaceC1422020n01 interfaceC1422020n01 = (InterfaceC1422020n01) Annie.LJIIIZ(InterfaceC1422020n01.class, bizKey);
            Intrinsics.checkNotNullExpressionValue(context.getContext(), "context.context");
            interfaceC1422020n01.LJLJJL();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.br.met.cho6", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ChooseAndUploadResultModel chooseAndUploadResultModel2 = new ChooseAndUploadResultModel();
            chooseAndUploadResultModel2.LIZ(ChooseAndUploadResultModel.Code.Failed);
            chooseAndUploadResultModel2.LIZIZ("chooseAndUpload not implemented in host");
            finishWithResult(chooseAndUploadResultModel2);
        }
    }
}
