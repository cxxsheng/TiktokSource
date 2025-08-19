package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.gamecp.host_api.business.auth.IOpenAuthListener;
import com.bytedance.android.gamecp.host_api.model.user.User;
import com.bytedance.android.gamecp.host_api.service.IHostUserService;
import com.bytedance.android.gamecp.host_api.user.UserChangedCallback;
import com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener;
import com.ss.android.ugc.aweme.openplatform.api.model.AuthJsbType;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Il, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19774812Il implements IHostUserService {
    public C19726011zr a;
    public C19774912Im b;
    public boolean c;

    @Override // com.bytedance.android.gamecp.host_api.service.IHostUserService
    public final String getCurUserId() {
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        return curUserId;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostUserService
    public final int getUidContactPermissionState() {
        return C19343610fH.LIZIZ.LIZIZ().LIZIZ();
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostUserService
    public final boolean isLogin() {
        return AccountProxyService.userService().isLogin();
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostUserService
    public final User getCurrentUser() {
        User userLIZ = C269040AZn.LIZ(AccountProxyService.userService().getCurUser());
        Intrinsics.checkNotNullExpressionValue(userLIZ, "douyinUserToGamecpUser(...)");
        return userLIZ;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostUserService
    public final InterfaceC19642211mL user() {
        if (this.a == null) {
            this.a = new C19726011zr(this);
        }
        C19726011zr c19726011zr = this.a;
        Intrinsics.checkNotNull(c19726011zr);
        return c19726011zr;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostUserService
    public final boolean userNameIsProtected() {
        IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
        if (iGamecpDependServiceGamecpDependService != null) {
            return iGamecpDependServiceGamecpDependService.userNameIsProtected();
        }
        return false;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostUserService
    public final void registerCurrentUserUpdateListener(UserChangedCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.b == null) {
            this.b = new C19774912Im();
        }
        C19774912Im c19774912Im = this.b;
        if (c19774912Im != null) {
            c19774912Im.LIZ = callback;
            AccountProxyService.get().addLoginOrLogoutListener(c19774912Im.LIZJ);
            AccountProxyService.userService().addUserChangeListener(c19774912Im.LIZIZ);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostUserService
    public final void LJJLJ(int i, String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        FollowStatus followStatus = new FollowStatus();
        followStatus.setUserId(userId);
        followStatus.setFollowStatus(i);
        EventBusWrapper.post(followStatus);
        C556160Lkp.LIZ.LJJII(followStatus);
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostUserService
    public final String getProtectedName(String nickName, String userId) {
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        Intrinsics.checkNotNullParameter(userId, "userId");
        IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
        if (iGamecpDependServiceGamecpDependService != null) {
            return iGamecpDependServiceGamecpDependService.getProtectedName(nickName, userId);
        }
        return null;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostUserService
    public final void LJJLIIIIJ(FragmentActivity fragmentActivity, final C19726111zs c19726111zs, String str) {
        this.c = false;
        if (str == null) {
            str = "";
        }
        AccountProxyService.showLogin(fragmentActivity, str, "live_room", null, new AccountProxyService.OnLoginCallback() { // from class: X.1CxH
            /* JADX WARN: Removed duplicated region for block: B:25:0x008a  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x0094  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x00ac  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x00d6  */
            /* JADX WARN: Removed duplicated region for block: B:44:0x00ea  */
            /* JADX WARN: Removed duplicated region for block: B:47:0x00f6  */
            /* JADX WARN: Removed duplicated region for block: B:54:0x0114  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x0116  */
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onResultOK() {
                /*
                    Method dump skipped, instructions count: 296
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2251281CxH.onResultOK():void");
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultCancelled(Bundle bundle) {
                ILive live;
                IGamecpDependService iGamecpDependServiceGamecpDependService;
                InterfaceC19726711zy interfaceC19726711zy = c19726111zs;
                if (interfaceC19726711zy != null) {
                    interfaceC19726711zy.LIZ(new Throwable("login fail"));
                }
                C19774812Il c19774812Il = this;
                if (!c19774812Il.c) {
                    c19774812Il.c = true;
                    ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                    if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null && (iGamecpDependServiceGamecpDependService = live.gamecpDependService()) != null) {
                        iGamecpDependServiceGamecpDependService.notifyLiveLoginEvent(false, null);
                    }
                }
            }
        });
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostUserService
    public final void LLIIII(FragmentActivity activity, IOpenAuthListener.OpenData params, final AnonymousClass1264 listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Bundle bundle = new Bundle();
        bundle.putString("_bytedance_params_client_key", params.LIZ());
        bundle.putString("_bytedance_params_scope", params.LIZJ());
        JsonObject jsonObjectLIZIZ = params.LIZIZ();
        if (jsonObjectLIZIZ != null) {
            Bundle bundle2 = new Bundle();
            Set<String> setKeySet = jsonObjectLIZIZ.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
            for (String str : setKeySet) {
                Intrinsics.checkNotNull(str);
                FragmentBundleDataDelegateKt.put(bundle2, str, jsonObjectLIZIZ.get(str).getAsString());
            }
            bundle.putBundle("_bytedance_params_extra", bundle2);
        }
        OpenPlatformServiceImpl.LJJIII().openLoadingAuthDialog(bundle, new IAuthHalfResponseListener() { // from class: X.12EM
            @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
            public final void onCancel(SendAuth$Response response, String isAutoAuth) {
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
                IOpenAuthListener iOpenAuthListener = listener;
                int i = response.errorCode;
                String errorMsg = response.errorMsg;
                Intrinsics.checkNotNullExpressionValue(errorMsg, "errorMsg");
                iOpenAuthListener.LIZ(i, errorMsg);
            }

            @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
            public final void onError(SendAuth$Response response, String isAutoAuth) {
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
                IOpenAuthListener iOpenAuthListener = listener;
                int i = response.errorCode;
                String errorMsg = response.errorMsg;
                Intrinsics.checkNotNullExpressionValue(errorMsg, "errorMsg");
                iOpenAuthListener.onFail(i, errorMsg);
            }

            @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
            public final void onSuccess(SendAuth$Response response, String isAutoAuth) {
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
                IOpenAuthListener iOpenAuthListener = listener;
                String authCode = response.authCode;
                Intrinsics.checkNotNullExpressionValue(authCode, "authCode");
                String str2 = response.grantedPermissions;
                if (str2 == null) {
                    str2 = "";
                }
                iOpenAuthListener.onSuccess(authCode, str2);
            }
        }, activity, AuthJsbType.AUTH_NORMAL);
    }
}
