package X;

import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19Fz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21552019Fz extends BaseStatefulMethod<JSONObject, JSONObject> {
    public final JSONObject a = new JSONObject();
    public C19G0 b;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        C19G0 c19g0 = this.b;
        if (c19g0 != null) {
            ((ArrayList) C21551819Fx.LJIIJ).remove(c19g0);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.19G0, java.lang.Object] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject params, CallContext context) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        if (C21551819Fx.LIZ()) {
            this.a.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, C21551819Fx.LIZLLL);
            finishWithResult(this.a);
        } else {
            if (C21551819Fx.LIZIZ) {
                finishWithFailure();
                return;
            }
            ?? r1 = new C19G2() { // from class: X.19G0
                @Override // X.C19G2
                public final void LIZ() throws JSONException {
                    this.LIZ.a.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, C21551819Fx.LIZLLL);
                    C19G0 c19g0 = this.LIZ.b;
                    if (c19g0 != null) {
                        ((ArrayList) C21551819Fx.LJIIJ).remove(c19g0);
                    }
                    C21552019Fz c21552019Fz = this.LIZ;
                    c21552019Fz.finishWithResult(c21552019Fz.a);
                }

                @Override // X.C19G2
                public final void onFailed() {
                    C19G0 c19g0 = this.LIZ.b;
                    if (c19g0 != null) {
                        ((ArrayList) C21551819Fx.LJIIJ).remove(c19g0);
                    }
                    this.LIZ.finishWithFailure();
                }
            };
            this.b = r1;
            ((ArrayList) C21551819Fx.LJIIJ).add(r1);
        }
    }
}
