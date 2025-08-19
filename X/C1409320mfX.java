package X;

import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0mfX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1409320mfX implements BaseStatefulMethod.Provider {
    public final /* synthetic */ C1410900mi5 a;

    public C1409320mfX(C1410900mi5 c1410900mi5) {
        this.a = c1410900mi5;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
    public final BaseStatefulMethod provideMethod() {
        final C1410900mi5 c1410900mi5 = this.a;
        c1410900mi5.getClass();
        return new BaseStatefulMethod<JSONObject, JSONObject>() { // from class: X.0mfV
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
            public final void onTerminate() {
            }

            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
            public final void invoke(JSONObject params, CallContext context) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(context, "context");
                c1410900mi5.getClass();
                C1410900mi5.LIZIZ("disconnect message manager");
                c1410900mi5.LIZ();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", 1);
                finishWithResult(jSONObject);
            }
        };
    }
}
