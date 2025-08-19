package X;

import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

/* renamed from: X.14OD, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14OD {
    public static final String LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "lf1-webcastcdn-tos.douyinstatic.com";
        }
        LIZ = (String) callScope.getCallResult().value;
    }
}
