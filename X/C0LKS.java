package X;

import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0LKS, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LKS {
    public static List<User> LIZ = new ArrayList();
    public static List<User> LIZIZ = new ArrayList();

    @JvmStatic
    public static final boolean LIZ() {
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            C1G59.LJI(C530450KkS.LIZIZ, "ToolsPrivacyUtils user don't agree privacy policy");
            return false;
        }
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            C1G59.LJI(C530450KkS.LIZIZ, "ToolsPrivacyUtils is guest mode");
            return false;
        }
        return true;
    }
}
