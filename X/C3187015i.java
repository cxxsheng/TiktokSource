package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

@ABKey("mall_industry_multi_tab")
/* renamed from: X.015i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3187015i {
    public static Boolean LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Boolean] */
    public static boolean LIZ() {
        if (LIZ == null) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "mall_industry_multi_tab", 31744, false));
            }
            LIZ = (Boolean) callScope.getCallResult().value;
        }
        Boolean bool = LIZ;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }
}
