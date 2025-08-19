package Y;

import X.C0VHP;
import X.C0VHQ;
import X.C797780VBd;
import X.C800460VLl;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.account.business.prefetchphone.PrefetchPhoneService;
import com.ss.android.ugc.aweme.account.business.prefetchphone.SimStateChangedReceiver;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.user.network.UserApi;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class ACallableS22S1200000_19 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS22S1200000_19 aCallableS22S1200000_19) {
        PrefetchPhoneService prefetchPhoneService = (PrefetchPhoneService) aCallableS22S1200000_19.l1;
        String str = aCallableS22S1200000_19.s0;
        Function1<? super C797780VBd, Unit> function1 = (Function1) aCallableS22S1200000_19.l2;
        if (!prefetchPhoneService.LJ()) {
            SimStateChangedReceiver simStateChangedReceiver = prefetchPhoneService.LIZJ;
            Intrinsics.checkNotNull(simStateChangedReceiver, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.business.prefetchphone.SimStateChangedReceiver");
            simStateChangedReceiver.LIZIZ(str, function1, true);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS22S1200000_19 aCallableS22S1200000_19) {
        User user = (User) aCallableS22S1200000_19.l1;
        String str = aCallableS22S1200000_19.s0;
        Bundle bundle = (Bundle) aCallableS22S1200000_19.l2;
        AccountLog.LIZJ("UserUtils", "refreshAwemeUser start");
        try {
            if (user != null) {
                AccountLog.LIZJ("UserUtils", "refreshAwemeUser, hit experiment, don't fetch user.");
                C800460VLl.LIZ().queryUser("UserUtils_refreshAwemeUser");
                return null;
            }
            int i = 1;
            User userLIZIZ = UserApi.LIZIZ(null, true, str);
            AccountLog.LIZJ("UserUtils", "refreshAwemeUser success, uid:" + userLIZIZ.getUid() + " refreshFrom: " + str);
            C0VHQ.LIZ.LJIIJ(0, bundle, "", true);
            if ("hotsoon".equals(userLIZIZ.getRegisterFrom())) {
                String string = bundle.getString("login_path", "");
                if (userLIZIZ.getAwemeHotsoonAuth() > 0) {
                    i = 0;
                }
                C0VHP.LJIIIIZZ(i, string);
            }
            return userLIZIZ;
        } catch (ApiServerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.ut.use35", "lam34awuse6", "com/ss/android/ugc/aweme/base/api/exceptions/server/ApiServerException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
            AccountLog.LIZJ("UserUtils", "refreshAwemeUser failed, errorCode:" + e.getErrorCode() + ", msg" + e.getErrorMsg());
            C0VHQ.LIZ.LJIIJ(e.getErrorCode(), bundle, e.getErrorMsg(), false);
            throw e;
        }
    }

    public ACallableS22S1200000_19(Object obj, Object obj2, String str, int i) {
        this.$t = i;
        this.l1 = obj2;
        this.s0 = str;
        this.l2 = obj;
    }
}
