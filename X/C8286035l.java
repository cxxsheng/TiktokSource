package X;

import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

/* renamed from: X.035l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8286035l {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Boolean] */
    public static boolean LIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(!C19512111Fk.LIZIZ.multiAccountReverseCloseEntrance2());
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }
}
