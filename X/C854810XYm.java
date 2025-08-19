package X;

import com.bytedance.ies.abmock.ConfigurationCallbacks;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.profile.dot.DotEvent;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XYm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C854810XYm implements ActivityStack.OnAppBackGroundListener, IAccountUserService.IAccountUserChangeListener, ConfigurationCallbacks {
    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final String getListenerTag() {
        return "ProfileDotManager";
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        ProfileDotManager profileDotManager = ProfileDotManager.a;
        DotEvent dotEvent = DotEvent.ON_APP_BACKGROUND;
        profileDotManager.getClass();
        ProfileDotManager.LLIIIL(dotEvent);
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
        ProfileDotManager profileDotManager = ProfileDotManager.a;
        DotEvent dotEvent = DotEvent.ON_APP_FOREGROUND;
        profileDotManager.getClass();
        ProfileDotManager.LLIIIL(dotEvent);
    }

    @Override // com.bytedance.ies.abmock.ConfigurationCallbacks
    public final void onChanged() {
        ProfileDotManager profileDotManager = ProfileDotManager.a;
        DotEvent dotEvent = DotEvent.ON_CONFIGURATION_CHANGED;
        profileDotManager.getClass();
        ProfileDotManager.LLIIIL(dotEvent);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogin(User user) {
        ProfileDotManager profileDotManager = ProfileDotManager.a;
        DotEvent dotEvent = DotEvent.ACCOUNT_LOGIN;
        profileDotManager.getClass();
        ProfileDotManager.LLIIIL(dotEvent);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogout(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        ProfileDotManager profileDotManager = ProfileDotManager.a;
        DotEvent dotEvent = DotEvent.ACCOUNT_LOGOUT;
        profileDotManager.getClass();
        ProfileDotManager.LLIIIL(dotEvent);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserInfoUpdate(User user, User newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        ProfileDotManager profileDotManager = ProfileDotManager.a;
        DotEvent dotEvent = DotEvent.USER_UPDATE;
        profileDotManager.getClass();
        ProfileDotManager.LLIIIL(dotEvent);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserSwitched(User oldUser, User newUser) {
        Intrinsics.checkNotNullParameter(oldUser, "oldUser");
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        ProfileDotManager profileDotManager = ProfileDotManager.a;
        profileDotManager.LLI();
        profileDotManager.LLIIII();
        ProfileDotManager.LLIIIL(DotEvent.ACCOUNT_SWITCH);
    }
}
