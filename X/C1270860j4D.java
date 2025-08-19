package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j4D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1270860j4D {
    public static Boolean LIZ;

    static {
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService != null) {
            iAccountUserServiceUserService.addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.0j4C
                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final /* synthetic */ AccountListenerParam getListenerParam() {
                    return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final String getListenerTag() {
                    return "HotSpotSettingUtils";
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final void onUserInfoUpdate(User user, User newUser) {
                    Intrinsics.checkNotNullParameter(newUser, "newUser");
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final void onUserLogin(User user) {
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final void onUserLogout(User user) {
                    Intrinsics.checkNotNullParameter(user, "user");
                    Boolean bool = C1270860j4D.LIZ;
                    C1270860j4D.LIZ = null;
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final void onUserSwitched(User oldUser, User newUser) {
                    Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                    Intrinsics.checkNotNullParameter(newUser, "newUser");
                    Boolean bool = C1270860j4D.LIZ;
                    C1270860j4D.LIZ = null;
                }
            });
        }
    }

    public static boolean LIZ() {
        try {
            C1270870j4E[] c1270870j4EArr = (C1270870j4E[]) SettingsManager.getInstance().getValueSafely("hotspot_gray_style", C1270870j4E[].class, null);
            if (c1270870j4EArr == null || c1270870j4EArr.length == 0) {
                return false;
            }
            Iterator it = ArrayIteratorKt.iterator(c1270870j4EArr);
            while (it.hasNext()) {
                if (((C1270870j4E) it.next()).LIZ(System.currentTimeMillis())) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.set1.hot34", "shousegra2sty", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }
}
