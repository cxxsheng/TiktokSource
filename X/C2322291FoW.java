package X;

import Y.AConsumerS137S0100000_50;
import Y.AConsumerS179S0000000_12;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.framework.services.IRetrofitService;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.api.ILivePermissionApi;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.story.live.LiveTabShowExperiment;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;

/* renamed from: X.1FoW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2322291FoW {
    public static final C2322291FoW LIZ = new C2322291FoW();
    public static boolean LIZIZ = false;
    public static final ILivePermissionApi LIZJ;

    public final boolean LIZ() {
        return ((Boolean) LiveTabShowExperiment.LIZ.getValue()).booleanValue();
    }

    public final boolean LIZIZ() {
        if (LIZ()) {
            return true;
        }
        if (AccountProxyService.userService().isLogin() && C939240aRL.LIZ() && LIZIZ) {
            return true;
        }
        return false;
    }

    static {
        IRetrofitService iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin = RetrofitService.createIRetrofitServicebyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(Live.getLiveDomain());
        LIZJ = (ILivePermissionApi) iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin.createNewRetrofit(StringBuilderCache.release(sb)).create(ILivePermissionApi.class);
    }

    public C2322291FoW() {
        if (RxJavaPlugins.LIZIZ() == null) {
            RxJavaPlugins.LIZLLL(new AConsumerS179S0000000_12(9));
        }
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        if (iAccountServiceLIZLLL != null) {
            iAccountServiceLIZLLL.addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.14vP
                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final /* synthetic */ AccountListenerParam getListenerParam() {
                    return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final String getListenerTag() {
                    return "LiveServiceAdapter";
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final void onAccountResult(int i, boolean z, int i2, User user) {
                    C2322291FoW.LIZIZ = false;
                }
            });
        }
    }

    public final void LIZJ(InterfaceC2322331Foa interfaceC2322331Foa) {
        if (LIZ()) {
            interfaceC2322331Foa.onSuccess(true);
        } else {
            LIZJ.getLivePodCast().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS137S0100000_50(interfaceC2322331Foa, 49), new AConsumerS137S0100000_50(interfaceC2322331Foa, 50));
        }
    }
}
