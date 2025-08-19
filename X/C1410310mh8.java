package X;

import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mh8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1410310mh8 extends AbstractC1410300mh7<C1410320mh9, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) throws Throwable {
        long jIntValue;
        C1410320mh9 params = (C1410320mh9) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZIZ = params.LIZIZ();
        String strLIZ = params.LIZ();
        if (strLIZIZ != null && strLIZ != null) {
            Integer numLIZJ = params.LIZJ();
            if (numLIZJ != null) {
                jIntValue = numLIZJ.intValue();
            } else {
                jIntValue = 0;
            }
            C1477170oQy.LIZIZ(jIntValue, strLIZIZ, strLIZ);
            finishWithSuccess();
            return;
        }
        finishWithFailure();
    }
}
