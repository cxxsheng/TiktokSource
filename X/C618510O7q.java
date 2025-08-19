package X;

import android.app.Activity;
import android.os.Bundle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.host.api.user.IECHostUserService;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Observable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O7q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C618510O7q implements IECHostUserService {
    public static final C618510O7q LIZ = new C618510O7q();
    public static final IAccountUserService LIZIZ = AccountService.LIZLLL().userService();

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public final String getAccessToken() {
        return null;
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public final boolean isLogin() {
        return LIZIZ.isLogin();
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public final Observable<Boolean> observeCurrentUserLogin() {
        return Observable.create(C381480Eql.LIZ);
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public final String getCurrentSecUserId() {
        String curSecUserId = LIZIZ.getCurSecUserId();
        Intrinsics.checkNotNullExpressionValue(curSecUserId, "getCurSecUserId(...)");
        return curSecUserId;
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public final String getCurrentUserId() {
        String curUserId = LIZIZ.getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        return curUserId;
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public final String getUserToken() {
        return AccountService.LIZLLL().getUserTTToken();
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public final long getHostUid() {
        if (C1027390cjW.LIZ(getCurrentUserId())) {
            return Long.parseLong(getCurrentUserId());
        }
        return 0L;
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public final Pair<MutableLiveData<Boolean>, Object> observeCurrentUserLoginStatus() {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        IAccountUserService.IAccountUserChangeListener iAccountUserChangeListener = new IAccountUserService.IAccountUserChangeListener() { // from class: X.03XN
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "ECHostUser.observeCurrentUserLoginStatus";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                mutableLiveData.postValue(Boolean.TRUE);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                mutableLiveData.postValue(Boolean.FALSE);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                mutableLiveData.postValue(Boolean.TRUE);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                mutableLiveData.postValue(Boolean.TRUE);
            }
        };
        LIZIZ.addUserChangeListener(iAccountUserChangeListener);
        return new Pair<>(mutableLiveData, iAccountUserChangeListener);
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public final void removeUserChangeLister(Object obj) {
        if (!(obj instanceof IAccountUserService.IAccountUserChangeListener)) {
            return;
        }
        LIZIZ.removeUserChangeListener((IAccountUserService.IAccountUserChangeListener) obj);
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public final Pair<LiveData<Boolean>, Object> observeUserStateChange(InterfaceC618530O7s interfaceC618530O7s) {
        C618520O7r c618520O7r = new C618520O7r(interfaceC618530O7s);
        LIZIZ.addUserChangeListener(c618520O7r);
        return new Pair<>(c618520O7r.b, c618520O7r);
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public final boolean currentUserEnableAuthOpt(String ecSceneID, String sceneType) {
        Intrinsics.checkNotNullParameter(ecSceneID, "ecSceneID");
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        return false;
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public final void showLogin(Activity activity, String enterFrom, String enterMethod, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        showLogin(activity, enterFrom, enterMethod, "", function0, function02);
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public final void showLogin(Activity activity, String enterFrom, String enterMethod, String source, final Function0<Unit> function0, final Function0<Unit> function02) {
        C618540O7t c618540O7t;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(source, "source");
        if (function02 != null) {
            AccountProxyService.showLogin(activity, enterFrom, enterMethod, null, new AccountProxyService.OnLoginCallback() { // from class: X.0O7u
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    Function0<Unit> function03 = function0;
                    if (function03 != null) {
                        function03.invoke();
                    }
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultCancelled(Bundle bundle) {
                    function02.invoke();
                }
            });
            return;
        }
        if (function0 != null) {
            c618540O7t = new C618540O7t(function0);
        } else {
            c618540O7t = null;
        }
        AccountProxyService.showLogin(activity, enterFrom, enterMethod, null, c618540O7t);
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public final void showLogin(Activity activity, String enterFrom, String enterMethod, Bundle bundle, final Function0<Unit> function0, final Function0<Unit> function02) {
        C618540O7t c618540O7t;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (function02 != null) {
            AccountProxyService.showLogin(activity, enterFrom, enterMethod, bundle, new AccountProxyService.OnLoginCallback() { // from class: X.0JXn
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    Function0<Unit> function03 = function0;
                    if (function03 != null) {
                        function03.invoke();
                    }
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultCancelled(Bundle bundle2) {
                    function02.invoke();
                }
            });
            return;
        }
        if (function0 != null) {
            c618540O7t = new C618540O7t(function0);
        } else {
            c618540O7t = null;
        }
        AccountProxyService.showLogin(activity, enterFrom, enterMethod, bundle, c618540O7t);
    }
}
