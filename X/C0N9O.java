package X;

import com.bytedance.android.shopping.api.mall.multitab.RefreshType;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0N9O, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N9O extends BaseStatelessMethod<JSONObject, Object> implements C0N9V {
    public Function1<? super RefreshType, Unit> a;

    @Override // X.C0N9V
    public final void onRelease() {
        this.a = null;
    }

    public C0N9O(Function1<? super RefreshType, Unit> function1) {
        this.a = function1;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final Object invoke(JSONObject params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Function1<? super RefreshType, Unit> function1 = this.a;
        if (function1 != null) {
            function1.invoke(RefreshType.PULL);
            return null;
        }
        return null;
    }
}
