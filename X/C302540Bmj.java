package X;

import com.bytedance.android.live.browser.jsbridge.base.CheckWidgetInstallationResultModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bmj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C302540Bmj extends AbstractC302550Bmk<C302560Bml, CheckWidgetInstallationResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Bmm] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C302560Bml params = (C302560Bml) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        CheckWidgetInstallationResultModel checkWidgetInstallationResultModel = new CheckWidgetInstallationResultModel();
        checkWidgetInstallationResultModel.LIZIZ(new Object() { // from class: X.0Bmm

            @SerializedName("installed")
            public Boolean LIZ;

            public final void LIZ(Boolean bool) {
                this.LIZ = bool;
            }
        });
        C302570Bmm c302570BmmLIZ = checkWidgetInstallationResultModel.LIZ();
        if (c302570BmmLIZ != null) {
            Intrinsics.checkNotNull(iHostBusiness);
            c302570BmmLIZ.LIZ(Boolean.valueOf(iHostBusiness.checkIfAppWidgetInstalled(params.LIZ())));
        }
        finishWithResult(checkWidgetInstallationResultModel);
    }
}
