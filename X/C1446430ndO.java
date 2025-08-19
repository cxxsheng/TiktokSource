package X;

import O.O;
import Y.AConsumerS117S0100000_30;
import android.R;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.broadcast.model.PreInitState;
import com.bytedance.android.live.broadcast.onestep.utils.FastStartLiveHelper;
import com.bytedance.android.live.broadcast.preview.StartLiveAuthorizeService;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModelHelper;
import com.bytedance.android.live.broadcast.preview.inter.BroadcastLiveStreamPool;
import com.bytedance.android.live.broadcast.preview.inter.BroadcastStreamDestroyReason;
import com.bytedance.android.live.broadcast.viewmodel.PreInitFragmentContext;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.user.authorize.AuthorizeApi;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.config.setting.NewStartLiveFragmentConfig;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.config.FastStartLiveConfig;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ndO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1446430ndO implements InterfaceC1447000neJ {
    @Override // X.InterfaceC1447000neJ
    public final void LJIIIIZZ() {
    }

    @Override // X.InterfaceC1447000neJ
    public final PreInitFragmentContext LJFF() {
        PreInitFragmentContext.r.getClass();
        return PreInitFragmentContext.Companion.LIZ();
    }

    @Override // X.InterfaceC1447000neJ
    public final StartLiveViewModelHelper LJII(StartLiveViewModel startLiveViewModel) {
        Intrinsics.checkNotNullParameter(startLiveViewModel, "startLiveViewModel");
        return new StartLiveViewModelHelper(startLiveViewModel);
    }

    @Override // X.InterfaceC1447000neJ
    public final void preInitStartLiveData(String[] apiNames) {
        Intrinsics.checkNotNullParameter(apiNames, "apiNames");
        PreInitFragmentContext.r.getClass();
        PreInitFragmentContext preInitFragmentContextLIZ = PreInitFragmentContext.Companion.LIZ();
        if (!preInitFragmentContextLIZ.h) {
            preInitFragmentContextLIZ.h = true;
            preInitFragmentContextLIZ.dl1().setValue(PreInitState.WAITING);
            preInitFragmentContextLIZ.ol1(apiNames);
            preInitFragmentContextLIZ.ql1();
        }
    }

    @Override // X.InterfaceC1447000neJ
    public final void LJI(String[] apiNames) {
        String idString;
        Disposable disposable;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUser currentUser;
        Intrinsics.checkNotNullParameter(apiNames, "apiNames");
        if (C1408420me5.LIZ.getValue().booleanValue()) {
            String strLIZ = LivePluginProperties.LIVE_LAST_START_LIVE_UID.LIZ();
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUser = interfaceC1485280oe3User.getCurrentUser()) != null) {
                idString = currentUser.getIdString();
            } else {
                idString = null;
            }
            if (!Intrinsics.areEqual(strLIZ, idString)) {
                PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_HAS_START_BROADCAST;
                Boolean bool = Boolean.FALSE;
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, bool);
                StartLiveAuthorizeService.LJ.setValue(null);
                return;
            }
            if (!LivePluginProperties.LIVE_HAS_START_BROADCAST.LIZ().booleanValue() || StartLiveAuthorizeService.LJ.getValue() != null) {
                return;
            }
            Disposable disposable2 = StartLiveAuthorizeService.LJFF;
            if (disposable2 != null && !disposable2.isDisposed() && (disposable = StartLiveAuthorizeService.LJFF) != null) {
                disposable.dispose();
            }
            Observable<C941030aUE<C1449110nhi>> observableCheckAuthorizationStatus = ((AuthorizeApi) LiveClient.get().getService(AuthorizeApi.class)).checkAuthorizationStatus("room_create", 0L);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            StartLiveAuthorizeService.LJFF = observableCheckAuthorizationStatus.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(46), 111), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(35), 111));
        }
    }

    @Override // X.InterfaceC1447000neJ
    public final void destroyInitStartLiveData(boolean z) {
        CompositeDisposable compositeDisposable;
        CompositeDisposable compositeDisposable2;
        CompositeDisposable compositeDisposable3;
        CompositeDisposable compositeDisposable4;
        if (z) {
            Lazy lazy = NewStartLiveFragmentConfig.LIZ;
            if (!NewStartLiveFragmentConfig.LIZ(null)) {
                return;
            }
        }
        if (C1441520nVT.LJIIIIZZ(false, false)) {
            C1627510sLS c1627510sLSLJFF = C183P.LJFF(PreInitFragmentContext.class);
            if (!(c1627510sLSLJFF instanceof PreInitFragmentContext)) {
                c1627510sLSLJFF = null;
            }
            AbstractC1446550nda abstractC1446550nda = (AbstractC1446550nda) c1627510sLSLJFF;
            if (abstractC1446550nda != null && (compositeDisposable4 = abstractC1446550nda.b) != null) {
                compositeDisposable4.clear();
            }
            C1627510sLS c1627510sLSLJFF2 = C183P.LJFF("PreInitFragmentContext");
            if (!(c1627510sLSLJFF2 instanceof PreInitFragmentContext)) {
                c1627510sLSLJFF2 = null;
            }
            AbstractC1446550nda abstractC1446550nda2 = (AbstractC1446550nda) c1627510sLSLJFF2;
            if (abstractC1446550nda2 != null && (compositeDisposable3 = abstractC1446550nda2.b) != null) {
                compositeDisposable3.clear();
            }
        } else {
            C1627510sLS c1627510sLSLJFF3 = C183P.LJFF(PreInitFragmentContext.class);
            if (!(c1627510sLSLJFF3 instanceof PreInitFragmentContext)) {
                c1627510sLSLJFF3 = null;
            }
            AbstractC1446550nda abstractC1446550nda3 = (AbstractC1446550nda) c1627510sLSLJFF3;
            if (abstractC1446550nda3 != null && (compositeDisposable2 = abstractC1446550nda3.b) != null) {
                compositeDisposable2.dispose();
            }
            C1627510sLS c1627510sLSLJFF4 = C183P.LJFF("PreInitFragmentContext");
            if (!(c1627510sLSLJFF4 instanceof PreInitFragmentContext)) {
                c1627510sLSLJFF4 = null;
            }
            AbstractC1446550nda abstractC1446550nda4 = (AbstractC1446550nda) c1627510sLSLJFF4;
            if (abstractC1446550nda4 != null && (compositeDisposable = abstractC1446550nda4.b) != null) {
                compositeDisposable.dispose();
            }
        }
        Lazy lazy2 = NewStartLiveFragmentConfig.LIZ;
        if (NewStartLiveFragmentConfig.LIZ(null) && NewStartLiveFragmentConfig.LIZLLL() && !BroadcastLiveStreamPool.LJI) {
            BroadcastLiveStreamPool.LIZLLL(BroadcastStreamDestroyReason.CAMERA_PAGE);
        }
    }

    @Override // X.InterfaceC1447000neJ
    public final C1446400ndL LIZJ(ArrayList interceptors, C1446260nd7 params) {
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Intrinsics.checkNotNullParameter(params, "params");
        return new C1446400ndL(0, interceptors, params);
    }

    @Override // X.InterfaceC1447000neJ
    public final void LIZIZ(long j, String[] apiNames) {
        Intrinsics.checkNotNullParameter(apiNames, "apiNames");
        ALogger.i("NewStartLiveFragmentTag", "prepre livestream init start ");
        Lazy lazy = NewStartLiveFragmentConfig.LIZ;
        if (NewStartLiveFragmentConfig.LIZ(null) && NewStartLiveFragmentConfig.LIZLLL()) {
            HashMap<String, InterfaceC639050OvE> map = BroadcastLiveStreamPool.LIZ;
            ActivityUtil.LIZ.getClass();
            BroadcastLiveStreamPool.LIZJ("PreRequest", null, ActivityUtil.LIZLLL(), true);
        }
        PreInitFragmentContext.r.getClass();
        PreInitFragmentContext preInitFragmentContextLIZ = PreInitFragmentContext.Companion.LIZ();
        if (preInitFragmentContextLIZ.h && !C1441520nVT.LJIIIIZZ(false, false)) {
            return;
        }
        preInitFragmentContextLIZ.h = true;
        preInitFragmentContextLIZ.q = j;
        preInitFragmentContextLIZ.dl1().setValue(PreInitState.WAITING);
        preInitFragmentContextLIZ.ol1(apiNames);
        preInitFragmentContextLIZ.ql1();
    }

    @Override // X.InterfaceC1447000neJ
    public final void fastStartLivePreLoad(FragmentActivity fragmentActivity, FastStartLiveConfig fastStartLiveConfig) {
        C1445710ncE c1445710ncELIZJ;
        if (fragmentActivity != null && fastStartLiveConfig != null) {
            C2359291HGy.LIZLLL();
            FastStartLiveHelper fastStartLiveHelperLIZ = C1234210i76.LIZ.LIZ(fragmentActivity);
            if (fastStartLiveHelperLIZ.o == null && fastStartLiveHelperLIZ.f == null) {
                fastStartLiveHelperLIZ.o = WidgetManager.of(fragmentActivity, fragmentActivity.findViewById(R.id.content));
                InterfaceC1447700nfR interfaceC1447700nfR = new C1446450ndQ().LIZJ;
                if (interfaceC1447700nfR != null) {
                    c1445710ncELIZJ = interfaceC1447700nfR.LIZJ(fastStartLiveHelperLIZ.o, fastStartLiveConfig, fastStartLiveHelperLIZ.j);
                } else {
                    c1445710ncELIZJ = null;
                }
                fastStartLiveHelperLIZ.f = c1445710ncELIZJ;
                WidgetManager widgetManager = fastStartLiveHelperLIZ.o;
                if (widgetManager != null) {
                    widgetManager.load(fastStartLiveHelperLIZ.f);
                }
            }
        }
    }

    @Override // X.InterfaceC1447000neJ
    public final void LIZ(Context context, FastStartLiveConfig fastStartLiveConfig, InterfaceC1446490ndU interfaceC1446490ndU) {
        if (context != null && fastStartLiveConfig != null && interfaceC1446490ndU != null) {
            Intent intent = new Intent(context, (Class<?>) ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getHostActivity(24));
            intent.putExtra("sourceParams", fastStartLiveConfig.getSourcePrams());
            intent.putExtra("fastStartLiveConfig", fastStartLiveConfig);
            if (context instanceof Application) {
                intent.addFlags(268435456);
            }
            C1302900jtt.LIZ.LIZ = interfaceC1446490ndU;
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            if (context instanceof Activity) {
                ((Activity) context).overridePendingTransition(0, 0);
            }
        }
    }

    @Override // X.InterfaceC1447000neJ
    public final void LIZLLL(Bundle bundle, long j, String[] apiNames) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(apiNames, "apiNames");
        PreInitFragmentContext.Companion companion = PreInitFragmentContext.r;
        PreInitFragmentContext preInitFragmentContextLIZ = PreInitFragmentContext.Companion.LIZ();
        if (bundle != null) {
            try {
                String string = bundle.getString("sourceParams");
                C1419230mvW c1419230mvW = PreviewSourceParam.Companion;
                preInitFragmentContextLIZ.i = C1419230mvW.LIZIZ(string);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.bro.vie1.pre184", "setCurrentBundle", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                ALogger.e("PreInitFragmentContext", O.C("setCurrentBundle error:", thM1869exceptionOrNullimpl.getMessage()));
            }
            Result.m1865boximpl(objCreateFailure);
        }
        LIZIZ(j, apiNames);
    }

    @Override // X.InterfaceC1447000neJ
    public final void LJ(FragmentActivity fragmentActivity, FastStartLiveConfig fastStartLiveConfig, InterfaceC1446490ndU interfaceC1446490ndU) {
        if (fragmentActivity != null && fastStartLiveConfig != null) {
            int i = 0;
            if (fastStartLiveConfig.getLiveMode() == LiveMode.ACQUAINTANCE) {
                C2359291HGy.LIZLLL().sendLog("live_action_acquaintance", C1141404Rt.LIZ(fastStartLiveConfig.getSourcePrams()), new Object[0]);
            } else {
                C2359291HGy.LIZLLL().sendLog("live_action", C1141404Rt.LIZ(fastStartLiveConfig.getSourcePrams()), new Object[0]);
            }
            ArrayList arrayList = new ArrayList();
            if (fastStartLiveConfig.isPreInitCreateInfo()) {
                arrayList.add("roomCreateInfo");
            }
            if (fastStartLiveConfig.isPreInitUserPermission()) {
                arrayList.add("userPermission");
            }
            if (!arrayList.isEmpty()) {
                String[] strArr = new String[2];
                do {
                    strArr[i] = "";
                    i++;
                } while (i < 2);
                arrayList.toArray(strArr);
                preInitStartLiveData(strArr);
            }
            C1234210i76.LIZ.LIZ(fragmentActivity).b.onNext(new Pair(fastStartLiveConfig, interfaceC1446490ndU));
            return;
        }
        if (interfaceC1446490ndU != null) {
            interfaceC1446490ndU.LIZ(-1, "param invalid");
        }
    }
}
