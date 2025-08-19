package X;

import android.content.Context;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.depend.IGameOrderResultCallback;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12ZK, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12ZK extends AbstractC1411300mij<C12ZL, C12ZN> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C12ZL paramModel = (C12ZL) obj;
        Intrinsics.checkNotNullParameter(paramModel, "paramModel");
        Intrinsics.checkNotNullParameter(context, "context");
        String json = GsonProtectorUtils.toJson(new Gson(), paramModel);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C645650PEa.LIZ("giftPackReserveButtonClick", json);
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService != null) {
            Context context2 = context.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            String strLIZIZ = paramModel.LIZIZ();
            String str = "";
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            String strLIZJ = paramModel.LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            String strLIZ = paramModel.LIZ();
            if (strLIZ != null) {
                str = strLIZ;
            }
            iGameCPService.B(context2, strLIZIZ, strLIZJ, str, null, new IGameOrderResultCallback() { // from class: X.12ZM
                @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameOrderResultCallback
                public final void onSuccess(JSONObject jSONObject) {
                    C12ZK c12zk = this.LIZ;
                    C12ZN c12zn = new C12ZN();
                    c12zn.LIZ(1);
                    C12ZO c12zo = new C12ZO();
                    c12zo.LIZ(1);
                    c12zn.LIZIZ(c12zo);
                    c12zk.finishWithResult(c12zn);
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameOrderResultCallback
                public final void onFail(String errorInfo) {
                    Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
                    C12ZK c12zk = this.LIZ;
                    C12ZN c12zn = new C12ZN();
                    c12zn.LIZ(-1);
                    C12ZO c12zo = new C12ZO();
                    c12zo.LIZ(-1);
                    c12zn.LIZIZ(c12zo);
                    c12zk.finishWithResult(c12zn);
                }
            });
        }
    }
}
