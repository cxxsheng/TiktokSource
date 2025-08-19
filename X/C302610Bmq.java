package X;

import com.bytedance.android.live.browser.jsbridge.base.GetStarInfoResultModel;
import com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bmq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C302610Bmq extends AbstractC302620Bmr<JsonObject, GetStarInfoResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0Bms] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0Bmp] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        GetStarInfoResultModel getStarInfoResultModel = new GetStarInfoResultModel();
        ?? r2 = new Object() { // from class: X.0Bmp

            @SerializedName("info")
            public C302630Bms LIZ;

            public final void LIZ(C302630Bms c302630Bms) {
                this.LIZ = c302630Bms;
            }
        };
        ?? r1 = new Object() { // from class: X.0Bms

            @SerializedName("orderId")
            public String LIZ;

            public final void LIZ(String str) {
                this.LIZ = str;
            }
        };
        r1.LIZ(((IOpenPlatformAnchorService) ServiceManager.LJIIJ(IOpenPlatformAnchorService.class)).getPreviewStarOrderId());
        r2.LIZ(r1);
        getStarInfoResultModel.LIZ(r2);
        finishWithResult(getStarInfoResultModel);
    }
}
