package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;

@ABKey("watch_later_enable_in_landscape")
/* renamed from: X.08sV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2296808sV {
    public static final boolean LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Boolean] */
    static {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            boolean z = true;
            if (ABManager.getInstance().getIntValue(true, "watch_later_enable_in_landscape", 31744, 0) != 1 || !C2199921Awd.LIZIZ.enable()) {
                z = false;
            }
            callResult.value = Boolean.valueOf(z);
        }
        LIZ = ((Boolean) callScope.getCallResult().value).booleanValue();
    }
}
