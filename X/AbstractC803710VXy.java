package X;

import Y.ACallableS406S0100000_19;
import Y.AConsumerS178S0000000_10;
import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.xbridge.cn.auth.SecurityContextUtils;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.TTAccountConfig;
import com.ss.android.account.TTAccountInit;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodManager;
import com.ss.android.ugc.aweme.account.business.login.loginguide.MPFProfileLoginGuideComponent;
import com.ss.android.ugc.aweme.account.business.logout.AccountSwitcher;
import com.ss.android.ugc.aweme.account.business.prefetchphone.PrefetchPhoneService;
import com.ss.android.ugc.aweme.account.component.MAAccountComponent;
import com.ss.android.ugc.aweme.account.component.MAAccountDeeplinkComponent;
import com.ss.android.ugc.aweme.account.component.MAAccountQQComponent;
import com.ss.android.ugc.aweme.account.credential.component.MPFAccountCredentialProfileDotComponent;
import com.ss.android.ugc.aweme.account.experiment.AccountHotsoonQQDialogFixSettings;
import com.ss.android.ugc.aweme.account.network.ttaccount.TTAccountConfigImpl;
import com.ss.android.ugc.aweme.account.saas.IESAccountSaasKit;
import com.ss.android.ugc.aweme.account.service.BaseLoginService;
import com.ss.android.ugc.aweme.account.service.IAccountPrivilegesService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.account.service.IBindService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.account.service.IVerificationService;
import com.ss.android.ugc.aweme.account.service.TelecomCarrierService;
import com.ss.android.ugc.aweme.account.service.VcdService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.saasdepend.ThirdPartyDepend;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.user.service.AccountUserService;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0VXy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC803710VXy implements IAccountService {
    public static volatile boolean LJIIZILJ;
    public static volatile boolean LJIJ;
    public static volatile boolean LJIJI;
    public static volatile boolean LJIJJ;
    public static final List<C0VYM> LJIJJLI = new CopyOnWriteArrayList();
    public volatile AccountUserService LIZ;
    public C806010Vcq LIZIZ;
    public C0VLM LIZJ;
    public C801090VNw LIZLLL;
    public C0VMG LJ;
    public C0VI7 LJFF;
    public C800490VLo LJI;
    public C0VOU LJII;
    public VcdService LJIIIIZZ;
    public TelecomCarrierService LJIIIZ;
    public volatile C0VYP LJIIJ;
    public InterfaceC799770VIu LJIIJJI;
    public PrefetchPhoneService LJIIL;
    public C796430V5y LJIILIIL;
    public TTAccountConfigImpl LJIILJJIL;
    public C0VZB LJIILL;
    public final List<String> LJIILLIIL = Arrays.asList("/aweme/v1/commit/user/", "/aweme/v1/comment/publish/", "/aweme/v1/create/aweme/", "/aweme/v1/comment/multi_publish/", "/aweme/v1/upload/contacts/", "/aweme/v1/user/contact/", "/aweme/v1/commit/follow/user/", "/webcast/user/relation/update/", "/aweme/v1/danmaku/post_v2/", "/aweme/v1/danmaku/digg/", "/aweme/v1/commit/item/digg/", "/aweme/v1/minor/item/like/", "/aweme/v1/comment/digg/", "/aweme/v1/aweme/collect/", "/aweme/v1/collects/video/move/", "/aweme/v1/collects/maintain/", "/aweme/v3/f2f/follow/", "/aweme/v2/music/collect/", "/aweme/v1/edit/aweme/", "/aweme/v1/music/collect/", "/aweme/v1/mate/commit/", "/webcast/room/chat/", "/aweme/v1/mate/commit/batch/");

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final InterfaceC803670VXu accountExperimentService() {
        return new InterfaceC803670VXu() { // from class: X.0VYS
        };
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final IAccountPrivilegesService accountPrivilegesService() {
        return C1847700y4b.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final InterfaceC803690VXw getDuoshsanLoginService() {
        return new InterfaceC803690VXw() { // from class: X.0VYR
        };
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final boolean hasAccountSDKInitialized() {
        return LJIJI;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final boolean hasInitialized() {
        return LJIIZILJ;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final boolean hasTTTokenInited() {
        return TTTokenManager.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final void notifyAbRequestReturn() {
        PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy();
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final BaseComponentGroup getMAAccountComponentGroup() {
        return new BaseComponentGroup<ViewModel>() { // from class: X.0358
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            public final String LIZLLL() {
                return "MAAccountComponentGroup";
            }

            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            @Deprecated(message = "存在重构实验，新增component需要在该方法add，也要实现IBaseComponentFactory")
            public final void LIZJ() {
                LIZ(new MAAccountComponent());
                LIZ(new MAAccountDeeplinkComponent());
                if (((Boolean) AccountHotsoonQQDialogFixSettings.LIZ.getValue()).booleanValue()) {
                    LIZ(new MAAccountQQComponent());
                }
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0VYP] */
    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final InterfaceC803680VXv accountInitService() {
        if (this.LJIIJ == null) {
            this.LJIIJ = new InterfaceC803680VXv() { // from class: X.0VYP
            };
        }
        return this.LJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final TTAccountConfig getTTAccountConfig() {
        if (this.LJIILJJIL == null) {
            this.LJIILJJIL = new TTAccountConfigImpl();
        }
        return this.LJIILJJIL;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final InterfaceC800550VLu prefetchPhoneService() {
        if (this.LJIIL == null) {
            Lazy<PrefetchPhoneService> lazy = PrefetchPhoneService.LJII;
            this.LJIIL = C0VEJ.LIZ();
        }
        return this.LJIIL;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final void tryInit() {
        if (!LJIIZILJ) {
            LIZ();
            LJIIZILJ = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final IBindService bindService() {
        tryInit();
        if (this.LJ == null) {
            this.LJ = new C0VMG();
        }
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final C02YY carrierService() {
        tryInit();
        if (this.LJIIIZ == null) {
            this.LJIIIZ = new TelecomCarrierService();
        }
        return this.LJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final List<BaseComponent<ViewModel>> getMPFComponents() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MPFProfileLoginGuideComponent());
        if (C01AN.LIZ) {
            arrayList.add(new MPFAccountCredentialProfileDotComponent());
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final InterfaceC803700VXx hybridService() {
        tryInit();
        if (this.LIZIZ == null) {
            this.LIZIZ = new C806010Vcq();
        }
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final C0VOT interceptorService() {
        tryInit();
        if (this.LJII == null) {
            this.LJII = new C0VOU();
        }
        return this.LJII;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0VLM] */
    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final ILoginService loginService() {
        tryInit();
        if (this.LIZJ == null) {
            this.LIZJ = new BaseLoginService() { // from class: X.0VLM
                @Override // com.ss.android.ugc.aweme.account.service.BaseLoginService, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                /* JADX WARN: Type inference failed for: r0v5, types: [T, bolts.Continuation] */
                @Override // com.ss.android.ugc.aweme.account.service.BaseLoginService
                public final Continuation<List<BaseLoginMethod>, Unit> LJJJJZI(WeakReference<IAccountService.LoginParam> weakParam) {
                    Intrinsics.checkNotNullParameter(weakParam, "weakParam");
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = super.LJJJJZI(weakParam);
                    }
                    return (Continuation) callScope.getCallResult().value;
                }
            };
        }
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final C0V67 nonMainlandService() {
        tryInit();
        if (this.LJIILIIL == null) {
            this.LJIILIIL = new C796430V5y();
        }
        return this.LJIILIIL;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final void notifyTokenInitComplete() {
        Iterator it = ((CopyOnWriteArrayList) LJIJJLI).iterator();
        while (it.hasNext()) {
            ((C0VYM) it.next()).onInitComplete();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final InterfaceC800500VLp passwordService() {
        tryInit();
        if (this.LJI == null) {
            this.LJI = new C800490VLo();
        }
        return this.LJI;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final void tryInitAccountSDK() {
        if (!LJIJI) {
            synchronized (AbstractC803710VXy.class) {
                if (LJIJI) {
                    return;
                }
                LIZJ();
                LJIJI = true;
                LIZIZ();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0VNw] */
    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final InterfaceC801110VNy twoStepVerificationService() {
        tryInit();
        if (this.LIZLLL == null) {
            this.LIZLLL = new InterfaceC801110VNy() { // from class: X.0VNw
                public static final /* synthetic */ int LIZ = 0;
            };
        }
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final IAccountUserService userService() {
        tryInit();
        if (this.LIZ == null) {
            this.LIZ = new AccountUserService();
        }
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final InterfaceC793790UyE vcdService() {
        tryInit();
        if (this.LJIIIIZZ == null) {
            this.LJIIIIZZ = new VcdService();
        }
        return this.LJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final IVerificationService verificationService() {
        tryInit();
        if (this.LJFF == null) {
            this.LJFF = new C0VI7();
        }
        return this.LJFF;
    }

    public void LIZ() {
        if (!LJIJ) {
            List<IAccountService.ILoginOrLogoutListener> list = C800460VLl.LIZ;
            C800460VLl.LIZIZ = AccountProxyService.get();
            LJIJ = true;
        }
        if (!LJIJI) {
            synchronized (AbstractC803710VXy.class) {
                if (!LJIJI) {
                    LIZJ();
                    LJIJI = true;
                    LIZIZ();
                }
            }
        }
        C0VM8.LIZ(AppContextManager.INSTANCE.getApplicationContext());
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final C0VZB getTTTokenConfig() {
        if (this.LJIILL == null) {
            C0VZB c0vzb = new C0VZB(AppContextManager.INSTANCE.getApplicationContext(), "aweme.snssdk.com");
            c0vzb.LJI = 600000L;
            long j = C997103oM.LIZ.LJIIIIZZ;
            if (!C804630Vac.LIZ(C804610Vaa.LIZ.LIZ)) {
                C804610Vaa.LIZ = C804620Vab.LIZ(C804610Vaa.LIZ, j, 0L, 0L, 0L, 0L, 0L, 254);
            }
            List<String> listLIZ = C1IWS.LIZ();
            if (listLIZ != null) {
                c0vzb.LIZIZ(listLIZ);
            }
            c0vzb.LJII = new InterfaceC803960VYx() { // from class: X.0VY5
                @Override // X.InterfaceC803960VYx
                public final boolean LIZ(String str) {
                    if (str == null) {
                        return false;
                    }
                    for (String str2 : C200700jC.LIZ) {
                        if (str.contains(str2)) {
                            return true;
                        }
                    }
                    return false;
                }
            };
            c0vzb.LJIIIIZZ = new InterfaceC801350VOw() { // from class: X.0VOx
                public InterfaceC801350VOw LIZ;

                @Override // X.InterfaceC801350VOw
                public final void LIZ(C0VP6 c0vp6, Object obj, C801270VOo c801270VOo) {
                    if (this.LIZ == null && AbstractC803710VXy.LJIJI) {
                        this.LIZ = AccountProxyService.loginService().LJIIJ();
                    }
                    InterfaceC801350VOw interfaceC801350VOw = this.LIZ;
                    if (interfaceC801350VOw != null) {
                        interfaceC801350VOw.LIZ(c0vp6, obj, c801270VOo);
                    }
                }

                @Override // X.InterfaceC801350VOw
                public final void LIZIZ(C0VP6 c0vp6, C798910VFm c798910VFm, Object obj) {
                    if (this.LIZ == null && AbstractC803710VXy.LJIJI) {
                        this.LIZ = AccountProxyService.loginService().LJIIJ();
                    }
                    InterfaceC801350VOw interfaceC801350VOw = this.LIZ;
                    if (interfaceC801350VOw != null) {
                        interfaceC801350VOw.LIZIZ(c0vp6, c798910VFm, obj);
                    }
                }
            };
            this.LJIILL = c0vzb;
        }
        return this.LJIILL;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0VY4] */
    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final InterfaceC799770VIu onekeyLoginService() {
        if (this.LJIIJJI == null) {
            C0VY3 c0vy3 = new C0VY3(new InterfaceC804650Vae() { // from class: X.0VY4
                @Override // X.InterfaceC804650Vae
                public final void onEvent(String str, JSONObject jSONObject) {
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.account.service.BaseAccountService", "com.ss.android.ugc.aweme.account.service.BaseAccountService", "lambda$semisugar$onEventV3$0", "(Ljava/lang/String;Lorg/json/JSONObject;)V", ProfileManager.VERSION);
                }
            });
            c0vy3.LIZIZ = new C0VYJ(C0VX9.LIZJ, C0VX9.LIZLLL);
            c0vy3.LIZLLL = new C0VYL(C0VX9.LJ);
            c0vy3.LIZJ = new C0VYK(C0VX9.LIZ, C0VX9.LIZIZ);
            ((ConcurrentHashMap) C0VY2.LIZ).put(InterfaceC799770VIu.class, new C804840Vax(AppContextManager.INSTANCE.getApplicationContext(), c0vy3));
            this.LJIIJJI = (InterfaceC799770VIu) C0VY2.LIZ(InterfaceC799770VIu.class);
            if (C00CQ.LIZ) {
                AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS178S0000000_10(0));
            }
        }
        return this.LJIIJJI;
    }

    public static void LIZIZ() {
        if (C01RQ.LIZ()) {
            IESAccountSaasKit iESAccountSaasKit = IESAccountSaasKit.LIZ;
            C0VY1 c0vy1 = new C0VY1();
            c0vy1.LIZ = new C0VPD() { // from class: X.0VY7
                public final Context LIZ = AppContextManager.INSTANCE.getApplicationContext();

                @Override // X.C0VPD
                public final Context getApplicationContext() {
                    return this.LIZ;
                }
            };
            ThirdPartyDepend thirdPartyDepend = ThirdPartyDepend.LIZ;
            Intrinsics.checkNotNullParameter(thirdPartyDepend, "thirdPartyDepend");
            c0vy1.LIZJ = thirdPartyDepend;
            C0VQH logoutDepend = new C0VPL() { // from class: X.0VQH
                @Override // X.C0VPL
                public final C801540VPp LIZ() {
                    return new C801540VPp();
                }

                @Override // X.C0VPL
                public final String getCurUserId() {
                    return C800460VLl.LIZLLL();
                }
            };
            Intrinsics.checkNotNullParameter(logoutDepend, "logoutDepend");
            c0vy1.LJFF = logoutDepend;
            C305650Brk routerDepend = C305650Brk.LIZ;
            Intrinsics.checkNotNullParameter(routerDepend, "routerDepend");
            c0vy1.LIZIZ = routerDepend;
            C0VPP uiOperationDepend = C0VPP.LIZ;
            Intrinsics.checkNotNullParameter(uiOperationDepend, "uiOperationDepend");
            c0vy1.LIZLLL = uiOperationDepend;
            C0VYT logDepend = new C0VYX() { // from class: X.0VYT
            };
            Intrinsics.checkNotNullParameter(logDepend, "logDepend");
            c0vy1.LJ = logDepend;
            C0VOD experimentalFeatureEnabled = C0VOD.LIZ;
            Intrinsics.checkNotNullParameter(experimentalFeatureEnabled, "experimentalFeatureEnabled");
            c0vy1.LJI = experimentalFeatureEnabled;
            C0VY0 c0vy0 = new C0VY0();
            C0VPD c0vpd = c0vy1.LIZ;
            InterfaceC794120Uyl interfaceC794120Uyl = null;
            if (c0vpd == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hostEnvDepend");
                c0vpd = null;
            }
            Intrinsics.checkNotNullParameter(c0vpd, "<set-?>");
            c0vy0.LIZ = c0vpd;
            InterfaceC799950VJm interfaceC799950VJm = c0vy1.LIZIZ;
            if (interfaceC799950VJm == null) {
                Intrinsics.throwUninitializedPropertyAccessException("routerDepend");
                interfaceC799950VJm = null;
            }
            Intrinsics.checkNotNullParameter(interfaceC799950VJm, "<set-?>");
            c0vy0.LIZIZ = interfaceC799950VJm;
            C0VPC c0vpc = c0vy1.LIZJ;
            if (c0vpc == null) {
                Intrinsics.throwUninitializedPropertyAccessException("thirdPartyDepend");
                c0vpc = null;
            }
            Intrinsics.checkNotNullParameter(c0vpc, "<set-?>");
            c0vy0.LIZJ = c0vpc;
            C0VP5 c0vp5 = c0vy1.LIZLLL;
            if (c0vp5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uiOperationDepend");
                c0vp5 = null;
            }
            Intrinsics.checkNotNullParameter(c0vp5, "<set-?>");
            c0vy0.LIZLLL = c0vp5;
            C0VYX c0vyx = c0vy1.LJ;
            if (c0vyx == null) {
                Intrinsics.throwUninitializedPropertyAccessException("logDepend");
                c0vyx = null;
            }
            Intrinsics.checkNotNullParameter(c0vyx, "<set-?>");
            c0vy0.LJ = c0vyx;
            C0VPL c0vpl = c0vy1.LJFF;
            if (c0vpl == null) {
                Intrinsics.throwUninitializedPropertyAccessException("logoutDepend");
                c0vpl = null;
            }
            Intrinsics.checkNotNullParameter(c0vpl, "<set-?>");
            c0vy0.LJFF = c0vpl;
            InterfaceC794120Uyl interfaceC794120Uyl2 = c0vy1.LJI;
            if (interfaceC794120Uyl2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("experimentalFeatureEnabled");
            } else {
                interfaceC794120Uyl = interfaceC794120Uyl2;
            }
            Intrinsics.checkNotNullParameter(interfaceC794120Uyl, "<set-?>");
            c0vy0.LJI = interfaceC794120Uyl;
            iESAccountSaasKit.LIZIZ(c0vy0);
        }
    }

    public final void LIZJ() {
        TTAccountInit.LIZLLL = new C0VOV();
        JSONObject jSONObject = C0VYY.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEnableTokenGuard enable=");
        sb.append(true);
        C0VYC.LIZLLL("TokenGuardSettingManage", StringBuilderCache.release(sb));
        C0VYY.LIZJ = true;
        C0VYY.LIZLLL = true;
        List<String> list = this.LJIILLIIL;
        C0VYY.LIZLLL = true;
        C0VYY.LJIJJLI = true;
        C0VYY.LJJIIZI = true;
        C0VYY.LJJIJ = true;
        ArrayList arrayList = new ArrayList(C1DM9.LIZ);
        if (list != null) {
            arrayList.addAll(list);
        }
        C0VYY.LJIL.LIZLLL(arrayList);
        C444940HQb c444940HQb = C0VYY.LJJIII;
        List<String> list2 = C1DM9.LJ;
        c444940HQb.LIZLLL(list2);
        C0VYY.LJJIJL.LIZLLL(list2);
        C444940HQb c444940HQb2 = C0VYY.LJJII;
        List<String> list3 = C1DM9.LIZLLL;
        c444940HQb2.LIZLLL(list3);
        C0VYY.LJJIJIL.LIZLLL(list3);
        C444940HQb c444940HQb3 = C0VYY.LJJIIJ;
        List<String> list4 = C1DM9.LIZIZ;
        c444940HQb3.LIZLLL(list4);
        C0VYY.LJJIJLIJ.LIZLLL(list4);
        C444940HQb c444940HQb4 = C0VYY.LJJIIJZLJL;
        List<String> list5 = C1DM9.LIZJ;
        c444940HQb4.LIZLLL(list5);
        C0VYY.LJJIL.LIZLLL(list5);
        Object[] objArr = {2079, 2080, 2124};
        ArrayList arrayList2 = new ArrayList(3);
        int i = 0;
        do {
            Object obj = objArr[i];
            Objects.requireNonNull(obj);
            arrayList2.add(obj);
            i++;
        } while (i < 3);
        if (C343301Eu.LIZJ(Collections.unmodifiableList(arrayList2))) {
            C801150VOc c801150VOc = new C801150VOc();
            C801330VOu.LIZ(2079, c801150VOc);
            C801330VOu.LIZ(2080, c801150VOc);
            C801330VOu.LIZ(2124, c801150VOc);
        }
        if (C343301Eu.LIZJ(CollectionsKt__CollectionsKt.mutableListOf(1454, 2079, 2080, 2124, 2046, 2139, 2148, 4023))) {
            InterfaceC801190VOg[] interfaceC801190VOgArr = {new C0VIN() { // from class: X.0V64
                @Override // X.InterfaceC801190VOg
                public final String getName() {
                    return "choose_account";
                }

                @Override // X.InterfaceC801190VOg
                public final boolean LIZ(int i2, Map map, BaseApiResponse baseApiResponse, C801280VOp c801280VOp) {
                    if (i2 == 1454) {
                        LIZJ(i2, map, baseApiResponse, c801280VOp);
                        return true;
                    }
                    return false;
                }

                /* JADX WARN: Removed duplicated region for block: B:8:0x000b A[PHI: r1
                  0x000b: PHI (r1v3 java.lang.String) = (r1v0 java.lang.String), (r1v4 java.lang.String) binds: [B:7:0x0009, B:5:0x0006] A[DONT_GENERATE, DONT_INLINE]] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static void LIZJ(int r3, java.util.Map r4, com.bytedance.sdk.account.api.call.BaseApiResponse r5, X.C801280VOp r6) {
                    /*
                        java.lang.String r2 = ""
                        if (r5 == 0) goto L8
                        java.lang.String r1 = r5.mRequestUrl
                        if (r1 != 0) goto Lb
                    L8:
                        r1 = r2
                        if (r5 == 0) goto L16
                    Lb:
                        org.json.JSONObject r0 = r5.result
                        if (r0 == 0) goto L16
                        java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
                        if (r0 == 0) goto L16
                        r2 = r0
                    L16:
                        X.C0V32.LJ(r1, r2, r4)
                        android.app.Activity r2 = X.C800090VKa.LIZIZ()
                        if (r2 != 0) goto L25
                        com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
                        android.content.Context r2 = r0.getApplicationContext()
                    L25:
                        boolean r0 = r2 instanceof android.app.Activity
                        if (r0 != 0) goto L2a
                        return
                    L2a:
                        kotlin.jvm.internal.ALambdaS903S0100000_19 r1 = new kotlin.jvm.internal.ALambdaS903S0100000_19
                        r0 = 86
                        r1.<init>(r6, r0)
                        X.C0V32.LIZIZ = r1
                        X.C0V32.LIZ(r3, r2)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0V64.LIZJ(int, java.util.Map, com.bytedance.sdk.account.api.call.BaseApiResponse, X.0VOp):void");
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x000f A[PHI: r1
                  0x000f: PHI (r1v2 java.lang.String) = (r1v0 java.lang.String), (r1v3 java.lang.String) binds: [B:9:0x000d, B:7:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // X.C0VIN
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean LIZIZ(int r4, java.util.Map r5, com.bytedance.sdk.account.api.call.BaseApiResponse r6, boolean r7, X.C801280VOp r8) {
                    /*
                        r3 = this;
                        r0 = 1454(0x5ae, float:2.037E-42)
                        if (r4 == r0) goto L25
                        java.lang.String r2 = ""
                        if (r6 == 0) goto Lc
                        java.lang.String r1 = r6.mRequestUrl
                        if (r1 != 0) goto Lf
                    Lc:
                        r1 = r2
                        if (r6 == 0) goto L1a
                    Lf:
                        org.json.JSONObject r0 = r6.result
                        if (r0 == 0) goto L1a
                        java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
                        if (r0 == 0) goto L1a
                        r2 = r0
                    L1a:
                        boolean r0 = X.C0V32.LIZJ(r4, r1, r2, r7)
                        if (r0 == 0) goto L25
                        LIZJ(r4, r5, r6, r8)
                        r0 = 1
                        return r0
                    L25:
                        r0 = 0
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0V64.LIZIZ(int, java.util.Map, com.bytedance.sdk.account.api.call.BaseApiResponse, boolean, X.0VOp):boolean");
                }
            }};
            C801330VOu.LIZIZ(interfaceC801190VOgArr);
            Collections.addAll(C801330VOu.LIZIZ, interfaceC801190VOgArr);
        }
        TTAccountInit.LIZJ(getTTAccountConfig(), ThreadPoolHelper.getDefaultExecutor(), getTTTokenConfig());
        C0VY8 c0vy8 = new C0VY8();
        c0vy8.LIZIZ = new InterfaceC804230VZy() { // from class: X.0Vbf
            @Override // X.InterfaceC804230VZy
            public final Pair<String, String> LIZ(IBDXBridgeContext bridgeContext) {
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                List<String> list6 = SecurityContextUtils.LIZ;
                return new Pair<>("x-security-argus", SecurityContextUtils.LIZLLL(bridgeContext));
            }
        };
        TTAccountInit.LIZJ = c0vy8;
        C0HKM.LIZIZ(InterfaceC449270Hco.class, new InterfaceC449270Hco() { // from class: X.0VKU
            @Override // X.InterfaceC449270Hco
            public final String getSecUid() {
                String secUid = C800460VLl.LIZJ().getSecUid();
                if (secUid == null) {
                    String secUserId = C0VM8.LIZ(TTAccountInit.getConfig().getApplicationContext()).getSecUserId();
                    Intrinsics.checkNotNullExpressionValue(secUserId, "getSecUserId(...)");
                    return secUserId;
                }
                return secUid;
            }

            @Override // X.InterfaceC449270Hco
            public final void LJJJJL(final InterfaceC449280Hcp callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                ThreadPlus.submitRunnable(new Runnable() { // from class: X.0VJw
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            LoginMethodManager.LIZ.getClass();
                            List listLIZ = LoginMethodManager.LIZ();
                            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
                            Iterator it = ((ArrayList) listLIZ).iterator();
                            while (it.hasNext()) {
                                BaseLoginMethod baseLoginMethod = (BaseLoginMethod) it.next();
                                arrayList3.add(new C449260Hcn(Long.parseLong(baseLoginMethod.getUid()), baseLoginMethod.getSecUid(), baseLoginMethod.getUserAvatarUrl(), baseLoginMethod.getUsername()));
                            }
                            callback.onSucc(CollectionsKt___CollectionsKt.toList(arrayList3));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.se.UgAccountService$getHistoryLoginInfo$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
                            callback.onError();
                        }
                    }
                });
            }
        });
        Task.callInBackground(new ACallableS406S0100000_19(this, 12));
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final void registerKickLogoutHandler(InterfaceC801680VQd interfaceC801680VQd) {
        C801670VQc.LIZ = interfaceC801680VQd;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final void unregisterKickLogoutHandler(InterfaceC801680VQd interfaceC801680VQd) {
        C801670VQc.LIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final Bundle buildSwitchBundle(boolean z) {
        AccountSwitcher.LIZ.getClass();
        return AccountSwitcher.LIZ(z);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final void login(IAccountService.LoginParam loginParam) {
        tryInit();
        loginService().showLoginAndRegisterView(loginParam);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final void addLoginOrLogoutListener(IAccountService.ILoginOrLogoutListener iLoginOrLogoutListener) {
        List<IAccountService.ILoginOrLogoutListener> list = C800460VLl.LIZ;
        synchronized (C800460VLl.class) {
            List<IAccountService.ILoginOrLogoutListener> list2 = C800460VLl.LIZ;
            if (!((CopyOnWriteArrayList) list2).contains(iLoginOrLogoutListener)) {
                ((CopyOnWriteArrayList) list2).add(iLoginOrLogoutListener);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final void addTokenInitListener(C0VYM c0vym) {
        if (c0vym == null) {
            return;
        }
        synchronized (AbstractC803710VXy.class) {
            List<C0VYM> list = LJIJJLI;
            if (!((CopyOnWriteArrayList) list).contains(c0vym)) {
                ((CopyOnWriteArrayList) list).add(c0vym);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final void removeLoginOrLogoutListener(IAccountService.ILoginOrLogoutListener iLoginOrLogoutListener) {
        List<IAccountService.ILoginOrLogoutListener> list = C800460VLl.LIZ;
        synchronized (C800460VLl.class) {
            ((CopyOnWriteArrayList) C800460VLl.LIZ).remove(iLoginOrLogoutListener);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService
    public final void removeTokenInitListener(C0VYM c0vym) {
        if (c0vym == null) {
            return;
        }
        synchronized (AbstractC803710VXy.class) {
            ((CopyOnWriteArrayList) LJIJJLI).remove(c0vym);
        }
    }
}
