package X;

import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0B7o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C287250B7o extends BaseStatefulMethod<C287210B7k, JSONObject> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(C287210B7k c287210B7k, CallContext context) {
        C287210B7k params = c287210B7k;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        RxBus.LIZJ().LIZ(new C287230B7m(params));
        finishWithSuccess();
    }
}
