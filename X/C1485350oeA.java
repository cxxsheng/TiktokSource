package X;

import Y.AConsumerS117S0100000_30;
import Y.AFunctionS235S0000000_30;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.user.IUserServiceForSaas;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostUser;
import com.bytedance.android.livesdk.saas.ILiveSDKSaasService;
import com.bytedance.android.livesdk.saas.OptionalFeatures;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.user.UserApi;
import com.bytedance.android.livesdk.user.UserCenter;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.processors.PublishProcessor;
import io.reactivex.schedulers.Schedulers;

/* renamed from: X.0oeA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1485350oeA extends UserCenter {
    @Override // com.bytedance.android.livesdk.user.UserCenter
    public final IUser LJIIIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.livesdk.user.UserCenter, X.InterfaceC1485280oe3, com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final boolean isLogin() {
        InterfaceC1485490oeO interfaceC1485490oeO = (InterfaceC1485490oeO) ServiceManager.getService(InterfaceC1485490oeO.class);
        if (interfaceC1485490oeO == null) {
            return false;
        }
        return interfaceC1485490oeO.shouldTreatAsLoggedIn();
    }

    @Override // com.bytedance.android.livesdk.user.UserCenter, X.InterfaceC1485280oe3, com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final Single<IUser> updateCurrentUser() {
        if (UserIdCompat.CC.isValidUid(this.LIZ.getIdString())) {
            return super.updateCurrentUser();
        }
        ALogger.i("AuthLogger", "updateCurrentUserWithoutId query");
        UserApi userApiLJIIIIZZ = LJIIIIZZ();
        if (userApiLJIIIIZZ == null && C1408560meJ.LIZ.getValue().booleanValue()) {
            return Single.error(new RuntimeException("TTLiveSdk init not ready"));
        }
        return userApiLJIIIIZZ.queryMe().subscribeOn(Schedulers.io()).map(new AFunctionS235S0000000_30(2)).observeOn(AndroidSchedulers.mainThread()).doOnSuccess(new AConsumerS117S0100000_30(this, 557)).doOnError(new C694602gf());
    }

    @Override // com.bytedance.android.livesdk.user.UserCenter
    public final void LJIILJJIL(Throwable th) {
        super.LJIILJJIL(th);
        ALogger.e("AuthLogger", "update user info failed", th);
    }

    @Override // com.bytedance.android.livesdk.user.UserCenter, com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    public final IMiddlewareUserCenter fromHostUser(IMiddlewareHostUser iMiddlewareHostUser) {
        return new C1485350oeA((IHostUser) ModelUtilsKt.LIZ(IHostUser.class, iMiddlewareHostUser));
    }

    public C1485350oeA(IHostUser iHostUser) {
        super(iHostUser);
        new PublishProcessor();
        iHostUser.registerCurrentUserUpdateListener(new InterfaceC20609715e0() { // from class: X.0oeR
            @Override // X.InterfaceC20609715e0
            public final void LIZ() {
            }

            @Override // X.InterfaceC20609715e0
            public final /* synthetic */ void LIZIZ(String str, boolean z) {
            }
        });
    }

    @Override // com.bytedance.android.livesdk.user.UserCenter
    public final void LJIIL(Throwable th) {
        InterfaceC1485490oeO interfaceC1485490oeO = (InterfaceC1485490oeO) ServiceManager.LJIIJ(InterfaceC1485490oeO.class);
        if (interfaceC1485490oeO.LJJLIIIJLJLI()) {
            ALogger.e("AuthLogger", "auth failed", th);
            super.LJIIL(th);
        } else {
            interfaceC1485490oeO.report();
            throw null;
        }
    }

    @Override // com.bytedance.android.livesdk.user.UserCenter
    public final void LJIILIIL(User user) throws Throwable {
        InterfaceC1485490oeO interfaceC1485490oeO = (InterfaceC1485490oeO) ServiceManager.LJIIJ(InterfaceC1485490oeO.class);
        if (interfaceC1485490oeO.LJJLIIIJLJLI()) {
            super.LJIILIIL(user);
        } else {
            interfaceC1485490oeO.report();
            throw null;
        }
    }

    @Override // com.bytedance.android.livesdk.user.UserCenter
    public final void LJIIZILJ(FragmentActivity fragmentActivity, MiddlewareLoginParams middlewareLoginParams) {
        this.LIZJ.login(fragmentActivity, this.LJIIL, middlewareLoginParams);
    }

    @Override // com.bytedance.android.livesdk.user.UserCenter
    public final void LJIILL(IUser iUser, IBaseUser iBaseUser) {
        InterfaceC1485490oeO interfaceC1485490oeO = (InterfaceC1485490oeO) ServiceManager.LJIIJ(InterfaceC1485490oeO.class);
        String userId = iUser.getUserId();
        String openId = interfaceC1485490oeO.getOpenId();
        if (!UserIdCompat.CC.compareEqual(userId, openId)) {
            ALogger.e("AuthLogger", String.format("tokenOpenId is %s hostOpenId is %s", userId, openId));
        }
        ILiveSDKSaasService iLiveSDKSaasService = (ILiveSDKSaasService) ServiceManager.getService(ILiveSDKSaasService.class);
        if (iLiveSDKSaasService != null && !iLiveSDKSaasService.supportFeature(OptionalFeatures.SESSION_AUTH)) {
            ((IUserServiceForSaas) ServiceManager.LJIIJ(IUserService.class)).showAuthOrDailyToast(false);
            PluginProperty<Long> pluginProperty = LivePluginProperties.LJIJ;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, 0L);
            PluginProperty<String> pluginProperty2 = LivePluginProperties.LJIJI;
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, "");
        }
        super.LJIILL(iUser, iBaseUser);
    }
}
