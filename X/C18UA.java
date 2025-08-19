package X;

import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.constant.TopViewSlideType;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.common.DependProvider;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.common.SplashSDKManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.pick.CachedSplashPicker;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.LiveStateChecker;
import com.bytedance.ies.ugc.aweme.commercialize.splash.init.SplashAdDataManagerSelector;
import com.bytedance.ies.ugc.aweme.commercialize.splash.log.point.MobTracePoint;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ad.splash.api.SplashLiveEnum;
import com.ss.android.ugc.aweme.feed.experiment.TopViewFeedModuleDelayOpt;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS41S0000100_44;
import kotlin.jvm.internal.ALambdaS569S0200000_44;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18UA, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18UA extends C18UC {
    public final CachedSplashPicker LJIIJJI;
    public final LiveStateChecker LJIIL;
    public boolean LJIILIIL;
    public final String LJIILJJIL;

    @Override // X.C18UC, X.C18VH
    public final void LIZIZ() {
        LJIJJLI();
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
    public final String LJIILIIL() {
        return this.LJIILJJIL;
    }

    public final void LJIJJLI() {
        C18UK c18uk = this.LIZJ.LIZIZ;
        if (c18uk.LJFF) {
            SplashAdLogger.PICK.i("PickCacheSplashState", "tryInsert has normal splash ad");
            return;
        }
        C1279030jHO c1279030jHO = this.LIZLLL;
        if (!c1279030jHO.LIZLLL) {
            SplashAdLogger.PICK.i("PickCacheSplashState", "tryInsert fragment not created");
            return;
        }
        if (!c1279030jHO.LJ) {
            SplashAdLogger.PICK.i("PickCacheSplashState", "tryInsert activity not resumed");
        } else if (c18uk.LIZ()) {
            SplashAdLogger.PICK.i("PickCacheSplashState", "tryInsert no topview id");
            this.LJ.LJII();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18UA(C18VE provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LJIIJJI = new CachedSplashPicker();
        this.LJIIL = new LiveStateChecker();
        this.LJIILJJIL = "PickCacheSplashState";
    }

    @Override // X.C18UC, X.C18VH
    public final void onActivityResume(Activity activity) {
        C18VJ c18vjLIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        SplashAdLogger splashAdLogger = SplashAdLogger.PICK;
        splashAdLogger.i("PickCacheSplashState", "onActivityResume");
        C18UK c18uk = this.LIZJ.LIZIZ;
        if (c18uk.LJFF || c18uk.LIZ()) {
            splashAdLogger.i("PickCacheSplashState", "onResume 添加黑色抖音logo");
            DependProvider dependProviderLJIIJJI = LJIIJJI();
            if (dependProviderLJIIJJI != null && (c18vjLIZ = dependProviderLJIIJJI.LIZ()) != null) {
                c18vjLIZ.LIZ();
            }
        }
        LJIJJLI();
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
    public final void LJIILL(C18UI c18ui) {
        C18NI c18ni;
        C18UE bundle = (C18UE) c18ui;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        boolean z = bundle.LIZ;
        this.LJIILIIL = z;
        C18NF.LIZIZ = false;
        C18NG c18ng = C18NE.LIZ;
        if (c18ng != null && (c18ni = c18ng.LIZ) != null) {
            c18ni.LIZIZ = false;
        }
        C18TJ.LIZLLL = z;
        C18TJ.LJI = false;
        C18TJ.LIZ = "";
        C18TJ.LIZIZ = -1;
        C18TJ.LJFF = -1;
        C18TJ.LIZJ = -2;
        C18TJ.LJII = false;
        C18TJ.LJIIIIZZ = false;
        if (bundle.LIZIZ != null || this.LIZLLL.LJIIIIZZ != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C18UT c18utLIZ = C18U5.LIZ(new ALambdaS569S0200000_44(this, bundle, 2));
            c18utLIZ.LIZJ = new ALambdaS41S0000100_44(jCurrentTimeMillis, 0);
            c18utLIZ.LIZ();
        }
    }

    public final void LJIJJ(C18U6 c18u6) {
        String str = c18u6.LIZIZ;
        if (str == null) {
            str = "";
        }
        MobTracePoint.Mob mob = MobTracePoint.Mob.PICK_SUCCESS;
        C18NE.LIZ(new MobTracePoint(mob));
        C18NF.LIZ(str, new MobTracePoint(mob));
        C18NF.LIZ(str, new C19893412ll("first_frame"));
        SplashAdDataManagerSelector splashAdDataManagerSelector = SplashAdDataManagerSelector.LIZ;
        C18TJ.LJII(splashAdDataManagerSelector.LJIIIZ(str));
        C18UK c18uk = this.LIZJ.LIZIZ;
        c18uk.LJIIL = c18u6;
        C1279030jHO c1279030jHO = SplashSDKManager.LIZJ;
        c18uk.LIZJ = C777590UVm.LIZ.LIZ.LIZLLL();
        if (TopViewFeedModuleDelayOpt.LIZLLL().LIZJ() > 0) {
            this.LIZJ.LIZIZ.LJIILJJIL = splashAdDataManagerSelector.LJIILIIL(c18u6.LIZJ, false);
        }
        this.LIZJ.getClass();
        C21335318Uq.LIZ(true);
        SplashAdServices.getSplashAdService().LJJIJ().onNext(TopViewSlideType.DEFAULT);
        SplashAdLogger.PICK.i("PickCacheSplashState", "onPickTopView(), post DEFAULT");
        LJIJJLI();
    }

    public final void LJIJI(Activity activity, C18U6 c18u6) {
        String simpleName;
        Activity activity2;
        C18NE.LIZ(new MobTracePoint(MobTracePoint.Mob.PICK_SUCCESS));
        boolean z = this.LJIILIIL;
        WeakReference<Activity> weakReference = this.LIZLLL.LJII;
        if (weakReference != null && (activity2 = weakReference.get()) != null) {
            simpleName = activity2.getClass().getSimpleName();
        } else {
            simpleName = "";
        }
        C934830aKE.LIZ(simpleName, z);
        C18UK c18uk = this.LIZJ.LIZIZ;
        c18uk.LJFF = true;
        c18uk.LJIIL = c18u6;
        C21335318Uq.LIZ(true);
        SplashAdServices.LJ().LJI();
        Object context = activity;
        if (activity == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJ.LJII();
    }

    public final void LJIJ(final Activity activity, boolean z) {
        this.LIZJ.LIZIZ.LIZLLL = true;
        final C18U6 c18u6LIZ = this.LJIIJJI.LIZ(activity, z);
        SplashAdLogger splashAdLogger = SplashAdLogger.PICK;
        splashAdLogger.i("PickCacheSplashState", "pick结束");
        if (c18u6LIZ.LJIIIZ) {
            C18NE.LIZ(new C21288018Cl("bst", 0));
            LiveStateChecker liveStateChecker = this.LJIIL;
            InterfaceC934490aJg interfaceC934490aJg = new InterfaceC934490aJg() { // from class: X.18UX
                @Override // X.InterfaceC934490aJg
                public final void onFallback() {
                    this.LIZ.LJIJI(activity, c18u6LIZ);
                }

                @Override // X.InterfaceC934490aJg
                public final void LIZ(C934460aJd liveState) {
                    Intrinsics.checkNotNullParameter(liveState, "liveState");
                    if (liveState.LIZIZ()) {
                        if (liveState.LIZ()) {
                            SplashAdLogger.PICK.i("PickCacheSplashState", "直播间开播");
                            InterfaceC1569450qpo interfaceC1569450qpo = c18u6LIZ.LJIILLIIL;
                            if (interfaceC1569450qpo != null) {
                                interfaceC1569450qpo.LJJIIJ(SplashLiveEnum.LIVE_STATUS_LIVING);
                            }
                        } else {
                            SplashAdLogger.PICK.i("直播间未开播");
                            InterfaceC1569450qpo interfaceC1569450qpo2 = c18u6LIZ.LJIILLIIL;
                            if (interfaceC1569450qpo2 != null) {
                                interfaceC1569450qpo2.LJJIIJ(SplashLiveEnum.LIVE_STATUS_CLOSED);
                            }
                        }
                    } else {
                        SplashAdLogger splashAdLogger2 = SplashAdLogger.PICK;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("请求异常：");
                        sb.append(liveState.LIZIZ);
                        splashAdLogger2.i(StringBuilderCache.release(sb));
                    }
                    this.LIZ.LJIJI(activity, c18u6LIZ);
                    C18UY.LJI(c18u6LIZ, liveState);
                }
            };
            liveStateChecker.getClass();
            LiveStateChecker.LIZIZ(c18u6LIZ, interfaceC934490aJg);
            return;
        }
        if (c18u6LIZ.LJIIJ) {
            C18NE.LIZ(new C21288018Cl("bst", 1));
            LiveStateChecker liveStateChecker2 = this.LJIIL;
            InterfaceC934490aJg interfaceC934490aJg2 = new InterfaceC934490aJg() { // from class: X.18UV
                @Override // X.InterfaceC934490aJg
                public final void onFallback() {
                    this.LIZ.LJIJJ(c18u6LIZ);
                }

                @Override // X.InterfaceC934490aJg
                public final void LIZ(C934460aJd liveState) {
                    long jLongValue;
                    Intrinsics.checkNotNullParameter(liveState, "liveState");
                    if (liveState.LIZIZ()) {
                        c18u6LIZ.LJIIL = true;
                        if (liveState.LIZ()) {
                            SplashAdLogger.PICK.i("PickCacheSplashState", "直播间开播");
                            C18U6 c18u6 = c18u6LIZ;
                            Long l = liveState.LIZ;
                            if (l != null) {
                                jLongValue = l.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            c18u6.LJIILIIL = jLongValue;
                            InterfaceC1569450qpo interfaceC1569450qpo = c18u6LIZ.LJIILLIIL;
                            if (interfaceC1569450qpo != null) {
                                interfaceC1569450qpo.LJJIIJ(SplashLiveEnum.LIVE_STATUS_LIVING);
                            }
                        } else {
                            SplashAdLogger.PICK.i("直播间未开播");
                            InterfaceC1569450qpo interfaceC1569450qpo2 = c18u6LIZ.LJIILLIIL;
                            if (interfaceC1569450qpo2 != null) {
                                interfaceC1569450qpo2.LJJIIJ(SplashLiveEnum.LIVE_STATUS_CLOSED);
                            }
                        }
                    } else {
                        SplashAdLogger splashAdLogger2 = SplashAdLogger.PICK;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("请求异常：");
                        sb.append(liveState.LIZIZ);
                        splashAdLogger2.i(StringBuilderCache.release(sb));
                    }
                    this.LIZ.LJIJJ(c18u6LIZ);
                    C18UY.LJI(c18u6LIZ, liveState);
                }
            };
            liveStateChecker2.getClass();
            LiveStateChecker.LIZIZ(c18u6LIZ, interfaceC934490aJg2);
            return;
        }
        C18NE.LIZ(new C21288018Cl("bst", -1));
        this.LIZJ.getClass();
        C21335318Uq.LIZ(false);
        splashAdLogger.i("PickCacheSplashState", "onPickNone");
        SplashAdServices.getSplashAdService().LJJIJ().onNext(TopViewSlideType.NO_RESULT);
        this.LJ.LJI(new C18V1("pickFallback", (Integer) null, 6));
    }
}
