package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;

@ABKey("enable_watchlater")
/* renamed from: X.015g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3185015g {
    public static final boolean LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Boolean] */
    static {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            boolean z = true;
            if (ABManager.getInstance().getIntValue(true, "enable_watchlater", 31744, 0) != 1) {
                z = false;
            }
            callResult.value = Boolean.valueOf(z);
        }
        LIZ = ((Boolean) callScope.getCallResult().value).booleanValue();
    }
}
