package X;

import android.content.Context;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.hybrid_impl.jsb.CheckGameCPPropConsentPrivacyResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12EB, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12EB extends AbstractC1414780moL<JsonObject, CheckGameCPPropConsentPrivacyResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.12EC] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        if (C826890WPc.LIZIZ().getBoolean("live.pref.PREF_SHOW_GAME_PROMOTE_PROP_USAGE", false)) {
            CheckGameCPPropConsentPrivacyResultModel checkGameCPPropConsentPrivacyResultModel = new CheckGameCPPropConsentPrivacyResultModel();
            checkGameCPPropConsentPrivacyResultModel.LIZ(CheckGameCPPropConsentPrivacyResultModel.Code.Success);
            C12ED c12ed = new C12ED();
            c12ed.LIZ(1);
            checkGameCPPropConsentPrivacyResultModel.LIZIZ(c12ed);
            finishWithResult(checkGameCPPropConsentPrivacyResultModel);
            return;
        }
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService == 0) {
            return;
        }
        Context context2 = context.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        iGameCPService.O(context2, new LinkedHashMap(), new InterfaceC19599811fV() { // from class: X.12EC
            @Override // X.InterfaceC19599811fV
            public final void onDismiss(boolean z) {
                if (z) {
                    C826890WPc.LIZ().putBoolean("live.pref.PREF_SHOW_GAME_PROMOTE_PROP_USAGE", true).apply();
                    C12EB c12eb = this.LIZ;
                    CheckGameCPPropConsentPrivacyResultModel checkGameCPPropConsentPrivacyResultModel2 = new CheckGameCPPropConsentPrivacyResultModel();
                    checkGameCPPropConsentPrivacyResultModel2.LIZ(CheckGameCPPropConsentPrivacyResultModel.Code.Success);
                    C12ED c12ed2 = new C12ED();
                    c12ed2.LIZ(1);
                    checkGameCPPropConsentPrivacyResultModel2.LIZIZ(c12ed2);
                    c12eb.finishWithResult(checkGameCPPropConsentPrivacyResultModel2);
                    return;
                }
                C12EB c12eb2 = this.LIZ;
                CheckGameCPPropConsentPrivacyResultModel checkGameCPPropConsentPrivacyResultModel3 = new CheckGameCPPropConsentPrivacyResultModel();
                checkGameCPPropConsentPrivacyResultModel3.LIZ(CheckGameCPPropConsentPrivacyResultModel.Code.Success);
                C12ED c12ed3 = new C12ED();
                c12ed3.LIZ(0);
                checkGameCPPropConsentPrivacyResultModel3.LIZIZ(c12ed3);
                c12eb2.finishWithResult(checkGameCPPropConsentPrivacyResultModel3);
            }
        });
    }
}
