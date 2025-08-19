package X;

import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rf4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1601230rf4 extends AbstractC1760206o9<C1607310ros, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C1607310ros params = (C1607310ros) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        if (params.LIZIZ() != null) {
            RxBus.LIZJ().LIZ(new C412670Fzy(params.LIZIZ(), params.LIZ()));
            finishWithSuccess();
        } else {
            finishWithFailure();
        }
    }
}
