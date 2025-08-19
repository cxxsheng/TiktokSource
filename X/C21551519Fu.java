package X;

import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19Fu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21551519Fu extends BaseStatefulMethod<JSONObject, Object> {
    public C21551619Fv a;
    public final JSONObject b;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        C21551619Fv c21551619Fv = this.a;
        if (c21551619Fv != null) {
            ((ArrayList) C21551419Ft.LJ).remove(c21551619Fv);
        }
    }

    public C21551519Fu() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("value", ProfileManager.VERSION);
        this.b = jSONObject;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.19Fv, java.lang.Object] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject params, final CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        AbstractC21550019Ff abstractC21550019Ff = C21551419Ft.LIZ;
        if (abstractC21550019Ff != null && (abstractC21550019Ff instanceof C21550519Fk)) {
            String strLJFF = ((C21550519Fk) abstractC21550019Ff).LIZ.LJFF();
            if (strLJFF == null) {
                strLJFF = "";
            }
            if (StringUtilKt.isNotNullOrEmpty(strLJFF)) {
                C21551419Ft.LIZJ = strLJFF;
            }
        }
        if (Intrinsics.areEqual(C21551419Ft.LIZ, C21550119Fg.LIZ)) {
            context.sendJsEvent("closeLynxContainer", this.b);
            finishWithSuccess();
        } else {
            ?? r1 = new InterfaceC21551719Fw() { // from class: X.19Fv
                @Override // X.InterfaceC21551719Fw
                public final void LJJI(AbstractC21550019Ff curState) {
                    Intrinsics.checkNotNullParameter(curState, "curState");
                    if (Intrinsics.areEqual(curState, C21550119Fg.LIZ)) {
                        context.sendJsEvent("closeLynxContainer", this.b);
                        C21551619Fv c21551619Fv = this.a;
                        if (c21551619Fv != null) {
                            ((ArrayList) C21551419Ft.LJ).remove(c21551619Fv);
                        }
                        this.finishWithSuccess();
                    }
                }
            };
            this.a = r1;
            ((ArrayList) C21551419Ft.LJ).add(r1);
        }
    }
}
