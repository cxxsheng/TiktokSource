package X;

import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.SocialLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10dQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19332110dQ {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static final C19332210dR LIZJ = new IAccountUserService.IAccountUserChangeListener() { // from class: X.10dR
        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final /* synthetic */ AccountListenerParam getListenerParam() {
            return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final String getListenerTag() {
            return "EnteredByPushFlagManager";
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogin(User user) {
            SocialLog socialLog = SocialLog.LIZ;
            socialLog.LIZLLL("EnteredByPushFlagManager", "onUserLogin");
            socialLog.LIZLLL("EnteredByPushFlagManager", "resetFlag");
            C19332110dQ.LIZIZ = false;
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogout(User user) {
            Intrinsics.checkNotNullParameter(user, "user");
            SocialLog socialLog = SocialLog.LIZ;
            socialLog.LIZLLL("EnteredByPushFlagManager", "onUserLogout");
            socialLog.LIZLLL("EnteredByPushFlagManager", "resetFlag");
            C19332110dQ.LIZIZ = false;
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserInfoUpdate(User user, User newUser) {
            Intrinsics.checkNotNullParameter(newUser, "newUser");
            SocialLog.LIZ.LIZLLL("EnteredByPushFlagManager", "onUserInfoUpdate");
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserSwitched(User oldUser, User newUser) {
            Intrinsics.checkNotNullParameter(oldUser, "oldUser");
            Intrinsics.checkNotNullParameter(newUser, "newUser");
            SocialLog socialLog = SocialLog.LIZ;
            socialLog.LIZLLL("EnteredByPushFlagManager", "onUserSwitched");
            socialLog.LIZLLL("EnteredByPushFlagManager", "resetFlag");
            C19332110dQ.LIZIZ = false;
        }
    };
}
