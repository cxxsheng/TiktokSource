package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

@ABKey("following_feature_revert_key")
/* renamed from: X.015n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3192015n {
    public static final boolean LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Boolean] */
    static {
        boolean zBooleanValue = true;
        int intValue = ABManager.getInstance().getIntValue(true, "following_feature_revert_key", 31744, -1);
        if (intValue == -1) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            zBooleanValue = ((Boolean) callScope.getCallResult().value).booleanValue();
        } else if (intValue <= 0) {
            zBooleanValue = false;
        }
        LIZ = zBooleanValue;
    }
}
