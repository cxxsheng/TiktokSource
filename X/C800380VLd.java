package X;

import Y.AContinuationS668S0100000_19;
import android.os.Bundle;
import bolts.Task;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.login.LoginUtilsServiceImpl;

/* renamed from: X.0VLd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C800380VLd {
    public static Task LIZIZ(Bundle bundle) {
        AccountLog.LIZJ("AccountServiceUserOperate", "run after logout");
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putInt("auth_transition_state", 2);
        return LoginUtilsServiceImpl.LJ().LIZIZ(bundle);
    }

    public static Task LIZ(Bundle bundle) {
        AccountLog.LIZJ("AccountServiceUserOperate", "run after login");
        if (bundle != null) {
            bundle.putInt("auth_transition_state", 0);
        }
        return LoginUtilsServiceImpl.LJ().LIZIZ(bundle).continueWith(new AContinuationS668S0100000_19(bundle, 25));
    }
}
