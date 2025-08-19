package X;

import com.ss.android.ugc.aweme.account.business.experiment.OneKeyRelatedRequestUseSaaSOpt;
import com.ss.android.ugc.aweme.account.business.experiment.PhoneRelatedRequestUseSaaSOpt;
import com.ss.android.ugc.aweme.account.business.experiment.RestRelatedRequestUseSaaSOpt;
import com.ss.android.ugc.aweme.account.experiment.AccountErrorProcessUseSaasExperiment;
import com.ss.android.ugc.aweme.account.experiment.AccountLogoutUseSaasExperiment;
import com.ss.android.ugc.aweme.account.experiment.AccountRemoveAccountUseSaaSExperiment;

/* renamed from: X.01RQ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01RQ {
    public static boolean LIZ() {
        boolean z;
        if (((Number) AccountRemoveAccountUseSaaSExperiment.LIZ.getValue()).intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        boolean zLIZ = AccountErrorProcessUseSaasExperiment.LIZ();
        boolean zLIZ2 = PhoneRelatedRequestUseSaaSOpt.LIZ();
        boolean zLIZ3 = OneKeyRelatedRequestUseSaaSOpt.LIZ();
        boolean zLIZIZ = RestRelatedRequestUseSaaSOpt.LIZIZ();
        boolean zLIZ4 = AccountLogoutUseSaasExperiment.LIZ();
        if (z || zLIZ || zLIZ2 || zLIZ3 || zLIZIZ || zLIZ4) {
            return true;
        }
        return false;
    }
}
