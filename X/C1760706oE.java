package X;

import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06oE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1760706oE extends AbstractC1760306oA<C07IN, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C07IN params = (C07IN) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        RxBus.LIZJ().LIZ(new C1760806oF(Intrinsics.areEqual(params.LIZ(), Boolean.TRUE)));
        finishWithSuccess();
    }
}
