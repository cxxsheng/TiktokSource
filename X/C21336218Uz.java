package X;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.NormalSplashAdTimeoutAB;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.SplashStateMachine;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.common.DependProvider;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AsyncPickState;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.BaseInsertState;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.ShowState;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.SyncInsertState;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.TransitState;
import com.bytedance.ies.ugc.aweme.commercialize.splash.log.point.MobTracePoint;
import com.bytedance.ies.ugc.aweme.commercialize.splash.show.SplashAdActivity;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdRealtimeHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.coremedia.iso.boxes.FreeSpaceBox;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Uz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21336218Uz {
    public static final /* synthetic */ int LIZJ = 0;
    public final SplashStateMachine LIZ;
    public final C18VE LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public final <T extends C18VP> AbsSplashState<? extends C18UI> LIZ(Class<T> outClazz) {
        T c18ua;
        Intrinsics.checkNotNullParameter(outClazz, "outClazz");
        if (Intrinsics.areEqual(outClazz, C18VL.class)) {
            return new C21335918Uw(this.LIZIZ);
        }
        if (Intrinsics.areEqual(outClazz, InterfaceC21336618Vd.class)) {
            return new C21335818Uv(this.LIZIZ);
        }
        if (Intrinsics.areEqual(outClazz, C18VH.class)) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                if (this.LIZ.LIZ.LIZIZ.LJIIJ) {
                    c18ua = new AsyncPickState(this.LIZIZ);
                } else {
                    c18ua = new C18UA(this.LIZIZ);
                }
                callResult.value = c18ua;
            }
            return (AbsSplashState) callScope.getCallResult().value;
        }
        if (Intrinsics.areEqual(outClazz, C18VD.class)) {
            if (this.LIZ.LIZ.LIZIZ.LJFF) {
                final C18VE c18ve = this.LIZIZ;
                return new BaseInsertState(c18ve) { // from class: X.18UJ
                    public final C18UL LJIIL;

                    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.BaseInsertState, X.C18VD
                    public final void LJIIIIZZ(View rootView, Fragment feedItemFragment, Aweme aweme) {
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        Intrinsics.checkNotNullParameter(feedItemFragment, "feedItemFragment");
                        Intrinsics.checkNotNullParameter(rootView, "rootView");
                    }

                    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
                    public final String LJIILIIL() {
                        return "NormalInsertState";
                    }

                    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.BaseInsertState, X.C18VD
                    public final void LIZ() {
                        LJIJI();
                        SplashAdLogger.INSERT.i("NormalInsertState", "onNormalSplashActivityCreate");
                        this.LJ.LJFF(new C18V5(null, null, null, 7));
                    }

                    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.BaseInsertState, X.C18VD
                    public final void onAppEnterBackground() {
                        C18NE.LIZ(new C18MI(this.LJIIIZ.name(), 21010));
                        this.LJ.LJ(new C18V1("insertInterrupt", (Integer) null, 6));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Type inference failed for: r0v1, types: [X.18UL] */
                    {
                        super(c18ve);
                        Intrinsics.checkNotNullParameter(c18ve, "provider");
                        this.LJIIL = new Runnable() { // from class: X.18UL
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                SplashAdLogger.SHOW.i("NormalInsertState", "普通开屏启动超时");
                                C18NE.LIZ(new C18MI("TIMEOUT", 21006));
                                this.a.LJ.LJFF(new C18V5(null, null, "time_out", 3));
                            }
                        };
                    }

                    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.BaseInsertState, X.C18VD
                    public final void onActivityResume(Activity activity) {
                        C18VJ c18vjLIZ;
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        if (NormalSplashAdTimeoutAB.LIZ() > 0) {
                            SplashAdLogger.PICK.i("NormalInsertState", "onResume 添加黑色抖音logo");
                            DependProvider dependProviderLJIIJJI = LJIIJJI();
                            if (dependProviderLJIIJJI != null && (c18vjLIZ = dependProviderLJIIJJI.LIZ()) != null) {
                                c18vjLIZ.LIZ();
                            }
                        }
                    }

                    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
                    public final void LJIILL(C18UI bundle) {
                        WeakReference<Activity> weakReference;
                        Activity applicationContext;
                        Activity activity;
                        Intrinsics.checkNotNullParameter(bundle, "bundle");
                        WeakReference<Activity> weakReference2 = this.LIZLLL.LJII;
                        if ((weakReference2 == null || (applicationContext = weakReference2.get()) == null) && ((weakReference = this.LIZLLL.LJIIIIZZ) == null || (applicationContext = weakReference.get()) == null)) {
                            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                        }
                        SplashAdLogger splashAdLogger = SplashAdLogger.INSERT;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("startSplashAdActivity: ");
                        sb.append(applicationContext);
                        splashAdLogger.i("NormalInsertState", StringBuilderCache.release(sb));
                        this.LIZJ.LIZIZ.LJ = true;
                        Intent intent = new Intent(applicationContext, (Class<?>) SplashAdActivity.class);
                        boolean z = applicationContext instanceof Activity;
                        if (z) {
                            intent.putExtra("from", applicationContext.getClass().getName());
                        } else {
                            intent.addFlags(268435456);
                        }
                        intent.putExtra("is_from_cold_start", this.LIZLLL.LIZIZ);
                        intent.putExtra("is_from_realtime", this.LIZJ.LIZIZ.LJIIJ);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(applicationContext, intent);
                        if (z && (activity = (Activity) applicationContext) != null) {
                            activity.overridePendingTransition(0, 0);
                        }
                        if (NormalSplashAdTimeoutAB.LIZ() > 0) {
                            ThreadUtils.LIZJ(NormalSplashAdTimeoutAB.LIZ(), this.LJIIL);
                        }
                    }

                    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
                    public final void LJIILLIIL(SplashStateMachine.SplashState toStateName, long j) {
                        Intrinsics.checkNotNullParameter(toStateName, "toStateName");
                        if (NormalSplashAdTimeoutAB.LIZ() > 0) {
                            ThreadUtils.LIZ(this.LJIIL);
                        }
                    }
                };
            }
            return new SyncInsertState(this.LIZIZ);
        }
        if (Intrinsics.areEqual(outClazz, C18VK.class)) {
            if (this.LIZ.LIZ.LIZIZ.LJFF) {
                final C18VE c18ve2 = this.LIZIZ;
                return new C18V4(c18ve2) { // from class: X.18V0
                    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
                    public final String LJIILIIL() {
                        return "NormalShowState";
                    }

                    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
                    public final void LJIILLIIL(SplashStateMachine.SplashState toStateName, long j) {
                        Intrinsics.checkNotNullParameter(toStateName, "toStateName");
                    }

                    @Override // X.C18VK
                    public final void onAppEnterBackground() {
                    }

                    @Override // X.C18V4, X.C18VK
                    public final void LJFF() {
                        LJIJ(null);
                    }

                    @Override // X.C18V4, X.C18VK
                    public final void LIZJ() {
                        C18VJ c18vjLIZ;
                        DependProvider dependProviderLJIIJJI = LJIIJJI();
                        if (dependProviderLJIIJJI != null && (c18vjLIZ = dependProviderLJIIJJI.LIZ()) != null) {
                            c18vjLIZ.LIZJ();
                        }
                        SplashAdRealtimeHelper.LIZLLL();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(c18ve2);
                        Intrinsics.checkNotNullParameter(c18ve2, "provider");
                    }

                    @Override // X.C18V4, X.C18VK
                    public final void LJI(String finishType) {
                        Intrinsics.checkNotNullParameter(finishType, "finishType");
                        LJIJ(finishType);
                    }

                    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
                    public final void LJIILL(C18UI c18ui) {
                        C18V5 bundle = (C18V5) c18ui;
                        Intrinsics.checkNotNullParameter(bundle, "bundle");
                        C18NE.LIZ(new MobTracePoint(MobTracePoint.Mob.SHOW_SUCCESS));
                        if (Intrinsics.areEqual(bundle.LIZJ, "time_out")) {
                            LJIJ("time_out");
                        }
                    }

                    public final void LJIJ(String str) {
                        this.LJ.LJIIIIZZ(new C18V8("fast_transit", null, null, null, null, str));
                    }
                };
            }
            return new ShowState(this.LIZIZ);
        }
        if (Intrinsics.areEqual(outClazz, InterfaceC21336718Ve.class)) {
            if (this.LIZ.LIZ.LIZIZ.LJFF) {
                final C18VE c18ve3 = this.LIZIZ;
                return new C18V6(c18ve3) { // from class: X.18V2
                    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
                    public final String LJIILIIL() {
                        return "NormalTransitState";
                    }

                    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
                    public final void LJIILLIIL(SplashStateMachine.SplashState toStateName, long j) {
                        Intrinsics.checkNotNullParameter(toStateName, "toStateName");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(c18ve3);
                        Intrinsics.checkNotNullParameter(c18ve3, "provider");
                    }

                    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
                    public final void LJIILL(C18UI c18ui) {
                        C18V1 c18v1;
                        C18V8 bundle = (C18V8) c18ui;
                        Intrinsics.checkNotNullParameter(bundle, "bundle");
                        String str = bundle.LJFF;
                        if (Intrinsics.areEqual(str, FreeSpaceBox.TYPE)) {
                            c18v1 = new C18V1("normal_skip", (Integer) null, 6);
                        } else if (Intrinsics.areEqual(str, "click")) {
                            c18v1 = new C18V1("normal_click", (Integer) null, 6);
                        } else {
                            c18v1 = new C18V1("normal_end", (Integer) null, 6);
                        }
                        this.LJ.LJIIIZ(c18v1);
                    }
                };
            }
            return new TransitState(this.LIZIZ);
        }
        if (Intrinsics.areEqual(outClazz, C18VO.class)) {
            return new C21336018Ux(this.LIZIZ);
        }
        EnsureManager.ensureNotReachHere("splash_apm_create_state_error");
        return new C21335918Uw(this.LIZIZ);
    }

    public C21336218Uz(SplashStateMachine stateMachine, C18V7 provider) {
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = stateMachine;
        this.LIZIZ = provider;
    }
}
