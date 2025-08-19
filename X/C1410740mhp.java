package X;

import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mhp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1410740mhp extends AbstractC1410730mho<C1410750mhq, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C1410750mhq params = (C1410750mhq) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Integer numLIZ = params.LIZ();
        if (numLIZ != null) {
            RxBus.LIZJ().LIZ(new C2035107rO(numLIZ.intValue()));
        }
    }
}
