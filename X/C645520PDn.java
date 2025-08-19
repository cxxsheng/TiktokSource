package X;

import com.bytedance.android.live.browser.jsbridge.newmethods.IsHomeSideBarSupportResultModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PDn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C645520PDn extends AbstractC667470Pzy<JsonObject, IsHomeSideBarSupportResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        IsHomeSideBarSupportResultModel isHomeSideBarSupportResultModel = new IsHomeSideBarSupportResultModel();
        isHomeSideBarSupportResultModel.LIZ(Boolean.valueOf(((IHostAction) ServiceManager.LJIIJ(IHostAction.class)).isSideBarPageInMain()));
        finishWithResult(isHomeSideBarSupportResultModel);
    }
}
