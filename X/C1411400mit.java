package X;

import com.bytedance.android.live.browser.jsbridge.newmethods.IsBizEntryInHomeSideBarResultModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mit, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1411400mit extends AbstractC1411390mis<C1411420miv, IsBizEntryInHomeSideBarResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C1411420miv params = (C1411420miv) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZ = params.LIZ();
        if (strLIZ == null) {
            IsBizEntryInHomeSideBarResultModel isBizEntryInHomeSideBarResultModel = new IsBizEntryInHomeSideBarResultModel();
            isBizEntryInHomeSideBarResultModel.LIZ(Boolean.FALSE);
            finishWithResult(isBizEntryInHomeSideBarResultModel);
            return;
        }
        ((IHostAction) ServiceManager.LJIIJ(IHostAction.class)).businessInHomeSideBar(strLIZ, new InterfaceC952900anN() { // from class: X.0miu
            @Override // X.InterfaceC952900anN
            public final void onResult(boolean z) {
                IsBizEntryInHomeSideBarResultModel isBizEntryInHomeSideBarResultModel2 = new IsBizEntryInHomeSideBarResultModel();
                isBizEntryInHomeSideBarResultModel2.LIZ(Boolean.valueOf(z));
                this.LIZ.finishWithResult(isBizEntryInHomeSideBarResultModel2);
            }
        });
    }
}
