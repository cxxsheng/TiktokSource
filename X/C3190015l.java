package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

@ABKey("enable_show_prestrea_in_search_ad_live")
/* renamed from: X.015l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3190015l {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Boolean] */
    public static boolean LIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = Boolean.TRUE;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_show_prestrea_in_search_ad_live", 31744, true));
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }
}
