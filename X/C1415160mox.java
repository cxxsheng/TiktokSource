package X;

import com.bytedance.android.live.browser.jsbridge.base.CommunityGetEnableLiveHistoryResultModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mox, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1415160mox extends AbstractC1414800moN<JsonObject, CommunityGetEnableLiveHistoryResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0moy] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        CommunityGetEnableLiveHistoryResultModel communityGetEnableLiveHistoryResultModel = new CommunityGetEnableLiveHistoryResultModel();
        communityGetEnableLiveHistoryResultModel.LIZ(CommunityGetEnableLiveHistoryResultModel.Code.Success);
        ?? r1 = new Object() { // from class: X.0moy

            @SerializedName("enable")
            public Boolean LIZ;

            public final void LIZ(Boolean bool) {
                this.LIZ = bool;
            }
        };
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null) {
            boolValueOf = Boolean.valueOf(iHostBusiness.hasLiveHistoryPermission());
        } else {
            boolValueOf = Boolean.FALSE;
        }
        r1.LIZ(boolValueOf);
        communityGetEnableLiveHistoryResultModel.LIZIZ(r1);
        finishWithResult(communityGetEnableLiveHistoryResultModel);
    }
}
