package Y;

import X.C802740VUf;
import android.content.Context;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;

/* loaded from: classes13.dex */
public class ARunnableS15S0110000_19 implements Runnable {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS15S0110000_19 aRunnableS15S0110000_19) {
        boolean z = aRunnableS15S0110000_19.z1;
        Context context = (Context) aRunnableS15S0110000_19.l0;
        if (z) {
            AccountService.LIZLLL().addAutoSyncAccount(context, 900L);
        } else {
            AccountService.LIZLLL().addAutoSyncAccount(context, 0L);
        }
    }

    public static final void run$1(ARunnableS15S0110000_19 aRunnableS15S0110000_19) {
        Context context = (Context) aRunnableS15S0110000_19.l0;
        boolean z = aRunnableS15S0110000_19.z1;
        if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            AccountService.LIZLLL().initAccountSync(new C802740VUf());
            ThreadPlus.submitRunnable(new ARunnableS15S0110000_19(context, z, 0));
        } else {
            MainServiceImpl.createIMainServicebyMonsterPlugin(false).addUserAgreePrivacyListener(new AObjectS54S0110000_19(context, z, 0));
        }
    }

    public ARunnableS15S0110000_19(Object obj, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }
}
