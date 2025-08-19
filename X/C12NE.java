package X;

import android.text.TextUtils;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.hybrid_impl.jsb.PopGameCPTuringVerifyViewResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12NE, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12NE extends AbstractC1411330mim<C12NH, PopGameCPTuringVerifyViewResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C12NH params = (C12NH) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZ = params.LIZ();
        if (TextUtils.isEmpty(strLIZ)) {
            PopGameCPTuringVerifyViewResultModel popGameCPTuringVerifyViewResultModel = new PopGameCPTuringVerifyViewResultModel();
            popGameCPTuringVerifyViewResultModel.LIZ(PopGameCPTuringVerifyViewResultModel.Code.Success);
            C12NG c12ng = new C12NG();
            c12ng.LIZ(Boolean.FALSE);
            popGameCPTuringVerifyViewResultModel.LIZIZ(c12ng);
            finishWithResult(popGameCPTuringVerifyViewResultModel);
            return;
        }
        HostProxy.getHostService().getHostVerifyService().LLIIIJ(C19609511h4.LIZ(context.getContext()), strLIZ, new InterfaceC21315318My() { // from class: X.12NF
            @Override // X.InterfaceC21315318My
            public final void onSuccess() {
                C12NE c12ne = this.LIZ;
                PopGameCPTuringVerifyViewResultModel popGameCPTuringVerifyViewResultModel2 = new PopGameCPTuringVerifyViewResultModel();
                popGameCPTuringVerifyViewResultModel2.LIZ(PopGameCPTuringVerifyViewResultModel.Code.Success);
                C12NG c12ng2 = new C12NG();
                c12ng2.LIZ(Boolean.TRUE);
                popGameCPTuringVerifyViewResultModel2.LIZIZ(c12ng2);
                c12ne.finishWithResult(popGameCPTuringVerifyViewResultModel2);
            }

            @Override // X.InterfaceC21315318My
            public final void onFailure(int i) {
                C12NE c12ne = this.LIZ;
                PopGameCPTuringVerifyViewResultModel popGameCPTuringVerifyViewResultModel2 = new PopGameCPTuringVerifyViewResultModel();
                popGameCPTuringVerifyViewResultModel2.LIZ(PopGameCPTuringVerifyViewResultModel.Code.Success);
                C12NG c12ng2 = new C12NG();
                c12ng2.LIZ(Boolean.FALSE);
                popGameCPTuringVerifyViewResultModel2.LIZIZ(c12ng2);
                c12ne.finishWithResult(popGameCPTuringVerifyViewResultModel2);
            }
        });
    }
}
