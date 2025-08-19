package Y;

import X.C800460VLl;
import X.C802740VUf;
import android.content.Context;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginConsumeSettings;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class AObjectS54S0110000_19 implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS54S0110000_19 aObjectS54S0110000_19) {
        Context context = (Context) aObjectS54S0110000_19.l0;
        boolean z = aObjectS54S0110000_19.z1;
        AccountService.LIZLLL().initAccountSync(new C802740VUf());
        ThreadPlus.submitRunnable(new ARunnableS15S0110000_19(context, z, 0));
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS54S0110000_19 aObjectS54S0110000_19) {
        boolean z = aObjectS54S0110000_19.z1;
        User user = (User) aObjectS54S0110000_19.l0;
        Iterator it = ((CopyOnWriteArrayList) C800460VLl.LIZ).iterator();
        while (it.hasNext()) {
            IAccountService.ILoginOrLogoutListener iLoginOrLogoutListener = (IAccountService.ILoginOrLogoutListener) it.next();
            long jCurrentTimeMillis = System.currentTimeMillis();
            iLoginOrLogoutListener.onAccountResult(2, z, 0, user);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (jCurrentTimeMillis2 > 10) {
                AccountLoginConsumeSettings accountLoginConsumeSettings = AccountLoginConsumeSettings.LIZ;
                String tag = iLoginOrLogoutListener.getListenerTag();
                Intrinsics.checkNotNullParameter(tag, "tag");
                accountLoginConsumeSettings.getClass();
                AccountLoginConsumeSettings.LIZLLL(jCurrentTimeMillis2, "module_store_change_listener", tag, "");
            }
        }
        return null;
    }

    public AObjectS54S0110000_19(Object obj, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }
}
