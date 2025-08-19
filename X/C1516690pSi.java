package X;

import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pSi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1516690pSi extends BaseStatefulMethod<JSONObject, JSONObject> {
    public final InterfaceC1516730pSm a;
    public final Function0<Unit> b;
    public C1516720pSl c;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        Disposable disposable;
        C1516720pSl c1516720pSl = this.c;
        if (c1516720pSl != null && (disposable = c1516720pSl.LIZLLL) != null) {
            disposable.dispose();
        }
    }

    public C1516690pSi(InterfaceC1516730pSm stateHolder, Function0<Unit> onCall) {
        Intrinsics.checkNotNullParameter(stateHolder, "stateHolder");
        Intrinsics.checkNotNullParameter(onCall, "onCall");
        this.a = stateHolder;
        this.b = onCall;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        C1516720pSl c1516720pSl = new C1516720pSl(this.a, this.b, new ALambdaS915S0100000_31(this, 40));
        c1516720pSl.LIZ();
        this.c = c1516720pSl;
    }
}
