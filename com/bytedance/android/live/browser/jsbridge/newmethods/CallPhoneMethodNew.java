package com.bytedance.android.live.browser.jsbridge.newmethods;

import X.C0I8E;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class CallPhoneMethodNew extends BaseStatefulMethod<JSONObject, Object> {
    public final Function1<Throwable, Unit> a = new ALambdaS914S0100000_30(this, 757);
    public final Function1<Object, Unit> b = new ALambdaS914S0100000_30(this, 758);

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject jSONObject, CallContext context) {
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        TokenCert tokenCert = C0I8E.LIZ;
        C0I8E.LIZ(params, context, this.a, this.b);
    }
}
