package X;

import android.content.Context;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.browser.jsbridge.base.OpenAnchorShowAddDialogResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mjx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1412060mjx extends AbstractC1412050mjw<C1412070mjy, OpenAnchorShowAddDialogResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        int iIntValue;
        int iIntValue2;
        C1412070mjy params = (C1412070mjy) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
        Context context2 = context.getContext();
        Integer numLIZIZ = params.LIZIZ();
        if (numLIZIZ != null) {
            iIntValue = numLIZIZ.intValue();
        } else {
            iIntValue = 20;
        }
        Integer numLIZ = params.LIZ();
        if (numLIZ != null) {
            iIntValue2 = numLIZ.intValue();
        } else {
            iIntValue2 = 10;
        }
        iBroadcastService.showAddAnchorShowDialog(context2, iIntValue, iIntValue2, new InterfaceC1369305Hk() { // from class: X.0BmS
            @Override // X.InterfaceC1369305Hk
            public final void onCancel() {
                this.LIZ.finishWithFailure(new Throwable("user action cancel"));
            }

            @Override // X.InterfaceC1369305Hk
            public final void LIZ(List<String> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                C1412060mjx c1412060mjx = this.LIZ;
                OpenAnchorShowAddDialogResultModel openAnchorShowAddDialogResultModel = new OpenAnchorShowAddDialogResultModel();
                openAnchorShowAddDialogResultModel.LIZIZ(result);
                openAnchorShowAddDialogResultModel.LIZ(OpenAnchorShowAddDialogResultModel.Code.Success);
                c1412060mjx.finishWithResult(openAnchorShowAddDialogResultModel);
            }
        });
    }
}
