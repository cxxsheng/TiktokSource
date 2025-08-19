package X;

import Y.AContinuationS668S0100000_19;
import bolts.Task;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.user.UserManager;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0VIE, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VIE {
    @JvmStatic
    public static final void LIZ() {
        String str = UserManager.c;
        User userLIZIZ = C0VMX.LIZ.LIZIZ();
        LoginMethodManager.LJFF(Task.UI_THREAD_EXECUTOR).onSuccess(new AContinuationS668S0100000_19(userLIZIZ, 33));
        C798510VDy.LIZ.LJII(userLIZIZ.getSecUid());
    }
}
