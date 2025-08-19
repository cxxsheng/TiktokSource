package X;

import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;

/* renamed from: X.039k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8389039k {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Boolean] */
    public static boolean LIZ() {
        boolean z;
        CallScope callScope = new CallScope();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (C8284035j.LIZ() && !TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn() && !ComplianceServiceProvider.businessService().isGuestMode() && C037Y.LIZ()) {
                z = true;
            } else {
                z = false;
            }
            callResult.value = Boolean.valueOf(z);
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }
}
