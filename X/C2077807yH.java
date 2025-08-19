package X;

import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;

/* renamed from: X.07yH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2077807yH {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        if (!ComplianceServiceProvider.businessService().isGuestMode() && PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            return false;
        }
        return true;
    }
}
