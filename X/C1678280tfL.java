package X;

import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;

/* renamed from: X.0tfL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1678280tfL {
    public static boolean LIZ() {
        IComplianceBusinessService iComplianceBusinessServiceBusinessService = ComplianceServiceProvider.businessService();
        if (TeenModeServiceProxy.INSTANCE.isTeenModeON()) {
            C1677660teL.LIZ("FamiliarRecommendBaseAbilityManager", "haveFamiliarRecommendSupervisePreCheck-isTeenModeON");
            return false;
        }
        if (iComplianceBusinessServiceBusinessService.isGuestMode()) {
            C1677660teL.LIZ("FamiliarRecommendBaseAbilityManager", "haveFamiliarRecommendSupervisePreCheck-isGuestMode");
            return false;
        }
        if (!iComplianceBusinessServiceBusinessService.isPersonalRecommendOn()) {
            C1677660teL.LIZ("FamiliarRecommendBaseAbilityManager", "haveFamiliarRecommendSupervisePreCheck-!isPersonalRecommendOn");
            return false;
        }
        return true;
    }
}
