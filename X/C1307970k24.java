package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.host.service.net.interceptor.TeenCommonParameterHelper;
import com.ss.android.ugc.aweme.teen.profile.api.TeenProfileApi;
import com.ss.android.ugc.aweme.teen.profile.api.model.DeviceTeenResponse;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenAgeScopeInfo;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserResponse;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k24, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1307970k24 {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static TeenUserSelf LIZJ;
    public static final List<AbstractC1307960k23> LIZLLL = new CopyOnWriteArrayList();
    public static final C1307980k25 LJ = new IAccountUserService.IAccountUserChangeListener() { // from class: X.0k25
        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final /* synthetic */ AccountListenerParam getListenerParam() {
            return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final String getListenerTag() {
            return "TeenUserManager";
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserInfoUpdate(User user, User newUser) {
            Intrinsics.checkNotNullParameter(newUser, "newUser");
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserSwitched(User oldUser, User newUser) {
            Intrinsics.checkNotNullParameter(oldUser, "oldUser");
            Intrinsics.checkNotNullParameter(newUser, "newUser");
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogin(User user) {
            C1307970k24.LIZJ(null, null);
            Iterator it = ((CopyOnWriteArrayList) C1307970k24.LIZLLL).iterator();
            while (it.hasNext()) {
                ((AbstractC1307960k23) it.next()).LIZIZ();
            }
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogout(User user) {
            Intrinsics.checkNotNullParameter(user, "user");
            C1307970k24.LIZJ(null, null);
            Iterator it = ((CopyOnWriteArrayList) C1307970k24.LIZLLL).iterator();
            while (it.hasNext()) {
                ((AbstractC1307960k23) it.next()).LIZJ();
            }
        }
    };

    public static TeenUserSelf LIZ() {
        if (LIZJ == null) {
            LIZIZ();
        }
        return LIZJ;
    }

    public static void LIZIZ() {
        String string = Keva.getRepo("account_teen_cache").getString("cached_setting", "");
        Intrinsics.checkNotNull(string);
        if (string.length() > 0) {
            try {
                LIZJ = (TeenUserSelf) new Gson().fromJson(string, TeenUserSelf.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.ac.tee49", "lousca", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static void LIZLLL(final TeenUserSelf newUserSelf) {
        int ageScope;
        Intrinsics.checkNotNullParameter(newUserSelf, "newUserSelf");
        if (Intrinsics.areEqual(LIZ(), newUserSelf)) {
            return;
        }
        TeenUserSelf teenUserSelfLIZ = LIZ();
        if (teenUserSelfLIZ == null) {
            teenUserSelfLIZ = new TeenUserSelf(null, null, null, null, null, null, null, 0, 0, false, null, null, 0, 0, null, null, -1, 0, 0, false, null, null, null, false, null, 0, null, null, null, null, 0, 0, 0, true, null, null, null);
        }
        LIZJ = newUserSelf;
        Iterator it = ((CopyOnWriteArrayList) LIZLLL).iterator();
        while (it.hasNext()) {
            ((AbstractC1307960k23) it.next()).LIZ(teenUserSelfLIZ, newUserSelf);
        }
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0jvw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Keva.getRepo("account_teen_cache").storeString("cached_setting", GsonProtectorUtils.toJson(new Gson(), newUserSelf));
            }
        });
        TeenCommonParameterHelper teenCommonParameterHelper = TeenCommonParameterHelper.LIZ;
        int age = newUserSelf.getAge();
        teenCommonParameterHelper.getClass();
        TeenCommonParameterHelper.LIZIZ = age;
        TeenCommonParameterHelper.LIZJ = newUserSelf.getGender();
        TeenAgeScopeInfo ageScopeInfo = newUserSelf.getAgeScopeInfo();
        if (ageScopeInfo != null) {
            ageScope = ageScopeInfo.getAgeScope();
        } else {
            ageScope = 0;
        }
        teenCommonParameterHelper.setUserAgeScope(Integer.valueOf(ageScope));
    }

    public static void LIZJ(final Integer num, final InterfaceC1308090k2G interfaceC1308090k2G) {
        BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.teen.profile.account.TeenUserManager$queryUser$provider$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                Integer num2 = num;
                if (num2 != null && num2.intValue() == 0) {
                    return 0;
                }
                return 1;
            }
        };
        if (AccountProxyService.userService().isLogin()) {
            String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(bDNetworkTagContextProviderAdapter).second;
            TeenProfileApi.LIZ.getClass();
            TeenProfileApi teenProfileApiLIZ = TeenProfileApi.Companion.LIZ();
            Intrinsics.checkNotNull(str);
            teenProfileApiLIZ.getTeenProfile(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AbstractC1515405pl<TeenUserResponse>() { // from class: X.0k27
                @Override // X.AbstractC1515405pl, io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // X.AbstractC1515405pl, io.reactivex.Observer
                public final void onNext(Object obj) {
                    TeenUserResponse t2 = (TeenUserResponse) obj;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    C1307970k24.LIZIZ = true;
                    TeenUserSelf teenUserSelfLJJLIIIJLJLI = t2.LJJLIIIJLJLI();
                    if (teenUserSelfLJJLIIIJLJLI != null) {
                        teenUserSelfLJJLIIIJLJLI.setHasLogin(true);
                        boolean z = C1307970k24.LIZ;
                        C1307970k24.LIZLLL(teenUserSelfLJJLIIIJLJLI);
                    }
                    InterfaceC1308090k2G interfaceC1308090k2G2 = interfaceC1308090k2G;
                    if (interfaceC1308090k2G2 != null) {
                        interfaceC1308090k2G2.LIZ();
                    }
                }
            });
            return;
        }
        TeenProfileApi.LIZ.getClass();
        TeenProfileApi.Companion.LIZ().getDeviceTeen().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AbstractC1515405pl<DeviceTeenResponse>() { // from class: X.0k2B
            @Override // X.AbstractC1515405pl, io.reactivex.Observer
            public final void onNext(Object obj) {
                DeviceTeenResponse t2 = (DeviceTeenResponse) obj;
                Intrinsics.checkNotNullParameter(t2, "t");
                C1307970k24.LIZIZ = true;
                boolean z = C1307970k24.LIZ;
                C1307970k24.LIZLLL(C1314160kC3.LIZJ(t2));
                InterfaceC1308090k2G interfaceC1308090k2G2 = interfaceC1308090k2G;
                if (interfaceC1308090k2G2 != null) {
                    interfaceC1308090k2G2.LIZ();
                }
            }
        });
    }
}
