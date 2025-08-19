package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;

@ABKey("concern_special_follow_ab_config")
/* renamed from: X.0f1T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1115400f1T {
    public static final C1115390f1S LIZ;

    public static String LIZ() {
        C1115390f1S c1115390f1S = LIZ;
        if (c1115390f1S != null && c1115390f1S.LJ() != 0) {
            return "常看的人";
        }
        return "特别关注";
    }

    public static boolean LIZJ() {
        C1115390f1S c1115390f1S = LIZ;
        if (c1115390f1S != null) {
            return c1115390f1S.LJFF();
        }
        return false;
    }

    static {
        new C1115390f1S(false, 0, false, false, 3, 6);
        LIZ = (C1115390f1S) ABManager.getInstance().getValueSafely(true, "concern_special_follow_ab_config", 31744, C1115390f1S.class, new C1115390f1S(true, 0, false, false, 3, 6));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZIZ() {
        T tValueOf;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            C1115390f1S c1115390f1S = LIZ;
            if (c1115390f1S != null) {
                tValueOf = Boolean.valueOf(c1115390f1S.LIZ());
            } else {
                tValueOf = 0;
            }
            callResult.value = tValueOf;
        }
        Boolean bool = (Boolean) callScope.getCallResult().value;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
