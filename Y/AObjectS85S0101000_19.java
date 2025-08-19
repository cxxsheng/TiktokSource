package Y;

import X.C1347880l4R;
import X.C800460VLl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginConsumeSettings;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class AObjectS85S0101000_19 implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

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

    public static final Object invoke$0(AObjectS85S0101000_19 aObjectS85S0101000_19) {
        C1347880l4R c1347880l4R = (C1347880l4R) aObjectS85S0101000_19.l0;
        c1347880l4R.b.LJIIJ(R.id.ru3).LJJIJLIJ(aObjectS85S0101000_19.i1);
        c1347880l4R.b.LJIIJ(R.id.rux).LJJIJLIJ(8);
        return 0;
    }

    public static final Object invoke$1(AObjectS85S0101000_19 aObjectS85S0101000_19) {
        int i = aObjectS85S0101000_19.i1;
        User user = (User) aObjectS85S0101000_19.l0;
        Iterator it = ((CopyOnWriteArrayList) C800460VLl.LIZ).iterator();
        while (it.hasNext()) {
            IAccountService.ILoginOrLogoutListener iLoginOrLogoutListener = (IAccountService.ILoginOrLogoutListener) it.next();
            long jCurrentTimeMillis = System.currentTimeMillis();
            iLoginOrLogoutListener.onAccountResult(1, true, i, user);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (jCurrentTimeMillis2 > 10) {
                AccountLoginConsumeSettings accountLoginConsumeSettings = AccountLoginConsumeSettings.LIZ;
                String tag = iLoginOrLogoutListener.getListenerTag();
                Intrinsics.checkNotNullParameter(tag, "tag");
                accountLoginConsumeSettings.getClass();
                AccountLoginConsumeSettings.LIZLLL(jCurrentTimeMillis2, "module_store_login_listener", tag, "");
            }
        }
        return null;
    }

    public AObjectS85S0101000_19(User user, int i) {
        this.$t = i;
        this.i1 = 0;
        this.l0 = user;
    }

    public AObjectS85S0101000_19(C1347880l4R c1347880l4R, int i, int i2) {
        this.$t = i2;
        this.l0 = c1347880l4R;
        this.i1 = i;
    }
}
