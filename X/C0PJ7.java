package X;

import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.hybrid_impl.jsb.GetHijackDeviceInfoResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PJ7, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PJ7 extends AbstractC667210PzY<JsonObject, GetHijackDeviceInfoResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0PJ8] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        C19548611Tl c19548611TlY;
        String strLIZ;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        Boolean boolValueOf2 = null;
        if (iGameCPService != null) {
            c19548611TlY = iGameCPService.Y();
        } else {
            c19548611TlY = null;
        }
        GetHijackDeviceInfoResultModel getHijackDeviceInfoResultModel = new GetHijackDeviceInfoResultModel();
        getHijackDeviceInfoResultModel.LIZ(GetHijackDeviceInfoResultModel.Code.Success);
        ?? r1 = new Object() { // from class: X.0PJ8

            @SerializedName("harmony_os_version")
            public String LIZ;

            @SerializedName("is_pure_mode_open")
            public Boolean LIZIZ;

            @SerializedName("is_pure_enhanced_mode_open")
            public Boolean LIZJ;

            public final void LIZ(String str) {
                this.LIZ = str;
            }

            public final void LIZIZ(Boolean bool) {
                this.LIZJ = bool;
            }

            public final void LIZJ(Boolean bool) {
                this.LIZIZ = bool;
            }
        };
        if (c19548611TlY != null) {
            strLIZ = c19548611TlY.LIZ();
        } else {
            strLIZ = null;
        }
        r1.LIZ(strLIZ);
        if (c19548611TlY != null) {
            boolValueOf = Boolean.valueOf(c19548611TlY.LIZLLL());
        } else {
            boolValueOf = null;
        }
        r1.LIZJ(boolValueOf);
        if (c19548611TlY != null) {
            boolValueOf2 = Boolean.valueOf(c19548611TlY.LIZJ());
        }
        r1.LIZIZ(boolValueOf2);
        getHijackDeviceInfoResultModel.LIZIZ(r1);
        finishWithResult(getHijackDeviceInfoResultModel);
    }
}
