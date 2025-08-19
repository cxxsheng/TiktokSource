package X;

import com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0krl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1340020krl {
    @JvmStatic
    public static final boolean LIZ() {
        IComplianceBusinessService iComplianceBusinessServiceLIZ;
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() || C2317371Fga.LJIJI.isTeenModeOn() || ((iComplianceBusinessServiceLIZ = ComplianceBusinessServiceImpl.LIZ()) != null && iComplianceBusinessServiceLIZ.isGuestMode())) {
            return false;
        }
        return true;
    }
}
