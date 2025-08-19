package X;

import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.legoImp.task.mainProcessTask.InitLocationTask;
import com.ss.android.ugc.aweme.location.LocationInitializer;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;

/* renamed from: X.0iEA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1238590iEA {
    public final String LIZ(boolean z) {
        String str;
        if (InitLocationTask.b) {
            return "aweme_already_trigger_init";
        }
        synchronized (this) {
            if (InitLocationTask.b) {
                return "aweme_already_trigger_init";
            }
            C1259950imc c1259950imc = C997103oM.LIZ;
            c1259950imc.LIZLLL("method_init_location_duration", false);
            if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && !ComplianceServiceProvider.businessService().isGuestMode()) {
                InitLocationTask.b = true;
                LocationInitializer.LJFF(ApplicationHolder.getApplication(), z).getClass();
                str = "aweme_passive_init_success";
            } else {
                str = "aweme_not_agree_privacy_policy";
            }
            c1259950imc.LJI("method_init_location_duration", false);
            return str;
        }
    }
}
